package com.devika.user.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.devika.user.entity.User;
import com.devika.user.entity.dto.UserDto;

@Mapper
public interface UserMapper {

	UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

	User mapUserDtoToUser(UserDto userDto);

	UserDto mapUserToUserDto(User user);

}
