package com.example.OAuthSec.Service;

import java.util.Optional;

import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import com.example.OAuthSec.Entity.UserEntity;
import com.example.OAuthSec.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService extends OidcUserService {

    private final UserRepository userRepository;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) {
        System.out.println("**** UserService Called ****");
        OidcUser oidcUser = super.loadUser(userRequest);
        String name = oidcUser.getFullName();
        String email = oidcUser.getEmail();
        String picture = oidcUser.getPicture();
        Optional<UserEntity> existingUser = userRepository.findByEmail(email);
        if (existingUser.isEmpty()) {
            UserEntity user = new UserEntity();
            user.setName(name);
            user.setEmail(email);
            user.setPicture(picture);
            user.setProvider("GOOGLE");
            userRepository.save(user);
            System.out.println("New User Saved");
        } else {
            System.out.println("Existing User Login");
        }

        return oidcUser;
    }
}