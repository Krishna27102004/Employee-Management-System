package com.mphasis.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mphasis.dto.EmployeeDTO;
import com.mphasis.entity.Employee;
import com.mphasis.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO dto) {

        Employee employee = new Employee();
        BeanUtils.copyProperties(dto, employee);

        Employee saved = repository.save(employee);

        BeanUtils.copyProperties(saved, dto);

        return dto;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        return repository.findAll()
                .stream()
                .map(emp -> {
                    EmployeeDTO dto = new EmployeeDTO();
                    BeanUtils.copyProperties(emp, dto);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {

        Employee employee = repository.findById(id).get();

        EmployeeDTO dto = new EmployeeDTO();

        BeanUtils.copyProperties(employee, dto);

        return dto;
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {

        Employee employee = repository.findById(id).get();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        repository.save(employee);

        return dto;
    }

    @Override
    public void deleteEmployee(Long id) {

        repository.deleteById(id);

    }

}