package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.UserAddDto;
import kh.edu.istad.ecommerce.dto.UserDto;
import kh.edu.istad.ecommerce.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Source (UserAddDto) -> Target (User)
    User userAddDtoToUser(UserAddDto userAddDto);

    // Source (User) -> Target (UserDto)
    UserDto userToUserDto(User user);
}