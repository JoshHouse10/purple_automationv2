package services.purple_automation.tenant;

public class TenantDto {
    private Long id;
    private String organisationName;
    private String email;
    private String phoneNumber;

    public TenantDto() {
    }

    public TenantDto(String email) {
        this.email = email;
    }

    public TenantDto(Long id, String organisationName, String email, String phoneNumber) {
        this.id = id;
        this.organisationName = organisationName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public TenantDto(String organisationName, String email, String phoneNumber) {
        this.organisationName = organisationName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}

