package com.maritime.controllers;

import com.maritime.dto.ApiResponse;
import com.maritime.entity.Vessel;
import com.maritime.services.VesselService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/vessels")
@CrossOrigin(origins = "*") // Required for Angular development
public class VesselController {

    @Autowired
    private VesselService vesselService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Vessel>>> getVessels() {
        List<Vessel> data = vesselService.getAllVessels();
        return ResponseEntity.ok(ApiResponse.success("Vessels fetched successfully", data));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Vessel>> addVessel(@RequestBody Vessel vessel) {
        Vessel savedVessel = vesselService.saveVessel(vessel);
        return ResponseEntity.ok(ApiResponse.success("Vessel added successfully", savedVessel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> removeVessel(@PathVariable Long id) {
        vesselService.deleteVessel(id);
        return ResponseEntity.ok(ApiResponse.success("Vessel deleted successfully", null));
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<Vessel>>> getVessels(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(required = false) List<String> statuses,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        // Default to Active/Maintenance if no status provided
        if (statuses == null || statuses.isEmpty()) {
            statuses = Arrays.asList("Active", "Maintenance");
        }

        PageRequest pageable = PageRequest.of(page, size, Sort.by("createdOn").descending());
        Page<Vessel> data = vesselService.getVesselsPaged(name, statuses, pageable);
        return ResponseEntity.ok(ApiResponse.success("Vessels fetched", data));
    }

    // UPDATE Vessel (Edit)
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Vessel>> updateVessel(@PathVariable Long id, @RequestBody Vessel vesselDetails) {
        Vessel updatedVessel = vesselService.updateVessel(id, vesselDetails);
        return ResponseEntity.ok(ApiResponse.success("Vessel updated successfully", updatedVessel));
    }

    // SOFT DELETE (Change Status)
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Vessel>> changeStatus(@PathVariable Long id, @RequestParam String status) {
        Vessel vessel = vesselService.updateStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Status changed to " + status, vessel));
    }
    
}