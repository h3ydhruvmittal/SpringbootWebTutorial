package com.h3ydhruv.SpringbootWebTutorial.repositories;

import com.h3ydhruv.SpringbootWebTutorial.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long > {
    EmployeeEntity findByName(String name);

    EmployeeEntity findByEmail(String eMail);

    List<EmployeeEntity> findAllByEmail(String eMail);
}
