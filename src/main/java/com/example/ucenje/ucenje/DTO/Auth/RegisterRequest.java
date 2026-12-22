package com.example.ucenje.ucenje.DTO.Auth;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION) //DEDUCTION ZNACI pogledaj sta je sitglo od koriniska pa zakljuci
@JsonSubTypes({
        @JsonSubTypes.Type(CompanyDTO.class),
        @JsonSubTypes.Type(PrivateUserDTO.class)
})
public sealed interface RegisterRequest permits PrivateUserDTO, CompanyDTO {
    String email();
    String password();
}
