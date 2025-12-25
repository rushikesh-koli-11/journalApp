package com.rushi.journalApp.service;

import com.rushi.journalApp.entity.User;
import com.rushi.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@Disabled
@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private UserService userService;


//    @ParameterizedTest
//    @ArgumentsSource(UserArrgumentProvider.class)
//    public void testSaveNewUser(User user){
//        assertTrue(userService.createUser(user));
//    }


//    @ParameterizedTest
//    @CsvSource({
//            "1,2,3",
//            "3,4,7",
//            "1,23,5"
//    })
//    public void test(int a, int b, int expected){
//        assertEquals(expected,a+b);
//    }

}
