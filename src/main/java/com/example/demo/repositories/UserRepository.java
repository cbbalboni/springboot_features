package com.example.demo.repositories;

import com.example.demo.entities.User;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface UserRepository extends R2dbcRepository<User, String> {

    Mono<User> findByEmail(String mail);

}
