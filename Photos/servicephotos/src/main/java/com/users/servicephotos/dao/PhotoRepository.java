package com.users.servicephotos.dao;

import com.users.servicephotos.dto.PhotoDTO;
import com.users.servicephotos.model.Photo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PhotoRepository extends JpaRepository<Photo, Long> {
    List<Photo> findByMedianoId(String medianoId);
}
