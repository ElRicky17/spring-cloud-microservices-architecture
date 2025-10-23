package com.users.servicephotos.services;


import com.users.servicephotos.client.MedianoClient;
import com.users.servicephotos.dao.PhotoRepository;
import com.users.servicephotos.dto.PhotoDTO;
import com.users.servicephotos.dto.Response;
import com.users.servicephotos.model.Photo;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhotoService implements PhotoServiceInterface {


    private final PhotoRepository photoRepository;
    private final MedianoClient medianoClient;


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
    @CircuitBreaker(name = "medianoService", fallbackMethod = "fallbackCreatePhoto")
    @Retry(name = "medianoService")
    public Response<?> createPhoto(PhotoDTO photoDTO) {

        boolean exists = medianoClient.existsById(photoDTO.getMedianoId());

        if (!exists) {
            return Response.<PhotoDTO>builder()
                    .statusCode(HttpStatus.BAD_REQUEST.value())
                    .message("El mediano con id " + photoDTO.getMedianoId() + " no existe.")
                    .build();
        }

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

    public Response<?> fallbackCreatePhoto(PhotoDTO photoDTO, Throwable throwable) {
        return Response.builder()
                .statusCode(HttpStatus.SERVICE_UNAVAILABLE.value())
                .message("No se pudo validar porque el servicio de medianos no esta disponible.")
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
