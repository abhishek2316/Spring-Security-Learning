package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.api.response.WeatherResponse;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserService;
import net.engineeringdigest.journalApp.service.WeatherService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

//    Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
//    System.out.println(authentication);

//    @GetMapping
//    public ResponseEntity<?> getAllEntries(){
//
//        List<User> data = userService.getData();
//        if(data != null && !data.isEmpty()){
//            return new ResponseEntity<>(data, HttpStatus.OK);
//        }
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }

//    @PostMapping
//    public ResponseEntity<User> createEntry(@RequestBody User myEntry){
//
//        try{
//            userService.saveUserData(myEntry);
//            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
//        } catch (Exception e){
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//    }

//    @GetMapping("/{userName}")
//    public ResponseEntity<User> getUserEntries(@PathVariable String userName){
//        User user = userService.findByUserName(userName);
//        return user != null ? new ResponseEntity<>(user, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
//    }

//    @DeleteMapping("/{userName}")
//    public ResponseEntity<?> deleteJournalID(@PathVariable String userName){
//        userService.deleteByUserName(userName);
//        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    }

    @DeleteMapping
    public ResponseEntity<?> deleteJournalID(){
        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
        String userName =  authentication.getName();
        userService.deleteByUserName(userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping
    public ResponseEntity<?> updateId(@RequestBody User user){
//        User old =  userService.findByID(myId).orElse(null);
          Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
          String userName =  authentication.getName();
        User oldData = userService.findByUserName(userName);
//            oldData.setUserName(user.getUserName() != null && !user.getUserName().equals("") ? user.getUserName() : oldData.getUserName());
            oldData.setUserName(user.getUserName());
            oldData.setPassword(user.getPassword());
//            oldData.setPassword(user.getPassword() != null && !user.getPassword().equals("") ? user.getPassword() : oldData.getPassword());
            userService.saveUserData(oldData);
            return new ResponseEntity<>(HttpStatus.OK);
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<?> greetings(){
        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
        System.out.println(authentication);
        WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");
        String greetings = "";
        if( weatherResponse != null){
            greetings = ", Weather feels like  " + weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("Hii " + authentication.getName() + greetings, HttpStatus.OK);
    }
}
