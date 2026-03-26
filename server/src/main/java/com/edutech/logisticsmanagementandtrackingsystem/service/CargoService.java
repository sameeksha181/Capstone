package com.edutech.logisticsmanagementandtrackingsystem.service;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.edutech.logisticsmanagementandtrackingsystem.entity.Cargo;
import com.edutech.logisticsmanagementandtrackingsystem.entity.Driver;
import com.edutech.logisticsmanagementandtrackingsystem.repository.CargoRepository;
import com.edutech.logisticsmanagementandtrackingsystem.repository.DriverRepository;
 
import javax.persistence.EntityNotFoundException;
import java.util.List;
 
@Service
public class CargoService {
 
    @Autowired CargoRepository repo;
    @Autowired DriverRepository driverRepo;
 
    public Cargo addCargo(Cargo c) { return repo.save(c); }
    public Cargo getById(Long id) { return repo.findById(id).get(); }
    public List<Cargo> getByDriver(Long id) { return repo.findByDriverId(id); }
 
    public void assignCargo(Long cargoId, Long driverId) {
        Cargo c = repo.findById(cargoId).get();
        c.setDriver(driverRepo.findById(driverId).get());
        repo.save(c);
    }
 
    public Cargo updateStatus(Long id, String status) {
        Cargo c = repo.findById(id).get();
        c.setStatus(status);
        return repo.save(c);
    }
}