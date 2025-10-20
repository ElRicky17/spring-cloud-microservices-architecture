package com.users.servicemedianos.dao;

import com.users.servicemedianos.model.Mediano;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedianoRepository extends JpaRepository<Mediano, String> {
}
