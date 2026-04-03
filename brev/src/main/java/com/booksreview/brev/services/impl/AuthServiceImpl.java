package com.booksreview.brev.services.impl;

import com.booksreview.brev.config.CurrentUser;
import com.booksreview.brev.dto.*;
import com.booksreview.brev.exception.ResourceNotFoundException;
import com.booksreview.brev.jwt.JwtUtils;
import com.booksreview.brev.mapper.UserMapper;
import com.booksreview.brev.models.User;
import com.booksreview.brev.repositories.AuthRepository;
import com.booksreview.brev.services.AuthService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private AuthRepository authRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtils jwtUtils;
    private AuthenticationManager authManager;
    private CurrentUser currentUser;

    @Override
    public List<UserListDto> getAllUsers() {
        List<User> users = authRepository.findAll();
        return users.stream()
                .map((user) -> UserMapper.mapToUserList(user))
                .collect(Collectors.toList());
    }

    @Override
    public UserRegisReqDto getUserDetail(String username) {
        if(currentUser.isEqualsToCurrentUsername(username) == true){
            Optional<User> userOptional = authRepository.findByUsername(username);
            User user = userOptional
                    .orElseThrow(() -> new ResourceNotFoundException("Username '"+username+"' not found."));
            return UserMapper.mapToUserDetailDto(user);
        } else {
            throw new RuntimeException("You're NOT User '"+username+"'.");
        }
    }

    @Override
    public UserRegisResDto updateUserByUsername(String username, UserRegisReqDto userRegisReqDto) {
        Optional<User> userOptional = authRepository.findByUsername(username);
        User user = userOptional
                .orElseThrow(() -> new ResourceNotFoundException("Username '"+username+"' not found."));

        try {
            Boolean x = false;
            if(currentUser.isRoleAdmin() == true){
                x = true;
            } else {
                if(currentUser.isEqualsToCurrentUsername(username) == true){
                    x = true;
                }
            }

            if(x == true){
                user.setEmail(userRegisReqDto.getEmail());
                user.setPassword(passwordEncoder.encode(userRegisReqDto.getPassword()));
                user.setIsActive(userRegisReqDto.getIsActive());
                user.setPhoneNumber(userRegisReqDto.getPhoneNumber());
                user.setRole(userRegisReqDto.getRole());

                User updateUser = authRepository.save(user);
                return UserMapper.mapToRegistResDto(updateUser, "User updated successfully.");
            } else {
                throw new RuntimeException("This inActivation can only be done by ADMIN or "+username);
            }
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed update data Username: "+ username);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed update data Username: "+ username);
        }

    }

    @Override
    public String activatedUser(String username) {
        Optional<User> userOptional = authRepository.findByUsername(username);
        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("Username '"+username+"' not found."));

        try {
            user.setIsActive(true);
            authRepository.save(user);
            return "Username '"+username+"' has been ACTIVATED successfully.";
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed activated Username: "+ username);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed activated Username: "+ username);
        }
    }

    @Override
    public String inActiveUserByUsername(String username) {
        Optional<User> userOptional = authRepository.findByUsername(username);
        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("Username '"+username+"' not found."));

        try{
            Boolean x = false;
            if(currentUser.isRoleAdmin() == true){
                x = true;
            } else {
                if(currentUser.isEqualsToCurrentUsername(username) == true){
                    x = true;
                }
            }

            if(x == true){
                user.setIsActive(false);
                authRepository.save(user);
                return "Username '"+username+"' NOW is Not Active successfully.";
            } else {
                throw new RuntimeException("This inActivation can only be done by ADMIN or "+username);
            }
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed inActive Username: "+ username);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed inActive Username: "+ username);
        }
    }

    @Override
    public String deleteUserByUsername(String username) {
        authRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Username '"+username+"' not found."));

        try{
            authRepository.deleteByUsername(username); //delete user permanent
            return "Username "+username+" deleted successfully.";
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed delete Username: "+ username);
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed delete Username: "+ username);
        }

    }


    @Override
    public String resetPassword(ForgetPassword forgetPassword) {
        Optional<User> userOptional = authRepository.findByUsername(forgetPassword.getUsername());
        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("Username '"+forgetPassword.getUsername()+"' not found."));

        try{
            if(forgetPassword.getEmail().equals(user.getEmail()) == false){
                throw new RuntimeException("Email is invalid, Reset password FAILED. Please, try Again.");
            }

            //Construct new Password for reset Password
            String phoneNumber = user.getPhoneNumber();
            String lastFiveDigitsOfPhoneNumber = phoneNumber.substring(phoneNumber.length() - 5, phoneNumber.length() );
            String newPassword = forgetPassword.getUsername() +"@A"+ lastFiveDigitsOfPhoneNumber;

            user.setPassword(passwordEncoder.encode(newPassword));
            authRepository.save(user);

            return "The password from Username '"+forgetPassword.getUsername()+"' has been reset. The new password has the format 'username@A5digitLastNumberOfPhoneNumber' (example: 'user2@A39121' )";
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Forget Password for Username: "+ forgetPassword.getUsername());
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Forget Password for Username: "+ forgetPassword.getUsername());
        }

    }

    @Override
    public String changePassword(ChangePassword changePassword) {
        Optional<User> userOptional = authRepository.findByUsername(changePassword.getUsername());
        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("Username '"+changePassword.getUsername()+"' not found."));

        try{
            if(currentUser.isEqualsToCurrentUsername(user.getUsername()) == false){
                throw new RuntimeException("Only User '"+user.getUsername()+"' can change the password.");
            }

            if(changePassword.getEmail().equals(user.getEmail()) == false){
                throw new RuntimeException("Email is invalid, Reset password FAILED. Please, try Again.");
            }

            if(changePassword.getNewPassword().equals(changePassword.getReEnterNewPassword()) == false){
                throw new RuntimeException("New Password not match with reEntered new password. Please try again.");
            }

            user.setPassword(passwordEncoder.encode(changePassword.getNewPassword()));
            authRepository.save(user);
            return "Password of user '"+changePassword.getUsername()+"' has been changed successfully.";
        } catch (DataIntegrityViolationException e){
            throw new RuntimeException("Failed Change Password Username: "+ changePassword.getUsername());
        } catch (OptimisticLockingFailureException e){
            throw new RuntimeException("Failed Change Password Username: "+ changePassword.getUsername());
        }
    }

    @Override
    public UserRegisResDto registUser(UserRegisReqDto regisRequest) {
        if(authRepository.existsByUsername(regisRequest.getUsername()) == true){
            throw new RuntimeException("Username already exists.");
        }
        User userRegis = UserMapper.mapToUser(regisRequest);
        userRegis.setPassword(passwordEncoder.encode(regisRequest.getPassword()));
        User registeredUser = authRepository.save(userRegis);
        return UserMapper.mapToRegistResDto(registeredUser, "User registered successfully.");

//        catch (DataIntegrityViolationException e){
//            throw new RuntimeException("Failed regist Username '"+ regisRequest.getUsername()+"', Please try again later.");
//        } catch (OptimisticLockingFailureException e){
//            throw new RuntimeException("Failed regist Username '"+ regisRequest.getUsername()+"', Please try again later.");
//        }

    }

    @Override
    public LoginRes loginUser(LoginReq loginReq) {
        Optional<User> userOptional = authRepository.findByUsername(loginReq.getUsername());
        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("Username '"+loginReq.getUsername()+"' not registered."));

        if(user.getIsActive() == false){
            throw new RuntimeException("Username '"+loginReq.getUsername()+"' is NOT ACTIVE.");
        }

        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginReq.getUsername(),
                loginReq.getPassword()
            )
        );

        log.info("auth on AuthServiceImpl = "+auth);

        SecurityContextHolder.getContext().setAuthentication(auth);

        final UserDetails userDetails = (UserDetails) auth.getPrincipal();

        String username = userDetails.getUsername();
        final String jwtToken = jwtUtils.generateTokenJwt(username);
        final List<String> roles = auth.getAuthorities()
            .stream()
            .map(role -> role.getAuthority())
            .collect(Collectors.toList());

        log.info("ROLES Auth on AuthServiceImpl = "+roles);

        String role = roles.get(0);
        log.info("ROLE of Auth on AuthServiceImpl = "+role);

        log.info("USERNAME on AuthServiceImpl = "+username);
        log.info("JWT TOKEN on AuthServiceImpl = "+jwtToken);
        log.info("JWT extractExpiredJwt on AuthServiceImpl = "+jwtUtils.extractExpiredJwt(jwtToken));


        return new LoginRes().builder()
            .username(username)
            .role(role)
            .token(jwtToken)
            .type("Bearer")
            .expireIn(jwtUtils.extractExpiredJwt(jwtToken))
            .build();
    }

}
