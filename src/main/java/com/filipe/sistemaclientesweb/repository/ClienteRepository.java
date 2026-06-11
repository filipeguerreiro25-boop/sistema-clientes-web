package com.filipe.sistemaclientesweb.repository;

import com.filipe.sistemaclientesweb.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, String> {

}