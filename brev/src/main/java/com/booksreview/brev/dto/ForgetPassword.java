package com.booksreview.brev.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ForgetPassword {
    @Valid

    @NotNull(message = "Username is mandatory, minimal 4 chars.")
    @Size(min = 4, message = "Username is mandatory, minimal 4 chars.")
    private String username;

    @NotNull(message = "Email is mandatory, for example 'abcd@mail.com'.")
    @Email(message = "Email format is not valid, for example 'abcd@mail.com'.")
    private String email;
}
