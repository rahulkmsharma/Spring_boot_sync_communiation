package com.wissen.Synchronous.Communication.pojo;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NonNull;
import lombok.ToString;

@Data
public class UserRegister {

    @NonNull
    @NotBlank(message = "Email is Mandatory")
    @Email(message = "Invalid EMail")
    String email;

    @NonNull
    @ToString.Exclude
    @NotBlank
    @Size(min = 6)
    String password;

    @NonNull
    @NotBlank
    String name;

}
