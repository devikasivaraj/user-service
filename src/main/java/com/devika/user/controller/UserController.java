package com.devika.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devika.user.Service.UserService;
import com.devika.user.entity.dto.UserDto;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;

	@PostMapping("/addUser")
	public ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto) {
		UserDto userDtoSaved = userService.addUser(userDto);
		return new ResponseEntity<>(userDtoSaved, HttpStatus.CREATED);
	}

	@GetMapping(value = "/fetchUserById/{userId}", produces = org.springframework.http.MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<UserDto> fetchUserById(@PathVariable Integer userId) {
		return userService.fetchUserById(userId);
	}

}
