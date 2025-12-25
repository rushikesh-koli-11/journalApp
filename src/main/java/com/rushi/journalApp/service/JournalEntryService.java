package com.rushi.journalApp.service;

import com.rushi.journalApp.entity.JournalEntry;
import com.rushi.journalApp.entity.User;
import com.rushi.journalApp.repository.JouranlEntryRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@Slf4j

public class JournalEntryService {

    @Autowired
    private JouranlEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;


    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName){
        try {
            User user = userService.findByUserName(userName);
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.saveUser(user);
        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }


    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    };

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    };


    @Transactional
    public boolean DeleteById(ObjectId id, String userName){
        boolean removed =false;
        try{
            User user = userService.findByUserName(userName);
            removed = user.getJournalEntries().removeIf(x -> x.getId().equals(id));

            if(removed){
                userService.saveUser(user);
                journalEntryRepository.deleteById(id);
            }

        }catch(Exception e){
            log.error("error",e);
            throw new RuntimeException("error in deleting");
        }
        return removed;

    }

}
