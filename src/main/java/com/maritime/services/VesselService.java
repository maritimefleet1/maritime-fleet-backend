package com.maritime.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.maritime.entity.Sheet;
import com.maritime.entity.Vessel;
import com.maritime.repositories.SheetRepository;
import com.maritime.repositories.VesselRepository;

import java.util.List;

@Service
public class VesselService {

    @Autowired
    private VesselRepository vesselRepository;

    @Autowired
    private SheetRepository sheetRepository;

    public List<Vessel> getAllVessels() {
        return vesselRepository.findAll();
    }

    public Vessel saveVessel(Vessel vessel) {
        Vessel savedVessel = vesselRepository.save(vessel);
        Sheet initialSheet = new Sheet();
        initialSheet.setSheetName("Default Sheet");
        initialSheet.setVessel(savedVessel);
        sheetRepository.save(initialSheet); 
        return savedVessel;
    }

    public void deleteVessel(Long id) {
        if (!vesselRepository.existsById(id)) {
            throw new RuntimeException("Cannot delete: Vessel not found.");
        }
        vesselRepository.deleteById(id);
    }
    public Page<Vessel> getVesselsPaged(String name, List<String> statuses, Pageable pageable) {
    return vesselRepository.findByNameContainingIgnoreCaseAndStatusIn(name, statuses, pageable);
}

public void softDelete(Long id) {
    Vessel vessel = vesselRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Vessel not found"));
    vessel.setStatus("Deleted"); // Just change the status
    vesselRepository.save(vessel);
}
public Vessel updateVessel(Long id, Vessel vesselDetails) {
    Vessel vessel = vesselRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Vessel not found with id: " + id));

    // Update fields
    vessel.setName(vesselDetails.getName());
    vessel.setImo(vesselDetails.getImo());
    vessel.setType(vesselDetails.getType());
    vessel.setStatus(vesselDetails.getStatus());

    return vesselRepository.save(vessel);
}

public Vessel updateStatus(Long id, String status) {
    Vessel vessel = vesselRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Vessel not found"));
    vessel.setStatus(status);
    return vesselRepository.save(vessel);
}
}
