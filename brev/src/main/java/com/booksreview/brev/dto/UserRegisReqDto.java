package com.booksreview.brev.dto;

import com.booksreview.brev.models.Roles;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRegisReqDto {
    @Valid
    private Long id;

    @NotNull(message = "Username is mandatory, minimal 4 chars.")
    @Size(min = 4, message = "Username is mandatory, minimal 4 chars.")
    private String username;

    @NotNull(message = "Password is mandatory, minimal 6 chars, for example Rahasia123!'.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[?.!@#$%&*])[a-zA-Z\\d?.!@#$%&*]{6,}$",
            message = "Password is mandatory, minimal 6 chars, for example Rahasia123!'.")
    private String password;

    @NotNull(message = "Email is mandatory, for example 'abcd@mail.com'.")
    @Email(message = "Email format is not valid, for example 'abcd@mail.com'.")
    private String email;

    @NotNull(message = "Phone Number is mandatory, minimal 8 chars.")
    @Size(min = 8, message = "Phone Number is mandatory, minimal 8 chars.")
    private String phoneNumber;

    private Roles role;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
