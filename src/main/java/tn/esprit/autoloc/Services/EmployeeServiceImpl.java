package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Entities.Employee;
import tn.esprit.autoloc.Repositories.AgenceRepository;
import tn.esprit.autoloc.Repositories.EmployeeRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service

@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployee {
    private final EmployeeRepository employeeRepository;
    private final AgenceRepository agenceRepository;
    @Override
    public Employee ajouterEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void supprimerEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<Employee> recupererEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Set<Employee> findEmployees() {
        return new HashSet<>(employeeRepository.findAll());
    }

    @Override
    public Employee recupererEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }
    @Override
    public Employee modifierEmployee(Employee employee) {
        if (employeeRepository.existsById(employee.getIdEmployee())) {
            return employeeRepository.save(employee);
        }
        throw new RuntimeException("Employee introuvable avec l'id : " + employee.getIdEmployee());
    }
    @Override
    public Employee desaffecterEmploye(Long idEmploye) {
        Employee employee = employeeRepository.findById(idEmploye).orElseThrow(() -> new RuntimeException("Employee introuvable " ));
        employee.setAgence(null);
        return employeeRepository.save(employee);
    }
    @Override
    public Employee affecterEmploye(Long idEmploye, Long idAgence) {
        Employee employee = employeeRepository.findById(idEmploye)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable"));

        employee.setAgence(agence);

        return employeeRepository.save(employee);
    }


}