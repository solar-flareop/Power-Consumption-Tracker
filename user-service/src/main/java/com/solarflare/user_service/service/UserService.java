package com.solarflare.user_service.service;

import com.solarflare.user_service.dto.UserDto;
import com.solarflare.user_service.entity.User;
import com.solarflare.user_service.exceptions.ResourceAlreadyExistsException;
import com.solarflare.user_service.exceptions.ResourceNotFoundException;
import com.solarflare.user_service.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserService(UserRepository userRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    public UserDto createUser(UserDto userDto) {
        User extractedUser = userRepository.findByEmail(userDto.getEmail());
        if (extractedUser != null) {
            throw new ResourceAlreadyExistsException("User already exists with email : " + extractedUser.getEmail());
        }
        User savedUser = userRepository.save(modelMapper.map(userDto, User.class));
        return modelMapper.map(savedUser, UserDto.class);
    }

    public UserDto getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> {
            return new ResourceNotFoundException("User does not exists with id : " + id);
        });
        return modelMapper.map(user, UserDto.class);
    }

    public Page<UserDto> getAllUsers(int pageNo, int size, String sortBy, String direction) {

        if (pageNo < 0) pageNo = 0;
        if (size < 2) size = 3;

        Sort sort = direction.
                equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(pageNo, size, sort);
        return userRepository.findAll(pageable)
                .map(user -> modelMapper.map(user, UserDto.class));
        //d

    }

    public UserDto updateUser(UserDto userDto, Long id) {
        User existingUser = userRepository.findById(id).orElseThrow(() -> {
            return new ResourceNotFoundException("User does not exists with id : " + id);
        });
        long existingId = existingUser.getId();
        modelMapper.map(userDto, existingUser);
        existingUser.setId(existingId);
        User savedUser = userRepository.save(existingUser);
        return modelMapper.map(savedUser, UserDto.class);
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> {
            return new ResourceNotFoundException("User does not exists with id : " + id);
        });
        userRepository.deleteById(user.getId());

    }
}
