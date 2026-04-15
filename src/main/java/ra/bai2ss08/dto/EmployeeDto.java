package ra.bai2ss08.dto;

import jakarta.validation.constraints.*;

public class EmployeeDto {

    @Min(value = 18, message = "Tuổi phải từ 18")
    @Max(value = 60, message = "Tuổi không được quá 60")
    private int age;

    @Email(message = "Email không hợp lệ")
    @NotBlank(message = "Email không được để trống")
    private String email;

    // Getters & Setters
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
