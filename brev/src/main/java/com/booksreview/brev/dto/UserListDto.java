package com.booksreview.brev.dto;

import com.booksreview.brev.models.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserListDto {
    private String username;
    private Roles role;
    private Boolean isActive;
}
