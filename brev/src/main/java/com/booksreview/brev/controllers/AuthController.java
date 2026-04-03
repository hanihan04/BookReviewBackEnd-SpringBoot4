package com.booksreview.brev.controllers;


import com.booksreview.brev.dto.*;
import com.booksreview.brev.services.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class AuthController {
    private AuthService authService;

    @GetMapping("/user-mgmt")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<List<UserListDto>> getAllUsers(){
        List<UserListDto> listUsers = authService.getAllUsers();
        return ResponseEntity.ok(listUsers);
    }

    @GetMapping("/user-mgmt/{username}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<UserRegisReqDto> getUserProfile(@PathVariable("username") String username){
        return ResponseEntity.ok(authService.getUserDetail(username));
    }

    @PutMapping("/user-mgmt/{username}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<UserRegisResDto> updateUserByUsername(
            @PathVariable("username") String username,
            @Valid @RequestBody UserRegisReqDto userRegisReqDto
    ){
        UserRegisResDto updateUser = authService.updateUserByUsername(username, userRegisReqDto);
        return ResponseEntity.ok(updateUser);
    }

    @PostMapping("/user-mgmt/activate-user/{username}")
    @PreAuthorize("hasAllAuthorities('ADMIN')")
    public ResponseEntity<String> activateUserByUsername(@PathVariable("username") String username){
        return ResponseEntity.ok(authService.activatedUser(username));
    }

    @DeleteMapping("/user-mgmt/{username}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<String> inActiveUserByUsername(@PathVariable("username") String username){
        return ResponseEntity.ok(authService.inActiveUserByUsername(username));
    }

    @DeleteMapping("/user-mgmt/delete-user/{username}") //Delete permanen
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<String> deleteUserByUsername(@PathVariable("username") String username){
        return ResponseEntity.ok(authService.deleteUserByUsername(username));
    }

    @PostMapping("/user-mgmt/forgetPassword")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ForgetPassword forgetPassword){
        return ResponseEntity.ok(authService.resetPassword(forgetPassword));
    }

    @PostMapping("/user-mgmt/changePassword")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    public ResponseEntity<String> changePassword(@Valid @RequestBody ChangePassword changePassword){
        return ResponseEntity.ok(authService.changePassword(changePassword));
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisResDto> registUser(@Valid @RequestBody UserRegisReqDto regisRequest){
        UserRegisResDto userRegisReqDto = authService.registUser(regisRequest);
        return new ResponseEntity<>(userRegisReqDto, HttpStatus.CREATED);
    }

   @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
   public ResponseEntity<?> signInUser(@Valid @RequestBody LoginReq loginReq){
        LoginRes logedIn = authService.loginUser(loginReq);
        return ResponseEntity.ok(logedIn);
   }
}
