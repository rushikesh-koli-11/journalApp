package com.rushi.journalApp.service;

import com.rushi.journalApp.entity.User;
import com.rushi.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    /* ================= CREATE USER ================= */

    public boolean createUser(User user){
        try{
            user.setPassword(passwordEncoder.encode(user.getPassword())); // ONLY HERE
            user.setRoles(List.of("USER"));
            userRepository.save(user);
            return true;

        }catch(Exception e){
            log.info("loging info by rushi");
            return false;
        }

    }

    /* ================= UPDATE PASSWORD ================= */

    public void updatePassword(User user, String rawPassword){
        user.setPassword(passwordEncoder.encode(rawPassword));
        userRepository.save(user);
    }

    /* ================= NORMAL SAVE (NO PASSWORD TOUCH) ================= */

    public void saveUser(User user){
        userRepository.save(user);
    }



    public List<User> getAll(){
        return userRepository.findAll();
    };

    public Optional<User> findById(ObjectId id){
        return userRepository.findById(id);
    };

    public void DeleteById(ObjectId id){
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    };

    public void saveAdmin(User user) {

            user.setPassword(passwordEncoder.encode(user.getPassword())); // ONLY HERE
            user.setRoles(List.of("Admin","USER"));
            userRepository.save(user);

    }
}
