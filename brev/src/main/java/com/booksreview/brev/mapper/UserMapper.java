package com.booksreview.brev.mapper;

import com.booksreview.brev.dto.UserListDto;
import com.booksreview.brev.dto.UserRegisReqDto;
import com.booksreview.brev.dto.UserRegisResDto;
import com.booksreview.brev.models.User;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper {
    public static UserRegisResDto mapToRegistResDto(User user, String message) {
        UserRegisResDto userDto = UserRegisResDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .message(message != null ? message : "User FAILED registered, please try again." )
                .build();
        return userDto;
    }

    public static User mapToUser(UserRegisReqDto userDto) {
        User user = User.builder()
                .username(userDto.getUsername())
                .password(userDto.getPassword())
                .email(userDto.getEmail())
                .phoneNumber(userDto.getPhoneNumber())
                .role(userDto.getRole())
                .isActive(true)
                .createdAt(userDto.getCreatedAt())
                .updatedAt(userDto.getUpdatedAt())
                .build();
        return user;
    }

    public static UserListDto mapToUserList(User user) {
        UserListDto userDto = UserListDto.builder()
                .username(user.getUsername())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .build();
        return userDto;
    }

    public static UserRegisReqDto mapToUserDetailDto(User user) {
        UserRegisReqDto userDto = UserRegisReqDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .password("***")
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
        return userDto;
    }

}
