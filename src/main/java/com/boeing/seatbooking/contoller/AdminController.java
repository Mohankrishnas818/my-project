package com.boeing.seatbooking.contoller;

import com.boeing.seatbooking.Entity.Admin;
import com.boeing.seatbooking.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Get admin by ID
    @GetMapping("/{id}")
    public Admin getAdminById(@PathVariable int id) {
        return adminService.getAdminById(id);
    }

    // Create new admin
    @PostMapping("/")
    public void createAdmin(@RequestBody Admin admin) {
        adminService.saveAdmin(admin);
    }

    // Update admin
    @PutMapping("/{id}")
    public void updateAdmin(@PathVariable int id, @RequestBody Admin admin) {
        admin.setAdminId(id);
        adminService.updateAdmin(admin);
    }

    // Delete admin by ID
    @DeleteMapping("/{id}")
    public void deleteAdmin(@PathVariable int id) {
        adminService.deleteAdminById(id);
    }
}