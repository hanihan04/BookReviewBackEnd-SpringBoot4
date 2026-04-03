package com.booksreview.brev.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginReq {
    @Valid

    @NotNull(message = "Username is mandatory, minimal 4 chars.")
    @Size(min = 4, message = "Username is mandatory, minimal 4 chars.")
    private String username;

    @NotNull(message = "Password is mandatory, minimal 6 chars, for example Rahasia123!'.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[?.!@#$%&*])[a-zA-Z\\d?.!@#$%&*]{6,}$",
            message = "Password is mandatory, minimal 6 chars, for example Rahasia123!'.")
    private String password;

}
