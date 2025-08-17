package com.example.onetoone.Controller;


import com.example.onetoone.Api.ApiResponse;
import com.example.onetoone.DTO.AddressDTO;
import com.example.onetoone.Model.Address;
import com.example.onetoone.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllAddresses() {
        return ResponseEntity.status(200).body(addressService.getAllAddresses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAddress(@Valid @RequestBody Address address) {
        addressService.addAddress(address);
        return ResponseEntity.status(200).body(new ApiResponse("Address has been added successfully!"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer id, @Valid @RequestBody Address address) {
        addressService.updateAddress(id, address);
        return ResponseEntity.status(200).body(new ApiResponse("Address has been updated successfully!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer id) {
        addressService.deleteAddress(id);
        return ResponseEntity.status(200).body(new ApiResponse("Address has been deleted successfully!"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getAddress(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(addressService.getAddress(id));
    }



}
