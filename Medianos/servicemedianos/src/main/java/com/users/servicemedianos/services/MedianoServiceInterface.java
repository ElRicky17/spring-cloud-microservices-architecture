package com.users.servicemedianos.services;

import com.users.servicemedianos.dto.MedianoDTO;
import com.users.servicemedianos.dto.Response;

import java.util.List;

public interface MedianoServiceInterface {
    Response<?> createMediano(MedianoDTO medianoDTO);
    Response<List<MedianoDTO>> getMedianos();
    Response<?> deleteMedianoById(String id);
    Boolean medianoExists(String medianoId);
}
