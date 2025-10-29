package com.descomplica.FrameBlog.controllers;

import com.descomplica.FrameBlog.models.User;
import com.descomplica.FrameBlog.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public @ResponseBody User save(@RequestBody User user){
        return userService.save(user);
    }

    @GetMapping(path = "/getAll")
    public @ResponseBody List<User> getAll(){
        return userService.getAll();
    }

    @GetMapping(path = "/get")
    public @ResponseBody User get(@RequestParam Long id){
        return userService.get(id);
    }

    @PostMapping(path = "/update")
    public @ResponseBody User update(@RequestParam Long id, @RequestBody User user){
        return userService.update(id, user);
    }

    @DeleteMapping(path = "/delete")
    public ResponseEntity<?> delete(@RequestParam Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "/")
    public @ResponseBody String authentication(){
        return "Hello World!";
    }

}
