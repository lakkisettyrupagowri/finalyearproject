package com.example.hybridimageencryption.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import java.util.Date;

/**
 * Maps the {@code audit_logs} table.
 *
 * <p><b>VERIFIED SCHEMA NOTE:</b> the original project contains {@code audit_logs.jsp}
 * which queries an {@code audit_logs} table, but that table does not exist in the
 * supplied MySQL 5.0 database. This entity plus the bundled
 * {@code schema-mysql50.sql} create the missing table so the existing audit-log page
 * keeps working. The creation is additive and non-destructive.</p>
 *
 * <pre>
 * log_id        int auto_increment PK
 * username      varchar(100) NULL
 * role          varchar(20)  NULL
 * activity      varchar(255) NULL
 * activity_time timestamp    NULL
 * </pre>
 */
@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Integer logId;

    @Column(name = "username")
    private String username;

    @Column(name = "role")
    private String role;

    @Column(name = "activity")
    private String activity;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "activity_time")
    private Date activityTime;

    public AuditLog() {
    }

    public AuditLog(String username, String role, String activity, Date activityTime) {
        this.username = username;
        this.role = role;
        this.activity = activity;
        this.activityTime = activityTime;
    }

    public Integer getLogId() {
        return logId;
    }

    public void setLogId(Integer logId) {
        this.logId = logId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public Date getActivityTime() {
        return activityTime;
    }

    public void setActivityTime(Date activityTime) {
        this.activityTime = activityTime;
    }
}
