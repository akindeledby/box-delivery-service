package dev.akindeleadebayo.box_delivery_service.repository;

import dev.akindeleadebayo.box_delivery_service.model.Box;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BoxRepository extends JpaRepository<Box, Long> {
    Optional<Box> findByTxRef(String txRef);
}
