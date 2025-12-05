package org.codexdei.springboot.error.services;

import java.util.List;
import java.util.Optional;

import org.codexdei.springboot.error.models.domain.User;

public interface UserService {

    List<User> findAllUser();
    Optional<User> findByIdUser(Long id);

}
