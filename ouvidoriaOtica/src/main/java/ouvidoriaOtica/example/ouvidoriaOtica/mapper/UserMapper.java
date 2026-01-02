package ouvidoriaOtica.example.ouvidoriaOtica.mapper;

import ouvidoriaOtica.example.ouvidoriaOtica.dto.UserDto;
import ouvidoriaOtica.example.ouvidoriaOtica.entities.User;

public class UserMapper {
    public static UserDto mapToUserDto (User user){
        return new UserDto(
                user.getId(),
                user.getNome(),
                user.getComentario()
        );
    }

    public static User mapToUser (UserDto userDto){
        return new User(
                userDto.getId(),
                userDto.getNome(),
                userDto.getComentario()
        );
    }
}

