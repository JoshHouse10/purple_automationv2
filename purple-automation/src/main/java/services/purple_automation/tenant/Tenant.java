package services.purple_automation.tenant;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import services.purple_automation.common.AbstractEntity;

import java.util.List;

@Entity
@Table(name = "tenants", schema = "tenant")
public class Tenant extends AbstractEntity {

    private String organisationName;
    private String email;
    private String phoneNumber;
    @OneToMany(mappedBy = "tenant")
    private List<User> users;

    public Tenant() {
    }



    public Tenant(String organisationName, String email, String phoneNumber, List<User> users) {
        this.organisationName = organisationName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.users = users;
    }

    public String getOrganisationName() {
        return organisationName;
    }

    public void setOrganisationName(String organisationName) {
        this.organisationName = organisationName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
