package com.users.servicephotos.controllers;

import com.users.servicephotos.dto.PhotoDTO;
import com.users.servicephotos.dto.Response;
import com.users.servicephotos.model.Photo;
import com.users.servicephotos.services.PhotoService;
import com.users.servicephotos.services.PhotoServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/fotos")
public class PhotoController {

    @Autowired
    private PhotoService photoService;

    @GetMapping("/")
    public ResponseEntity<Response<List<PhotoDTO>>> getPhotos() {
        return ResponseEntity.ok(photoService.getPhotos());
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPhoto(@RequestBody PhotoDTO photoDTO) {
        return ResponseEntity.ok(photoService.createPhoto(photoDTO));
    }


    @GetMapping("/{medianoId}")
    public ResponseEntity<Response<List<PhotoDTO>>> findByMedianoId(@PathVariable ("medianoId") String medianoId) {
        return ResponseEntity.ok(photoService.getPhotosByMedianoId(medianoId));

    }

    @DeleteMapping("/delete/{photoId}")
    public ResponseEntity<Response<?>> deletePhotoById(@PathVariable ("photoId") Long photoId) {
        return ResponseEntity.ok(photoService.deletePhotoById(photoId));
    }

}
