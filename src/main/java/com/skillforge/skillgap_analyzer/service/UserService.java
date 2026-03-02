// package com.skillforge.skillgap_analyzer.service;

// import com.skillforge.skillgap_analyzer.entity.User;
// import com.skillforge.skillgap_analyzer.dto.RegisterRequest;
// import com.skillforge.skillgap_analyzer.repository.UserRepository;
// import org.springframework.stereotype.Service;

// @Service
// public class UserService {
    
//     private final UserRepository userRepository;

//     public UserService(UserRepository userRepository){
//         this.userRepository = userRepository;
//     }

//     public User register(RegisterRequest request){
//         User user = new User();
//         user.setName(request.getName());
//         user.setEmail(request.getEmail());
//         user.setPassword(request.getPassword());  // encrpty later
//         user.setRole("STUDENT");
//         user.setEnabled(true);

//         return userRepository.save(user);
//     }
// }
