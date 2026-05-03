package com.wissen.Synchronous.Communication.pojo;


import lombok.Data;

@Data
public class UserRegisterResp {

    private String token;
    private String tokenType;
    private int expiresIn;
    private User user;

    // Nested User class
    @Data
    public static class User {

        private String id;
        private String email;
        private String name;

    }
}