package com.h3ydhruv.SpringbootWebTutorial.services;

import com.h3ydhruv.SpringbootWebTutorial.dto.EmployeeDTO;
import com.h3ydhruv.SpringbootWebTutorial.entities.EmployeeEntity;
import com.h3ydhruv.SpringbootWebTutorial.repositories.EmployeeRepository;

import org.modelmapper.ModelMapper;
import org.springframework.util.ReflectionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDTO> getEmployeeById(Long employeeId) {
        Optional<EmployeeEntity> employeeEntity =  employeeRepository.findById(employeeId);
        return Optional.ofNullable(modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

    public List<EmployeeDTO> getEmployeeByEmail(String eMail) {
        List<EmployeeEntity> employeeEntities =  employeeRepository.findAllByEmail(eMail);
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList());
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeEntity> employeeEntities =  employeeRepository.findAll();
        return employeeEntities
                .stream()
                . map(employeeEntity -> modelMapper.map(employeeEntity,EmployeeDTO.class))
                .collect(Collectors.toList(  ));
    }

    public EmployeeDTO createEmployee(EmployeeDTO inputEmployee) {
        EmployeeEntity inputEmployeeEntity = modelMapper.map(inputEmployee,EmployeeEntity.class);
        EmployeeEntity employeeEntity = employeeRepository.save(inputEmployeeEntity);
        return modelMapper.map(employeeEntity,EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO updatedEmployeeData) {
        EmployeeEntity inputEmployeeEntity = modelMapper.map(updatedEmployeeData, EmployeeEntity.class);
        if(employeeRepository.findById(employeeId).isEmpty()){
            EmployeeEntity employeeEntity = employeeRepository.save(inputEmployeeEntity);
            employeeEntity.setId(employeeId);
            return modelMapper.map(employeeEntity, EmployeeDTO.class);
        }
        inputEmployeeEntity.setId(employeeId);
        EmployeeEntity employeeEntity = employeeRepository.save(inputEmployeeEntity);
        return modelMapper.map(employeeEntity,EmployeeDTO.class);
    }


    public ResponseEntity<String> deleteEmployeeById(Long employeeId) {
        if(!employeeExistsById(employeeId)) {
            return ResponseEntity.badRequest().body("Employee with employee ID: " + employeeId + " is not found...");
        }
        employeeRepository.deleteById(employeeId);
        return ResponseEntity.ok().body("Employee has been deleted");
    }


    public EmployeeDTO updatePartialEmployeeByID(Long employeeId, Map<String, Object> partialEmployeeData) {
        if (!employeeExistsById(employeeId)) return null;
        else {
            EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();
            partialEmployeeData.forEach((field, value) -> {
                Field fieldToUpdate = ReflectionUtils.findField(EmployeeEntity.class, field) ;
                if(fieldToUpdate == null) throw new IllegalArgumentException("Field " + field +" not found");
                fieldToUpdate.setAccessible(true);
                ReflectionUtils.setField(fieldToUpdate,employeeEntity,value);
            }) ;
            employeeRepository.save(employeeEntity);
            return modelMapper.map(employeeEntity,EmployeeDTO.class);
        }
    }

    public boolean employeeExistsById(Long employeeId){
        return employeeRepository.existsById(employeeId);
    }
}
