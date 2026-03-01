package com.maritime.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.maritime.entity.Sheet;
import com.maritime.entity.Vessel;
import com.maritime.repositories.SheetRepository;
import com.maritime.repositories.VesselRepository;

@Service
public class SheetService {

    @Autowired private SheetRepository sheetRepository;
    @Autowired private VesselRepository vesselRepository;

    public Sheet addSheet(Long vesselId, Sheet sheet) {
        Vessel vessel = vesselRepository.findById(vesselId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vessel not found"));
        
        sheet.setVessel(vessel);
        return sheetRepository.save(sheet);
    }

    public List<Sheet> getSheets(Long vesselId) {
        return sheetRepository.findByVesselIdOrderByCreatedOnDesc(vesselId);
    }
}