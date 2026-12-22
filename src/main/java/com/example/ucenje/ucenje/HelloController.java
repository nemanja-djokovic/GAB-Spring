package com.example.ucenje.ucenje;
import com.example.ucenje.ucenje.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class HelloController {
    @Autowired
    private UserRepository userRepository;
    //public HelloController(UserRepository userRepository) {
   //     this.userRepository = userRepository;
    //}
    @GetMapping("/hello")
    public Task hello() {
        Task t = new Task();
        t.setId(1);
        t.setName("aaaa");
        return t;

    }
    @PostMapping("/tasks")
    public int create(@RequestBody Task t){

        return 200;
    }

    @GetMapping("/users")
    public List<User> allUsers() {
        return  userRepository.getUsers();
    }
}
