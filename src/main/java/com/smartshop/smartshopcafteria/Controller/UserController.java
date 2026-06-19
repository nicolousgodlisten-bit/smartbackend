package com.smartshop.smartshopcafteria.Controller;

import com.smartshop.smartshopcafteria.Entity.User;
import com.smartshop.smartshopcafteria.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/sajili")
    public ResponseEntity<User> sajiliMtumiaji(@RequestBody User user) {
        // Hapa unaita method ya kusave kutoka kwenye service yako
        User mpya = userService.hifadhiUser(user);
        return new ResponseEntity<>(mpya, HttpStatus.CREATED);
    }

    // --- 2. GET ALL (Kupata Watumiaji Wote) ---
    @GetMapping("/wote")
    public ResponseEntity<List<User>> pataWote() {
        List<User> watumiaji = userService.pataUserWote();
        return ResponseEntity.ok(watumiaji);
    }

    // --- 3. GET BY USERNAME (Kupata Mtumiaji Mmoja) ---
    @GetMapping("/{username}")
    public ResponseEntity<User> pataKwaUsername(@PathVariable String username) {
        User user = userService.pataUser(username);
        return ResponseEntity.ok(user);
    }

    // --- 4. PATCH (Kuhariri Data Kidogo kama ulivyofanya kwenye picha) ---
    @PatchMapping("/edit/{username}")
    public ResponseEntity<User> haririMtumiaji(
            @PathVariable String username,
            @RequestBody Map<String, Object> updates) {

        // Hapa unaita ile patchUser uliyoiandika kule kwenye UserService
        User userUliyebadilishwa = userService.patchUser(username, updates);
        return ResponseEntity.ok(userUliyebadilishwa);
    }

    // --- 5. DELETE (Kufuta Mtumiaji) ---
    @DeleteMapping("/futa/{username}")
    public ResponseEntity<String> futaMtumiaji(@PathVariable String username) {
        userService.futaUser(username);
        return ResponseEntity.ok("Mtumiaji " + username + " amefutwa vizuri!");
    }
}