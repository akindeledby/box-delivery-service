package dev.akindeleadebayo.box_delivery_service.repository;

import dev.akindeleadebayo.box_delivery_service.model.Box;
import dev.akindeleadebayo.box_delivery_service.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByBox(Box box);
}