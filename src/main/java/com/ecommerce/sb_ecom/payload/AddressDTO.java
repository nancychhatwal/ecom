package com.ecommerce.sb_ecom.payload;

public class AddressDTO {
    private Long addressId;
    private Integer pincode;
    private String state;
    private String country;
    private String street;
    private String block;
    private Integer houseNumber;

    public AddressDTO() {
    }

    public AddressDTO(Long addressId, Integer pincode, String state, String country, String street, String block, Integer houseNumber) {
        this.addressId = addressId;
        this.pincode = pincode;
        this.state = state;
        this.country = country;
        this.street = street;
        this.block = block;
        this.houseNumber = houseNumber;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }

    public Integer getPincode() {
        return pincode;
    }

    public void setPincode(Integer pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public Integer getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(Integer houseNumber) {
        this.houseNumber = houseNumber;
    }

    @Override
    public String toString() {
        return "AddressDTO{" +
                "addressId=" + addressId +
                ", pincode=" + pincode +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                ", street='" + street + '\'' +
                ", block='" + block + '\'' +
                ", houseNumber=" + houseNumber +
                '}';
    }
}
