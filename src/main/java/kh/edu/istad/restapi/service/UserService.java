package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.dto.UserUpdateDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserDto addNew(UserAddDto userAddDto);

    List<UserDto> getAll();

    UserDto getById(UUID id);

    UserDto updateById(UUID id, UserUpdateDto userUpdateDto);

    void deleteById(UUID id);
}