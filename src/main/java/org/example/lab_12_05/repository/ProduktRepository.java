package org.example.lab_12_05.repository;

import org.example.lab_12_05.model.Produkt;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduktRepository extends JpaRepository<Produkt, Long> {
    
}
