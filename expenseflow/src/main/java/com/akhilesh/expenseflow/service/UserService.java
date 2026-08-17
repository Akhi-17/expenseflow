package com.akhilesh.expenseflow.service;

import com.akhilesh.expenseflow.dto.LoginRequestDTO;
import com.akhilesh.expenseflow.dto.LoginResponseDTO;
import com.akhilesh.expenseflow.dto.UserRequestDTO;
import com.akhilesh.expenseflow.dto.UserResponseDTO;
import com.akhilesh.expenseflow.exception.InvalidCredentialException;
import com.akhilesh.expenseflow.exception.UserAlreadyExistsException;
import com.akhilesh.expenseflow.repository.UserRepository;
import com.akhilesh.expenseflow.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,JwtService jwtService){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtService=jwtService;
    }

    public UserResponseDTO registerUser(UserRequestDTO request){

        if(userRepository.existsByEmail(request.getEmail())){
            throw new UserAlreadyExistsException("user with this email Already exists");
        }
        // REquest Dto -> Entity
        User user = new User();
        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        User savedUser = userRepository.save(user);

        //Entity ->response DTO

        UserResponseDTO response = new UserResponseDTO();

        response.setId(savedUser.getId());
       response.setFullname(savedUser.getFullname());
       response.setEmail(savedUser.getEmail());
       response.setRole(savedUser.getRole());

       return response;

    }

    public LoginResponseDTO login(LoginRequestDTO request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialException("Invalid Email or password"));

                if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
                    throw new InvalidCredentialException("Invalid Email or password");
                }
           String token = jwtService.generateToken(user.getEmail());
                return new LoginResponseDTO(token);
    }

    public UserResponseDTO getProfile(User user) {

        UserResponseDTO response = new UserResponseDTO();

        response.setId(user.getId());
        response.setFullname(user.getFullname());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }

    public UserResponseDTO updateProfile(
            User user,
            UserRequestDTO request) {

        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());

        if (request.getPassword() != null &&
                !request.getPassword().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(request.getPassword())
            );
        }

        User updatedUser = userRepository.save(user);

        UserResponseDTO response = new UserResponseDTO();

        response.setId(updatedUser.getId());
        response.setFullname(updatedUser.getFullname());
        response.setEmail(updatedUser.getEmail());
        response.setRole(updatedUser.getRole());

        return response;
    }
}
