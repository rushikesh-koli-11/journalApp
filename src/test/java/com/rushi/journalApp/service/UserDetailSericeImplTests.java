package com.rushi.journalApp.service;

import com.rushi.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;


class UserDetailSericeImplTests {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepository userRepository;

//    @Test
//    void loadUserByUsernameTest() {
//
//        com.rushi.journalApp.entity.User dbUser =
//                new com.rushi.journalApp.entity.User();
//        dbUser.setUserName("rushi");
//        dbUser.setPassword("rushi");
//        dbUser.setRoles(new ArrayList<>());
//
//        when(userRepository.findByUserName(anyString()))
//                .thenReturn(dbUser);
//
//        UserDetails user =
//                userDetailsService.loadUserByUsername("rushi");
//
//        assertNotNull(user);
//        assertEquals("rushi", user.getUsername());
//    }
}
