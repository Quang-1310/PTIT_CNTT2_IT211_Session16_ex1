package ra.edu.ptit_cntt2_it211_session16.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session16.model.Employee;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyễn Công Hưởng", 1500.0),
                new Employee(2L, "Phạm Tuấn Bình", 2000.0),
                new Employee(3L, "Nguyen Van A", 2500.0)
        );
    }
}
