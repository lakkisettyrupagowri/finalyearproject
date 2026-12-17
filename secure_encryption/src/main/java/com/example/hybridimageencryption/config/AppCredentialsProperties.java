package com.example.hybridimageencryption.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppCredentialsProperties {

    private Credentials admin = new Credentials("admin", "CHANGE_ME_ADMIN_PASSWORD");
    private Credentials analyst = new Credentials("analyst", "CHANGE_ME_ANALYST_PASSWORD");

    public Credentials getAdmin() {
        return admin;
    }

    public void setAdmin(Credentials admin) {
        this.admin = admin;
    }

    public Credentials getAnalyst() {
        return analyst;
    }

    public void setAnalyst(Credentials analyst) {
        this.analyst = analyst;
    }

    public static class Credentials {
        private String username;
        private String password;

        public Credentials() {
        }

        public Credentials(String username, String password) {
            this.username = username;
            this.password = password;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}