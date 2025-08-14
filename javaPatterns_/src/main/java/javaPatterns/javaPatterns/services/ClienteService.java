package javaPatterns.javaPatterns.services;


import javaPatterns.javaPatterns.models.Cliente;
import org.springframework.stereotype.Service;

public interface ClienteService {

    Iterable<Cliente> getAll();

    Cliente getById(Long id);

    void create(Cliente cliente);

    void update(Long id, Cliente cliente);

    void delete(Long id);

}
