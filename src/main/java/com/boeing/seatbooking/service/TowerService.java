package com.boeing.seatbooking.service;

import com.boeing.seatbooking.Entity.Tower;
import com.boeing.seatbooking.Repository.TowerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TowerService {

    @Autowired
    private TowerRepository towerRepository;

    // Get tower by seat ID
    public Tower getTowerBySeatId(int seatId) {
        return towerRepository.findById(seatId).orElse(null);
    }

    // Save tower
    public void saveTower(Tower tower) {
        towerRepository.save(tower);
    }

    // Update tower
    public void updateTower(Tower tower) {
        towerRepository.save(tower);
    }

    // Delete tower by seat ID
    public void deleteTowerBySeatId(int seatId) {
        towerRepository.deleteById(seatId);
    }
}
