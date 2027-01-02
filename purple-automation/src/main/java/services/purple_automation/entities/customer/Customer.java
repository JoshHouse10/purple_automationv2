package services.purple_automation.entities.customer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import services.purple_automation.tenant.TenantOwnedEntity;

import java.math.BigDecimal;
import java.util.Locale;
@Entity
@Table(name = "customers", schema = "customer")
public class Customer extends TenantOwnedEntity {
    @Column(unique = true)
    private String reference;
    private String name;
    private String email;
    private String phoneNumber;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String city;
    private String area;
    private String country;
    private BigDecimal outstandingQuoteValue;

    public Customer() {
    }

    public Customer(String reference, String name, String email, String phoneNumber, String addressLine1, String addressLine2, String addressLine3, String city, String area, String country, BigDecimal outstandingQuoteValue) {
        this.reference = reference;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.addressLine3 = addressLine3;
        this.city = city;
        this.area = area;
        this.country = country;
        this.outstandingQuoteValue = outstandingQuoteValue;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getAddressLine3() {
        return addressLine3;
    }

    public void setAddressLine3(String addressLine3) {
        this.addressLine3 = addressLine3;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public BigDecimal getoutstandingQuoteValue() {
        return outstandingQuoteValue;
    }

    public void setoutstandingQuoteValue(BigDecimal outstandingQuoteValue) {
        this.outstandingQuoteValue = outstandingQuoteValue;
    }
}
