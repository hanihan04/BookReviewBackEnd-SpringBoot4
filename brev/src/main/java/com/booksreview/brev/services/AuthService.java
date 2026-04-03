package com.booksreview.brev.services;

import com.booksreview.brev.dto.*;
import jakarta.validation.Valid;
import java.util.List;

public interface AuthService {
    List<UserListDto> getAllUsers();

    UserRegisReqDto getUserDetail(String username);

    UserRegisResDto updateUserByUsername(String username, @Valid UserRegisReqDto userRegisReqDto);

    String activatedUser(String username);

    String inActiveUserByUsername(String username);

    String deleteUserByUsername(String username);

    String resetPassword(@Valid ForgetPassword forgetPassword);

    String changePassword(@Valid ChangePassword changePassword);

    UserRegisResDto registUser(@Valid UserRegisReqDto regisRequest);

    LoginRes loginUser(@Valid LoginReq loginReq);

}
