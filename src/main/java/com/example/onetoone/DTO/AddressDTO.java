package com.example.onetoone.DTO;

import com.example.onetoone.Model.Teacher;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AddressDTO {

    //area , street , buildingNumber ( Add all required validation )

    @NotEmpty(message = "area should not be empty")
    private String area;

    @NotEmpty(message = "street should not be empty")
    private String street;

    @NotEmpty(message = "building number should not be empty")
    private String buildingNumber;

}
