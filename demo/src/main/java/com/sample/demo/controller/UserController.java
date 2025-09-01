package com.sample.demo.controller;

import com.sample.demo.entity.User;
import com.sample.demo.service.UserService;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.invoke.MethodType;

@RestController()
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/user")
    public ResponseEntity<User> addUser(@RequestBody User user){
        try {
            User user1 = userService.addUser(user);
            return ResponseEntity.ok(user1);
        }
        catch (Exception e){
            return ResponseEntity.status(500).build();
        }
    }
 
    @GetMapping("/hello")
    public String helloWorld(){
        return "hello world";
    }

    @GetMapping("/get-user/{id}")
    public ResponseEntity<User> getUser(@PathVariable String id){
        User existinguser=userService.getUser(id);
        return ResponseEntity.ok(existinguser);
    }

    @PutMapping("update-user/{id}")
    public String updateUser(@RequestBody User user, @PathVariable String id){
        User existingUser=userService.getUser(id);
        if(existingUser!=null){
            try{
                User updatedUser=userService.updateUser(user,id);
                return "updated Succesfully";
            }
            catch (Exception e){
                return "failed in updating";
            }
        }
        return "No record found";
    }

    @DeleteMapping("/delete-user/{id}")
    public String deleteUser(@PathVariable String id){
        User existingUser=userService.getUser(id);
        if(existingUser!=null){

            return userService.deleteUser(id);

        }
        return "user not found";
    }

}
