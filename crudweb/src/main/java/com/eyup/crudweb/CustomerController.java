
package com.eyup.crudweb;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getAll(
            @RequestParam(required = false) String name) {

        if (name == null || name.isBlank()) {
            return repository.findAll();
        }

        String search = name.toLowerCase(Locale.ROOT);

        return repository.findAll().stream()
                .filter(c -> (
                    c.getFirstName() + " " + c.getLastName()
                ).toLowerCase(Locale.ROOT).contains(search))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {

        if (!isValid(customer) || customer.getId() != null) {
            return ResponseEntity.badRequest().build();
        }

        Customer saved = repository.save(customer);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(
            @PathVariable Long id,
            @RequestBody Customer customer) {

        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id).map(existing -> {
            existing.setFirstName(customer.getFirstName());
            existing.setLastName(customer.getLastName());

            return ResponseEntity.ok(repository.save(existing));

        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(Customer customer) {
        return customer != null
                && customer.getFirstName() != null
                && !customer.getFirstName().isBlank()
                && customer.getLastName() != null
                && !customer.getLastName().isBlank();
    }
}
