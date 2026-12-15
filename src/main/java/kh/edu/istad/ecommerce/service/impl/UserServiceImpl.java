package kh.edu.istad.ecommerce.service.impl;

import kh.edu.istad.ecommerce.dto.UserAddDto;
import kh.edu.istad.ecommerce.dto.UserDto;
import kh.edu.istad.ecommerce.dto.UserUpdateDto;
import kh.edu.istad.ecommerce.mapper.UserMapper;
import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
import kh.edu.istad.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // CREATE USER
    @Override
    public UserDto addNew(UserAddDto userAddDto) {

        if (userRepository.existsByUsername(userAddDto.username())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }
        User user = userMapper.userAddDtoToUser(userAddDto);
        user.setId(UUID.randomUUID());

        User savedUser = userRepository.save(user);
        return userMapper.userToUserDto(savedUser);
    }

    // GET ALL USERS
    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserDto)
                .toList();
    }

    // GET USER BY ID
    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::userToUserDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User has not found"
                ));
    }

    // UPDATE USER
    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User has not found"
                ));

        user.setFullName(userUpdateDto.fullname());

        User updatedUser = userRepository.save(user);
        return userMapper.userToUserDto(updatedUser);
    }

    // DELETE USER
    @Override
    public void deleteById(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User has not found"
            );
        }

        userRepository.deleteById(id);
    }
}