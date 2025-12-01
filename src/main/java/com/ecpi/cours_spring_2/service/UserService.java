package com.ecpi.cours_spring_2.service;

import com.ecpi.cours_spring_2.model.User;
import com.ecpi.cours_spring_2.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll(){
        return userRepository.findAll();
    }

    public User create(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public List<User> saveAll(List<User> users){

        users.stream().forEach(user -> user.setPassword(passwordEncoder.encode(user.getPassword())));
        return userRepository.saveAll(users);
    }

    public User update(User user){
        return userRepository.save(user);
    }

    public void delete(Long id){
         userRepository.deleteById(id);
    }

    public Optional<User> find(Long id){
        return userRepository.findById(id);
    }

    public Optional<User> findByUsername(String  username){
        return userRepository.findByUsername(username);
    }

}
