package com.users.servicemedianos.controllers;

import com.users.servicemedianos.dto.MedianoDTO;
import com.users.servicemedianos.dto.Response;
import com.users.servicemedianos.services.MedianoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medianos")
public class MedianoController {

    @Autowired
    private MedianoService medianoService;

    @GetMapping("/")
    public ResponseEntity<Response<List<MedianoDTO>>> getMedianos() {
        return ResponseEntity.ok(medianoService.getMedianos());
    }

    @PostMapping("/create")
    public ResponseEntity<?> createMediano(@RequestBody MedianoDTO medianoDTO) {
        return ResponseEntity.ok(medianoService.createMediano(medianoDTO));
    }

    @DeleteMapping("/delete/{medianoId}")
    public ResponseEntity<?> deleteMedianoById(@PathVariable String medianoId) {
        return ResponseEntity.ok(medianoService.deleteMedianoById(medianoId));

    }
    @GetMapping("/exists/{id}")
    public Boolean existsMedianoById(@PathVariable String id) {
        return medianoService.medianoExists(id);
    }
}
