package br.com.saulosena.newtodolist.user;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery;

import java.util.UUID;
import java.util.function.Function;

public interface IUserRepository extends JpaRepository<UserModel, UUID> {

    //Method to find user by username
    UserModel findByUsername(String username);

}
