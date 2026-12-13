package com.inn.mirzas_ai.service;

import com.inn.mirzas_ai.model.UserInfo;
import com.inn.mirzas_ai.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserInfoService implements UserDetailsService {

    private final UserRepository userRepository;

    public UserInfoService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public UserInfo findByEmail(String email){
        return this.userRepository.findByEmailAndIsVerified(email,true).orElse(null);
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserInfo user=this.userRepository.findByEmailAndIsVerified(email,true).orElseThrow(()-> new UsernameNotFoundException("User not found with this" +email));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .accountExpired(false)
                .accountLocked(false)
                .build();
    }
}
