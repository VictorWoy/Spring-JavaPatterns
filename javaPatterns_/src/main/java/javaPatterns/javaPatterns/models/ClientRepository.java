package javaPatterns.javaPatterns.models;

import org.springframework.data.repository.CrudRepository;

public interface ClientRepository extends CrudRepository<Cliente, Long> {
    
}
