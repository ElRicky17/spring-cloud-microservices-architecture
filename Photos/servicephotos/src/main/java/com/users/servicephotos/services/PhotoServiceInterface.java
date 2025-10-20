package com.users.servicephotos.services;

import com.users.servicephotos.dto.PhotoDTO;
import com.users.servicephotos.dto.Response;

import java.util.List;

public interface PhotoServiceInterface {
    Response<List<PhotoDTO>> getPhotosByMedianoId(String medianoId);
    Response<?> createPhoto(PhotoDTO photoDTO);
    Response<List<PhotoDTO>> getPhotos();
    Response<?> deletePhotoById(Long id);


}
