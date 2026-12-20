package services.purple_automation.auth;

import services.purple_automation.tenant.TenantDto;

public class RegisterRequest {

	private String email;
	private String username;
	private String password;
	private Boolean joinExistingTenant = false;
	private TenantDto tenant;

    public RegisterRequest() {
    }

    public RegisterRequest(String email, String username, String password, Boolean joinExistingTenant, TenantDto tenant) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.joinExistingTenant = joinExistingTenant;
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

    public Boolean getJoinExistingTenant() {
        return joinExistingTenant;
    }

    public void setJoinExistingTenant(Boolean joinExistingTenant) {
        this.joinExistingTenant = joinExistingTenant;
    }

    public TenantDto getTenant() {
        return tenant;
    }

    public void setTenant(TenantDto tenant) {
        this.tenant = tenant;
    }
}
