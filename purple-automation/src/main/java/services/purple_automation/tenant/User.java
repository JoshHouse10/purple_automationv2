package services.purple_automation.tenant;

import jakarta.persistence.*;
import services.purple_automation.common.AbstractEntity;

@Entity
@Table(name = "users", schema = "tenant")
public class User extends AbstractEntity {

    private String email;
    private String username;
    private String password;
    private Role role;
    @JoinColumn(name = "tenant_id")
    @ManyToOne(optional = false)
    private Tenant tenant;

    public User() {
    }

    public User(String email, String username, String password, Role role, Tenant tenant) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
        this.tenant = tenant;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }
}
