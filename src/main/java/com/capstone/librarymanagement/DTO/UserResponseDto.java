package com.capstone.librarymanagement.DTO;
import com.capstone.librarymanagement.enumerator.Role;
import com.capstone.librarymanagement.enumerator.Status;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto {
    private Long id;

    @Email(message = "Invalid email format")
    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$",
            message = "Email must be a valid format (e.g., user@example.com)")
    private String email;
    private String fullName;
    @JsonProperty("role")
    private Role role;
    @JsonProperty("status")
    private Status status;

    @Pattern(regexp = "^[0-9]{10,12}$",
            message = "Phone number must contain 10 to 12 digits")
    private String phone;
    private String address;
    private String externalId;
}
