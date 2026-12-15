package kh.edu.istad.ecommerce.service;

import kh.edu.istad.ecommerce.dto.UserAddDto;
import kh.edu.istad.ecommerce.dto.UserDto;
import kh.edu.istad.ecommerce.dto.UserUpdateDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserDto addNew(UserAddDto userAddDto);

    List<UserDto> getAll();

    UserDto getById(UUID id);

    UserDto updateById(UUID id, UserUpdateDto userUpdateDto);

    void deleteById(UUID id);
}