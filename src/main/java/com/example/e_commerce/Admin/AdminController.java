package com.example.e_commerce.Admin;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("e-commerce/api/v1/admin/")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("add")
    public String addAdmin(@RequestBody AdminDTO adminDTO){
        return adminService.saveAdmin(adminDTO);
    }

    @PutMapping("updateProfile")
    public String updateAdminProfile(@RequestBody AdminDTO adminDTO, HttpServletRequest request) {
        return adminService.updateAdminRecord(adminDTO, request);
    }

}
