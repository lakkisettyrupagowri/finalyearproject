package dao;

import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.datasource.DataSourceUtils;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

/**
 * Legacy-compatibility bridge used by older JSP scriptlets. Resolves a JDBC
 * connection from the Spring-managed DataSource so credentials stay externalized.
 * Checked-out connections are tracked per request and released by
 * {@code com.example.hybridimageencryption.config.DbConnectionCleanupFilter}.
 */
public final class DBConnection {

    private static ApplicationContext applicationContext;
    private static final ThreadLocal<List<Connection>> CHECKED_OUT = ThreadLocal.withInitial(ArrayList::new);

    public static void setApplicationContext(ApplicationContext ctx) {
        applicationContext = ctx;
    }

    public static Connection getConnection() throws Exception {
        if (applicationContext == null) {
            throw new IllegalStateException("Spring context not initialized");
        }
        DataSource dataSource = applicationContext.getBean(DataSource.class);
        Connection connection = dataSource.getConnection();
        CHECKED_OUT.get().add(connection);
        return connection;
    }

    public static void releaseAll() {
        List<Connection> list = CHECKED_OUT.get();
        for (Connection c : list) {
            try { c.close(); } catch (Exception ignored) { }
        }
        list.clear();
        CHECKED_OUT.remove();
    }

    private DBConnection() {
    }
}