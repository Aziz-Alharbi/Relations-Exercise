package com.example.onetoone.Service;

import com.example.onetoone.Api.ApiException;
import com.example.onetoone.Model.Address;
import com.example.onetoone.Repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public void addAddress(Address address) {
        if (address == null) {
            throw new ApiException("Address is null!");
        }
        addressRepository.save(address);
    }

    public void updateAddress(Integer id, Address address) {
        Address oldAddress = addressRepository.findAddressById(id);
        if (oldAddress == null) {
            throw new ApiException("Address not found!");
        }
        oldAddress.setArea(address.getArea());
        oldAddress.setStreet(address.getStreet());
        oldAddress.setBuildingNumber(address.getBuildingNumber());
        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer id) {
        Address address = addressRepository.findAddressById(id);
        if (address == null) {
            throw new ApiException("Address not found!");
        }
        addressRepository.delete(address);
    }

    public Address getAddress(Integer id) {
        Address address = addressRepository.findAddressById(id);
        if (address == null) {
            throw new ApiException("Address not found!");
        }
        return address;
    }
}
