package com.ecommerce.sb_ecom.Controller;

import com.ecommerce.sb_ecom.model.Address;
import com.ecommerce.sb_ecom.payload.AddressDTO;
import com.ecommerce.sb_ecom.repositories.AddressRepository;
import com.ecommerce.sb_ecom.service.AddressService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {
    @Autowired
    private AddressService addressService;

    @PostMapping("/user/addresses")
    public ResponseEntity<AddressDTO> addNewAddress(@RequestBody AddressDTO address){
        AddressDTO addDTO = addressService.addNewAddress(address);
        return new ResponseEntity<AddressDTO>(addDTO, HttpStatus.CREATED);
    }
    @GetMapping("/addresses")
    public ResponseEntity<List<AddressDTO>> getAllAddresses(){
        return new ResponseEntity<List<AddressDTO>>(addressService.getAllAddresses(),HttpStatus.OK);
    }
    @GetMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long addressId){
        return new ResponseEntity<>(addressService.getAddressById(addressId),HttpStatus.FOUND);
    }
    @GetMapping("user/addresses")
    public ResponseEntity<List<AddressDTO>> getUserAddresses(){
        return new ResponseEntity<List<AddressDTO>>(addressService.getUserAddresses(),HttpStatus.FOUND);
    }
    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> updateAddress(@PathVariable Long addressId, @RequestBody AddressDTO newAddress){
        return new ResponseEntity<>(addressService.updateAddress(addressId,newAddress),HttpStatus.OK);
    }
    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long addressId){
        return new ResponseEntity<>(addressService.deleteAddress(addressId),HttpStatus.OK);
    }
}
