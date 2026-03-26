package com.edutech.logisticsmanagementandtrackingsystem.Controller;
 
 
import com.edutech.logisticsmanagementandtrackingsystem.entity.Cargo;
import com.edutech.logisticsmanagementandtrackingsystem.entity.Driver;
import com.edutech.logisticsmanagementandtrackingsystem.service.CargoService;
import com.edutech.logisticsmanagementandtrackingsystem.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
 
import java.util.List;
import java.util.Map;
 
@RestController
@RequestMapping("/api/business")
public class BusinessController {
 
    @Autowired
    private CargoService cargoService;
 
    @Autowired
    private DriverService driverService;
 
    @PostMapping("/cargo")
    public Cargo addCargo(@RequestBody Cargo cargo) {
        return cargoService.addCargo(cargo);
    }
 
    @GetMapping("/drivers")
    public List<Driver> getDrivers() {
        return driverService.getAllDrivers();
    }
 
    @PostMapping("/assign-cargo")
    public Map<String, String> assign(
            @RequestParam Long cargoId,
            @RequestParam Long driverId) {
 
        cargoService.assignCargo(cargoId, driverId);
        return Map.of("message", "Cargo assigned successfully.");
    }
}