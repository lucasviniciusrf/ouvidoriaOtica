package ouvidoriaOtica.example.ouvidoriaOtica.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ouvidoriaOtica.example.ouvidoriaOtica.dto.UserDto;

import java.util.List;

@Service
public interface UserService {
    UserDto addComment (UserDto userDto);

    UserDto getUserById (Long userDto);

    List<UserDto> getUser ();

    UserDto updateUser (Long userId, UserDto updateUser);

    void deleteUser (Long userId);
}
