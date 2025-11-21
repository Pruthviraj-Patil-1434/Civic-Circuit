package com.spring.civic.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.civic.dtos.LoginDTO;
import com.spring.civic.dtos.SignUpDTO;
import com.spring.civic.dtos.UserDTO;
import com.spring.civic.model.UserDetails;
import com.spring.civic.repo.UserDetailsRepo;

@Service
public class UserService {

    @Autowired
    private UserDetailsRepo userDetailsRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserDTO signUp(SignUpDTO signupDto) {

        UserDetails existing = userDetailsRepo.findByEmail(signupDto.getEmail());
        if (existing != null) {
            throw new BadCredentialsException("User Already Exists with this email: " + signupDto.getEmail());
        }

        UserDetails user = modelMapper.map(signupDto, UserDetails.class);
        user.setPassword(passwordEncoder.encode(signupDto.getPassword()));

        UserDetails createdUser = userDetailsRepo.save(user);
        return modelMapper.map(createdUser, UserDTO.class);
    }

    
    
    public UserDTO login(LoginDTO loginDto) {

        UserDetails user = userDetailsRepo.findByEmail(loginDto.getEmail());
        if (user == null) {
            throw new BadCredentialsException("Invalid Email!");
        }

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid Password!");
        }

        return modelMapper.map(user, UserDTO.class);
    }
}
