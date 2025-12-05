package org.codexdei.springboot.error.controllers;

import java.util.Optional;

import org.codexdei.springboot.error.models.domain.User;
import org.codexdei.springboot.error.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/app")
public class AppController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String index() {

        /*
         * int value = 100 / 0;
         */ int value = Integer.parseInt("10x");

        System.out.println(value);

        return "ok 200";
    }

    @GetMapping("/show/{id}")
    public User show(@PathVariable Long id) {

        Optional<User> user = userService.findByIdUser(id);

        //System.out.println(user.getName());

        return user.get();
    }

}
