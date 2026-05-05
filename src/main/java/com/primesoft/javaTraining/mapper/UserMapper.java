//package com.primesoft.javaTraining.mapper;
//
//import com.primesoft.javaTraining.dto.UserDTO;
//import com.primesoft.javaTraining.entity.User;
//
//public class UserMapper {
//    public static User toEntity(UserDTO dto) {
//        User user = new User();
//        user.setId(dto.getId());
//        user.setName(dto.getUserName());     // mapping
//        user.setEmail(dto.getEmailId());     // mapping
//        return user;
//    }
//
//    public static UserDTO toDTO(User user) {
//        UserDTO dto = new UserDTO();
//        dto.setId(user.getId());
//        dto.setUserName(user.getName());     // mapping
//        dto.setEmailId(user.getEmail());     // mapping
//        return dto;
//    }
//}
