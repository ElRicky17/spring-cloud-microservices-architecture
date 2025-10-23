package com.users.servicemedianos.services;

import com.users.servicemedianos.dao.MedianoRepository;
import com.users.servicemedianos.dto.MedianoDTO;
import com.users.servicemedianos.dto.Response;
import com.users.servicemedianos.model.Mediano;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedianoService implements MedianoServiceInterface {

    private final MedianoRepository medianoRepository;

    @Override
    public Response<?> createMediano(MedianoDTO medianoDTO) {
        Mediano mediano = new Mediano();
        mediano.setName(medianoDTO.getName());
        mediano.setHeight(medianoDTO.getHeight());
        mediano.setEmail(medianoDTO.getEmail());
        Mediano savedMediano = medianoRepository.save(mediano);

        MedianoDTO result = new MedianoDTO(
                savedMediano.getId(),
                savedMediano.getName(),
                savedMediano.getHeight(),
                savedMediano.getEmail()
        );

        return Response.<MedianoDTO>builder()
                .statusCode(HttpStatus.CREATED.value())
                .message("Mediano Createdo")
                .data(result)
                .build();


    }

    @Override
    public Response<List<MedianoDTO>> getMedianos() {
        List<MedianoDTO> medianos = medianoRepository.findAll()
                .stream()
                .map(mediano -> {
                    return new MedianoDTO(
                            mediano.getId(),
                            mediano.getName(),
                            mediano.getHeight(),
                            mediano.getEmail()
                    );
                }).toList();

        return Response.<List<MedianoDTO>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Medianos obtenidos exitosamente")
                .data(medianos)
                .build();
    }

    @Override
    public Response<?> deleteMedianoById(String id) {
        medianoRepository.deleteById(id);

        return Response.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Mediano eliminado exitosamente")
                .build();
    }

    @Override
    public Boolean medianoExists(String medianoId) {
        return  medianoRepository.existsById(medianoId);
    }

}
