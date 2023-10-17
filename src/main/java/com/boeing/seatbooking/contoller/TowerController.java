package com.boeing.seatbooking.contoller;

import com.boeing.seatbooking.Entity.Tower;
import com.boeing.seatbooking.service.TowerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/towers")
public class TowerController {

    @Autowired
    private TowerService towerService;

    // Get tower by seat ID
    @GetMapping("/{seatId}")
    public Tower getTowerBySeatId(@PathVariable int seatId) {
        return towerService.getTowerBySeatId(seatId);
    }

    // Create new tower
    @PostMapping("/")
    public void createTower(@RequestBody Tower tower) {
        towerService.saveTower(tower);
    }

    // Update tower
    @PutMapping("/")
    public void updateTower(@RequestBody Tower tower) {
        towerService.updateTower(tower);
    }

    // Delete tower by seat ID
    @DeleteMapping("/{seatId}")
    public void deleteTowerBySeatId(@PathVariable int seatId) {
        towerService.deleteTowerBySeatId(seatId);
    }
}
