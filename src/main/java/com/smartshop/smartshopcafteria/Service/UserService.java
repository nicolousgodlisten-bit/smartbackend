package com.smartshop.smartshopcafteria.Service;

import com.smartshop.smartshopcafteria.Entity.User;
import com.smartshop.smartshopcafteria.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;
    //private final AbstractErrorController abstractErrorController;

    //post
    public User hifadhiUser(User user){
        return userRepository.save(user);
    }
    //get
    public List<User> pataUserWote(){
        return userRepository.findAll();
    }
    public User pataUser(String username){
        return (User)userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User hajapatikana mwenye hilo jina" + username));
    }
    //put
    public User updateUser(String username , User update){
        User user = pataUser(username);

        user.setUsername(update.getUsername());
        user.setPassword(update.getPassword());
        user.setEmail(update.getEmail());
        user.setPhonenumber(update.getPhonenumber());
        user.setRole(update.getRole());

        return userRepository.save(user);
    }
    //delete
    public void futaUser(String username){
        User user = pataUser(username);
        userRepository.delete(user);
    }
    //patch
    public User patchUser(String username, Map<String, Object> updates) {
        User user = pataUser(username);

        updates.forEach((key, value) -> {
            switch (key) {
                case "username":
                    user.setUsername((String) value);

                case "password":
                    user.setPassword((String) value);

                case "email":
                    user.setEmail((String) value);

                case "phonenumber":
                    user.setPhonenumber((String) value);

                case "role":
                    user.setRole((String) value);

            }
        });
    return userRepository.save(user);

    }
}
