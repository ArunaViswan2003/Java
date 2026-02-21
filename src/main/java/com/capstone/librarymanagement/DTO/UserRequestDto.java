package com.capstone.librarymanagement.DTO;
import com.capstone.librarymanagement.enumerator.Role;
import com.capstone.librarymanagement.enumerator.Status;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "Email must be a valid format (e.g., user@example.com)")
    private String email;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @Pattern(regexp = "^[0-9]{10,12}$",
            message = "Phone number must contain 10 to 12 digits")
    private String phone;
    private String password;
    private String address;
    private String externalId;
    @JsonProperty("role")
    private Role role;
    @JsonProperty("status")
    private Status status;
}
