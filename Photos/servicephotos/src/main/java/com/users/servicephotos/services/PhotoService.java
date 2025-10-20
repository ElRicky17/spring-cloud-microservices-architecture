package com.users.servicephotos.services;


import com.users.servicephotos.dao.PhotoRepository;
import com.users.servicephotos.dto.PhotoDTO;
import com.users.servicephotos.dto.Response;
import com.users.servicephotos.model.Photo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhotoService implements PhotoServiceInterface {


    private final PhotoRepository photoRepository;


    @Override
    public Response<List<PhotoDTO>> getPhotosByMedianoId(String medianoId) {

        List<PhotoDTO> photosList =  photoRepository.findByMedianoId(medianoId)
                .stream().map(
                        photo -> {
                            return new PhotoDTO(
                                    photo.getId(),
                                    photo.getPath(),
                                    photo.getDescription(),
                                    photo.getCreated(),
                                    photo.getMedianoId()

                            );

                        }
                ).toList();

        return Response.<List<PhotoDTO>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(photosList.isEmpty() ? "No fotos con es aid" : "Se han obtenido las fotos")
                .data(photosList)
                .build();

    }

    @Override
    public Response<?> createPhoto(PhotoDTO photoDTO) {

        Photo photo = new Photo();
        photo.setPath(photoDTO.getPath());
        photo.setDescription(photoDTO.getDescription());
        photo.setMedianoId(photoDTO.getMedianoId());
        Photo savedPhoto = photoRepository.save(photo);

        PhotoDTO result = new PhotoDTO(
                savedPhoto.getId(),
                savedPhoto.getPath(),
                savedPhoto.getDescription(),
                savedPhoto.getCreated(),
                savedPhoto.getMedianoId()
        );

        return Response.<PhotoDTO>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Foto creada exitosamente")
                .data(result)
                .build();

    }

    @Override
    public Response<List<PhotoDTO>> getPhotos() {
        List<PhotoDTO> photos = photoRepository.findAll()
                .stream()
                .map(photo -> {
                    return new PhotoDTO(
                            photo.getId(),
                            photo.getPath(),
                            photo.getDescription(),
                            photo.getCreated(),
                            photo.getMedianoId()

                    );
                }
                ).toList();
        return Response.<List<PhotoDTO>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Fotos obtenidas exitosamente")
                .data(photos)
                .build();
    }

    @Override
    public Response<?> deletePhotoById(Long id) {
        photoRepository.deleteById(id);

        return Response.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Foto borrada exitosamente")
                .build();

    }


}
