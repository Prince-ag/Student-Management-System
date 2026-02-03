package dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDto {

    @NotBlank (message = "Name cannot be blank")
    private String name;
    @min(value =5 , message = "Age cannot be less than 5")
    @max(value = 90 , message = "Age cannot be more than 90")
    private int age;
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email can not be blanked")
    private String email;
}
