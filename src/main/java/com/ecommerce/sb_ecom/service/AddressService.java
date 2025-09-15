package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.payload.AddressDTO;

import java.util.List;

public interface AddressService {
    AddressDTO addNewAddress(AddressDTO address);

    List<AddressDTO> getAllAddresses();

    AddressDTO getAddressById(Long addressId);

    List<AddressDTO> getUserAddresses();

    AddressDTO updateAddress(Long addressId, AddressDTO newAddress);

    String deleteAddress(Long addressId);
}
