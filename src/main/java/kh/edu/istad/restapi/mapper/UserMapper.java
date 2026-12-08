package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Source (UserAddDto) -> Target (User)
    User userAddDtoToUser(UserAddDto userAddDto);

    // Source (User) -> Target (UserDto)
    UserDto userToUserDto(User user);
}