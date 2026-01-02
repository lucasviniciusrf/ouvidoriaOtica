package ouvidoriaOtica.example.ouvidoriaOtica.controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ouvidoriaOtica.example.ouvidoriaOtica.dto.UserDto;
import ouvidoriaOtica.example.ouvidoriaOtica.entities.User;
import ouvidoriaOtica.example.ouvidoriaOtica.services.UserService;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;

    //addComment getUserById getUser updateUser deleteUser//

    @PostMapping
    public ResponseEntity<UserDto> addComment(@RequestBody UserDto userDto){
        UserDto savedUser = userService.addComment(userDto);
        return new ResponseEntity<>(savedUser,HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUserById (@PathVariable ("id") Long userDto){
        UserDto listUserById = userService.getUserById(userDto);
        return ResponseEntity.ok(listUserById);

    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUser (){
        List<UserDto>listUser = userService.getUser();
        return ResponseEntity.ok(listUser);

    }

    @PutMapping("{id}")
    public ResponseEntity <UserDto>updateUser (@PathVariable ("id") Long userId,
                                                @RequestBody UserDto updatedUser){
        UserDto userDto = userService.updateUser(userId, updatedUser);
        return ResponseEntity.ok(userDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser (@PathVariable ("id") Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.ok("Deleted!  ");

    }
}
