package com;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private final UsersRepository usersRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public Users createUser(Users user){

        // 🔥 VERY IMPORTANT
        user.setPassword(encoder.encode(user.getPassword()));

        return usersRepository.save(user);
    }
}