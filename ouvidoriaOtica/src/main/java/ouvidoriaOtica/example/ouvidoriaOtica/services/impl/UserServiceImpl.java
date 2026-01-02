package ouvidoriaOtica.example.ouvidoriaOtica.services.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ouvidoriaOtica.example.ouvidoriaOtica.dto.UserDto;
import ouvidoriaOtica.example.ouvidoriaOtica.entities.User;
import ouvidoriaOtica.example.ouvidoriaOtica.exception.ResourceNotFoundException;
import ouvidoriaOtica.example.ouvidoriaOtica.mapper.UserMapper;
import ouvidoriaOtica.example.ouvidoriaOtica.repositories.UserRepository;
import ouvidoriaOtica.example.ouvidoriaOtica.services.UserService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    @Override
    public UserDto addComment(UserDto userDto) {
        User user = UserMapper.mapToUser(userDto);
        User savedUser = userRepository.save(user);

        return UserMapper.mapToUserDto(savedUser);
    }

    @Override
    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                    new ResourceNotFoundException("User not Found"));
        return UserMapper.mapToUserDto(user);
    }

    @Override
    public List<UserDto> getUser() {
        List<User> users = userRepository.findAll();
            return users.stream().map(user -> UserMapper.mapToUserDto(user))
                    .collect(Collectors.toUnmodifiableList());
    }

    @Override
    public UserDto updateUser(Long userId, UserDto updateUser) {
        User user = userRepository.findById( userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not Found"));
        user.setNome(updateUser.getNome());
        user.setComentario(updateUser.getComentario());

        User updatedUser = userRepository.save(user);
        return UserMapper.mapToUserDto(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(()->
                        new ResourceNotFoundException("User not Found"));

        userRepository.deleteById(userId);

    }
}
