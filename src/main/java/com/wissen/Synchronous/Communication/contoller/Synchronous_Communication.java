package com.wissen.Synchronous.Communication.contoller;

import com.wissen.Synchronous.Communication.pojo.LoginRequest;
import com.wissen.Synchronous.Communication.pojo.UserRegister;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@RequestMapping("/api")
@RestController
public class Synchronous_Communication {

    @Value("${register-url}")
    private String registerUrl;

    @Value("${login-url}")
    private String loginURL;

    @Value("${collections-url}")
    private String collectionURL;

    RestTemplate restTemplate;

    RestClient restClient;

    public Synchronous_Communication(RestTemplate restTemplate, RestClient restClient) {
        this.restTemplate = restTemplate;
        this.restClient = restClient;
    }

    @GetMapping("/register")
    public String register(@Valid  UserRegister userRegister){

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<UserRegister> httpEntity = new HttpEntity<>(userRegister,httpHeaders);

        return restTemplate.exchange(registerUrl,HttpMethod.POST,httpEntity,String.class).getBody();
    }

    @PostMapping("/login")
    public String login(@Valid LoginRequest loginRequest){

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<LoginRequest> httpEntity = new HttpEntity<>(loginRequest,httpHeaders);

        return restTemplate.exchange(loginURL,HttpMethod.POST,httpEntity,String.class).getBody();
    }

    @GetMapping("/collections")
    public String getCollections(@RequestHeader String token){

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBearerAuth("Authorization: Bearer "+token);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> httpEntity = new HttpEntity<>(httpHeaders);

        return restTemplate.exchange(collectionURL,HttpMethod.GET,httpEntity,String.class).getBody();
    }

}
