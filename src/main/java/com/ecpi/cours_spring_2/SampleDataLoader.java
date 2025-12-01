package com.ecpi.cours_spring_2;

import com.ecpi.cours_spring_2.model.User;
import com.ecpi.cours_spring_2.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SampleDataLoader implements CommandLineRunner {

    UserService userService;


    public SampleDataLoader(UserService userService) {
        this.userService = userService;
    }


    @Override
    public void run(String... args) throws Exception {

        User u1 = new User("valdyngouabirabira@gmail.com", "1234");
        u1.setRole("ADMIN");
        User u2 = new User("gildasngouabirabira@gmail.com", "1234");
        u1.setRole("USER");

        User[] userList = new User[2];
        userList[0] = u1;
        userList[1] = u2;

        var listOfUsernames = new String[]{"valdyngouabirabira@gmail.com", "gildasngouabirabira@gmail.com"};

        for (int i = 0; i < listOfUsernames.length ; i++) {

            if (userService.findByUsername(listOfUsernames[i]).isEmpty()) {
                userService.create(userList[i]);
            }

        }


    }
}
