package com.bank.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private boolean twoFaEnabled;
    private String twoFaSecret;

    public AppUser() {
    }

    public AppUser(Long id, String username, String password, String email, Role role, boolean twoFaEnabled,
            String twoFaSecret) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.twoFaEnabled = twoFaEnabled;
        this.twoFaSecret = twoFaSecret;
    }

    public static AppUserBuilder builder() {
        return new AppUserBuilder();
    }

    public static class AppUserBuilder {
        private Long id;
        private String username;
        private String password;
        private String email;
        private Role role;
        private boolean twoFaEnabled;
        private String twoFaSecret;

        AppUserBuilder() {
        }

        public AppUserBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AppUserBuilder username(String username) {
            this.username = username;
            return this;
        }

        public AppUserBuilder password(String password) {
            this.password = password;
            return this;
        }

        public AppUserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public AppUserBuilder role(Role role) {
            this.role = role;
            return this;
        }

        public AppUserBuilder twoFaEnabled(boolean twoFaEnabled) {
            this.twoFaEnabled = twoFaEnabled;
            return this;
        }

        public AppUserBuilder twoFaSecret(String twoFaSecret) {
            this.twoFaSecret = twoFaSecret;
            return this;
        }

        public AppUser build() {
            return new AppUser(id, username, password, email, role, twoFaEnabled, twoFaSecret);
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isTwoFaEnabled() {
        return twoFaEnabled;
    }

    public void setTwoFaEnabled(boolean twoFaEnabled) {
        this.twoFaEnabled = twoFaEnabled;
    }

    public String getTwoFaSecret() {
        return twoFaSecret;
    }

    public void setTwoFaSecret(String twoFaSecret) {
        this.twoFaSecret = twoFaSecret;
    }
}
