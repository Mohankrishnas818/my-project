package com.boeing.seatbooking.service;


import com.boeing.seatbooking.Entity.Admin;
import com.boeing.seatbooking.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // Get admin by ID
    public Admin getAdminById(int id) {
        return adminRepository.findById(id).orElse(null);
    }

    // Save admin
    public void saveAdmin(Admin admin) {
        adminRepository.save(admin);
    }

    // Update admin
    public void updateAdmin(Admin admin) {
        adminRepository.save(admin);
    }

    // Delete admin by ID
    public void deleteAdminById(int id) {
        adminRepository.deleteById(id);
    }
}