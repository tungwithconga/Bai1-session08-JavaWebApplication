package ra.bai2ss08.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import ra.bai2ss08.dto.EmployeeDto;

@Controller
@RequestMapping("/hr")
public class EmployeeController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }

    @PostMapping("/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form"; // Quay lại form nếu có lỗi
        }

        // Gọi Service lưu vào DB...
        model.addAttribute("message", "Thêm nhân viên thành công!");
        return "employee-success";
    }
}
