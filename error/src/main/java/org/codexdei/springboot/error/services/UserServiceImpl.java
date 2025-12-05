package org.codexdei.springboot.error.services;

import java.util.List;
import java.util.Optional;

import org.codexdei.springboot.error.controllers.UserNotFoundException;
import org.codexdei.springboot.error.models.domain.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private List<User> users;

    @Override
    public List<User> findAllUser() {

        return users;
    }

    @Override
    public Optional<User> findByIdUser(Long id) {

        Optional<User> user = users.stream()
        .filter(u -> u.getId().equals(id))
        .findFirst();

        return Optional.of(user.orElseThrow(() ->

            new UserNotFoundException("El usuario con Id: '" + id + "'' no ha sido encontrado")

        ));
    }

}
