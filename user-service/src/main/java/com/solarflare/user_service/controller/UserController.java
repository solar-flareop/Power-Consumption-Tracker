package com.solarflare.user_service.controller;

import com.solarflare.user_service.dto.ApiMessage;
import com.solarflare.user_service.dto.UserDto;
import com.solarflare.user_service.dto.ApiResponse;
import com.solarflare.user_service.entity.User;
import com.solarflare.user_service.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;
    private final String DEFAULT_PAGE_SIZE = "3";
    private final String DEFAULT_PAGE_NO = "0";
    private final String DEFAULT_SORT_ORDER = "asc";
    private final String DEFAULT_SORT_FIELD = "name";




    public UserController(UserService userService){
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<ApiResponse<UserDto>> createUser(@RequestBody UserDto userDto){
        UserDto user = userService.createUser(userDto);
        ApiResponse<UserDto> apiResponse = new ApiResponse<>(true, ApiMessage.USER_CREATED_SUCCESSFULLY.name(), user);
        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getUser(@PathVariable Long id){
        UserDto user=  userService.getUser(id);
        ApiResponse<UserDto> apiResponse = new ApiResponse<>(true, ApiMessage.USER_FETCHED_SUCCESSFULLY.name(), user);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<UserDto>>> getAllUsers(@RequestParam(defaultValue = DEFAULT_PAGE_NO) int page,
                                                                  @RequestParam(defaultValue = DEFAULT_PAGE_SIZE) int size,
                                                                  @RequestParam(defaultValue = DEFAULT_SORT_FIELD) String sortBy,
                                                                  @RequestParam(defaultValue = DEFAULT_SORT_ORDER) String direction){
        Page<UserDto> users=  userService.getAllUsers(page,size,sortBy,direction);
        ApiResponse<Page<UserDto>> apiResponse = new ApiResponse<>(true, ApiMessage.ALL_USERS_FETCHED_SUCCESSFULLY.name(), users);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> updateUser(@PathVariable Long id, @RequestBody UserDto userDto){
        UserDto user = userService.updateUser(userDto, id);
        ApiResponse<UserDto> apiResponse = new ApiResponse<>(true, ApiMessage.USER_UPDATED_SUCCESSFULLY.name(), user);
        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        ApiResponse<Void> apiResponse = new ApiResponse<>(true, ApiMessage.USER_DELETED_SUCCESSFULLY.name(), null);
        return ResponseEntity.ok(apiResponse);
    }

}
