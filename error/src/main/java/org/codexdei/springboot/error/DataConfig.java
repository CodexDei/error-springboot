package org.codexdei.springboot.error;

import java.util.ArrayList;
import java.util.List;

import org.codexdei.springboot.error.models.domain.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataConfig {

    @Bean
    List<User> users() {

        List<User> users = new ArrayList<>();

        users.add(new User(1L, "Yorking", "Master"));
        users.add(new User(2L, "Marye", "Mor"));
        users.add(new User(3L, "Samy", "Mastersita"));
        users.add(new User(4L, "Jey", "Oyol"));

        return users;
    }

}
