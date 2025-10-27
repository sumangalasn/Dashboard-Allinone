
package com.example.admin.controller;

import com.example.admin.entity.Client;
import com.example.admin.repository.ClientRepository;
import com.example.admin.entity.Employee;
import com.example.admin.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminManagementController {

    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;

    public AdminManagementController(ClientRepository clientRepository, EmployeeRepository employeeRepository) {
        this.clientRepository = clientRepository;
        this.employeeRepository = employeeRepository;
    }

    // Clients CRUD
    @GetMapping("/clients")
    public ResponseEntity<List<Client>> getClients() { return ResponseEntity.ok(clientRepository.findAll()); }

    @PostMapping("/clients")
    public ResponseEntity<Client> createClient(@RequestBody Client c) { return ResponseEntity.ok(clientRepository.save(c)); }

    @PutMapping("/clients/{id}")
    public ResponseEntity<Client> updateClient(@PathVariable Long id, @RequestBody Client c) {
        c.setId(id); return ResponseEntity.ok(clientRepository.save(c));
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) { clientRepository.deleteById(id); return ResponseEntity.noContent().build(); }

    // Employees CRUD
    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getEmployees() { return ResponseEntity.ok(employeeRepository.findAll()); }

    @PostMapping("/employees")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee e) { return ResponseEntity.ok(employeeRepository.save(e)); }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee e) {
        e.setId(id); return ResponseEntity.ok(employeeRepository.save(e));
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) { employeeRepository.deleteById(id); return ResponseEntity.noContent().build(); }
}
