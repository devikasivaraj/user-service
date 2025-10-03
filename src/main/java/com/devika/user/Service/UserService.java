package com.devika.user.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.devika.user.entity.User;
import com.devika.user.entity.dto.UserDto;
import com.devika.user.entity.repository.UserRepository;
import com.devika.user.mapper.UserMapper;

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;

	public UserDto addUser(UserDto userDto) {
		User userSaved = userRepository.save(UserMapper.INSTANCE.mapUserDtoToUser(userDto));
		return UserMapper.INSTANCE.mapUserToUserDto(userSaved);
	}

	public ResponseEntity<UserDto> fetchUserById(int userId) {
		Optional<User> user = userRepository.findById(userId);
		if (user.isPresent()) {
			return new ResponseEntity<>(UserMapper.INSTANCE.mapUserToUserDto(user.get()), HttpStatus.OK);
		}
		return new ResponseEntity<>(new UserDto(), HttpStatus.NOT_FOUND);
	}

}
