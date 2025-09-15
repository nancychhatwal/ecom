package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Exceptions.APIException;
import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Address;
import com.ecommerce.sb_ecom.model.User;
import com.ecommerce.sb_ecom.payload.AddressDTO;
import com.ecommerce.sb_ecom.repositories.AddressRepository;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import com.ecommerce.sb_ecom.util.AuthUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {
    @Autowired
    private AddressRepository addressRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private AuthUtils authUtils;

    @Override
    public AddressDTO addNewAddress(AddressDTO address) {
        User user = authUtils.getLoggedInUser();
        Address add = modelMapper.map(address,Address.class);
        add.setUser(user);
        Address savedAddress = addressRepo.save(add);
        return modelMapper.map(savedAddress,AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getAllAddresses(){
        List<Address> addressList = addressRepo.findAll();
        if(addressList.isEmpty()){
            throw new APIException("No addresses to display!");
        }
        return addressList.stream().map(address -> modelMapper.map(address,AddressDTO.class)).toList();
    }
    @Override
    public AddressDTO getAddressById(Long addressId){
        Address address = addressRepo.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
        return modelMapper.map(address,AddressDTO.class);
    }
    @Override
    public List<AddressDTO> getUserAddresses(){
        User user = authUtils.getLoggedInUser();
        List<Address> userAddresses = user.getAddresses();
        if(userAddresses.isEmpty()){
            throw new APIException("There are no addresses saved for this user");
        }
        return userAddresses.stream().map(add->modelMapper.map(add,AddressDTO.class)).toList();
    }
    @Override
    public AddressDTO updateAddress(Long addressId, AddressDTO newAddress){
        Address address = addressRepo.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","address",addressId));
       // System.out.println("Address->"+address.toString());
        address.setBlock(newAddress.getBlock());
        address.setCountry(newAddress.getCountry());
        address.setPincode(newAddress.getPincode());
        address.setStreet(newAddress.getStreet());
        address.setHouseNumber(newAddress.getHouseNumber());
        address.setState(newAddress.getState());
        //System.out.println("Address->"+address.toString());
        Address updatedAddress = addressRepo.save(address);

        User user = address.getUser();
        List<Address> userAddresses = user.getAddresses();
        Address add = userAddresses.stream().filter(a->a.getId() == addressId).findFirst().get();
        userAddresses.remove(add);
        userAddresses.add(updatedAddress);
        userRepo.save(user);
        return modelMapper.map(updatedAddress,AddressDTO.class);
    }

    @Override
    public String deleteAddress(Long addressId){
        Address address = addressRepo.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
        User user = address.getUser();
        List<Address> userAddresses = user.getAddresses();
        Address add = userAddresses.stream().filter(a->a.getId() == addressId).findFirst().get();
        userAddresses.remove(add);
        userRepo.save(user);
        addressRepo.delete(address);
        return "Address has been deleted successfully!";
    }
}
