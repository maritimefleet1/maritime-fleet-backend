package com.maritime.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maritime.entity.Sheet;
import com.maritime.services.SheetService;

@RestController
@RequestMapping("/api/vessels/{vesselId}/sheets")
public class SheetController {

    @Autowired private SheetService sheetService;

    @PostMapping
    public Sheet create(@PathVariable Long vesselId, @RequestBody Sheet sheet) {
        return sheetService.addSheet(vesselId, sheet);
    }

    @GetMapping
    public List<Sheet> getAll(@PathVariable Long vesselId) {
        return sheetService.getSheets(vesselId);
    }
}