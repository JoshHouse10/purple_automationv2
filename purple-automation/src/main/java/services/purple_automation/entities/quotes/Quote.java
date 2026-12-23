package services.purple_automation.entities.quotes;

import jakarta.persistence.*;
import services.purple_automation.common.AbstractEntity;
import services.purple_automation.entities.customer.Customer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "quotes", schema = "quote")
public class Quote extends AbstractEntity {
    @Enumerated(EnumType.STRING)
    private QuoteSource quoteSource;
    private Long quoteNumber;
    private Long quoteReference;
    private LocalDateTime createdAt;
    private LocalDateTime quoteDate;
    private LocalDateTime expirationDate;
    private Customer customer;
    private String deliveryAddressLine1;
    private String deliveryAddressLine2;
    private String deliveryAddressLine3;
    private String deliveryCity;
    private String deliveryCountry;
    private BigDecimal vatRate;
    private BigDecimal vat;
    private BigDecimal totalExclVat;
    private BigDecimal headerTotal;

    public Quote() {
    }

    public Quote(Long quoteNumber, Long quoteReference, LocalDateTime createdAt, LocalDateTime quoteDate, LocalDateTime expirationDate, Customer customer, String deliveryAddressLine1, String deliveryAddressLine2, String deliveryAddressLine3, String deliveryCity, String deliveryCountry, BigDecimal vatRate, BigDecimal vat, BigDecimal totalExclVat, BigDecimal headerTotal) {
        this.quoteNumber = quoteNumber;
        this.quoteReference = quoteReference;
        this.createdAt = createdAt;
        this.quoteDate = quoteDate;
        this.expirationDate = expirationDate;
        this.customer = customer;
        this.deliveryAddressLine1 = deliveryAddressLine1;
        this.deliveryAddressLine2 = deliveryAddressLine2;
        this.deliveryAddressLine3 = deliveryAddressLine3;
        this.deliveryCity = deliveryCity;
        this.deliveryCountry = deliveryCountry;
        this.vatRate = vatRate;
        this.vat = vat;
        this.totalExclVat = totalExclVat;
        this.headerTotal = headerTotal;
    }

    public Long getQuoteNumber() {
        return quoteNumber;
    }

    public void setQuoteNumber(Long quoteNumber) {
        this.quoteNumber = quoteNumber;
    }

    public Long getQuoteReference() {
        return quoteReference;
    }

    public void setQuoteReference(Long quoteReference) {
        this.quoteReference = quoteReference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getQuoteDate() {
        return quoteDate;
    }

    public void setQuoteDate(LocalDateTime quoteDate) {
        this.quoteDate = quoteDate;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDateTime expirationDate) {
        this.expirationDate = expirationDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getDeliveryAddressLine1() {
        return deliveryAddressLine1;
    }

    public void setDeliveryAddressLine1(String deliveryAddressLine1) {
        this.deliveryAddressLine1 = deliveryAddressLine1;
    }

    public String getDeliveryAddressLine2() {
        return deliveryAddressLine2;
    }

    public void setDeliveryAddressLine2(String deliveryAddressLine2) {
        this.deliveryAddressLine2 = deliveryAddressLine2;
    }

    public String getDeliveryAddressLine3() {
        return deliveryAddressLine3;
    }

    public void setDeliveryAddressLine3(String deliveryAddressLine3) {
        this.deliveryAddressLine3 = deliveryAddressLine3;
    }

    public String getDeliveryCity() {
        return deliveryCity;
    }

    public void setDeliveryCity(String deliveryCity) {
        this.deliveryCity = deliveryCity;
    }

    public String getDeliveryCountry() {
        return deliveryCountry;
    }

    public void setDeliveryCountry(String deliveryCountry) {
        this.deliveryCountry = deliveryCountry;
    }

    public BigDecimal getVatRate() {
        return vatRate;
    }

    public void setVatRate(BigDecimal vatRate) {
        this.vatRate = vatRate;
    }

    public BigDecimal getVat() {
        return vat;
    }

    public void setVat(BigDecimal vat) {
        this.vat = vat;
    }

    public BigDecimal getTotalExclVat() {
        return totalExclVat;
    }

    public void setTotalExclVat(BigDecimal totalExclVat) {
        this.totalExclVat = totalExclVat;
    }

    public BigDecimal getHeaderTotal() {
        return headerTotal;
    }

    public void setHeaderTotal(BigDecimal headerTotal) {
        this.headerTotal = headerTotal;
    }
}
