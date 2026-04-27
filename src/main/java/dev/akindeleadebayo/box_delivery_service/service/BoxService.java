package dev.akindeleadebayo.box_delivery_service.service;

import dev.akindeleadebayo.box_delivery_service.model.Box;
import dev.akindeleadebayo.box_delivery_service.model.BoxState;
import dev.akindeleadebayo.box_delivery_service.model.Item;
import dev.akindeleadebayo.box_delivery_service.exception.BoxNotFoundException;
import dev.akindeleadebayo.box_delivery_service.exception.WeightLimitExceededException;
import dev.akindeleadebayo.box_delivery_service.exception.InvalidBoxStateException;
import dev.akindeleadebayo.box_delivery_service.exception.ItemWeightCannotBeNull;
import dev.akindeleadebayo.box_delivery_service.exception.ItemsListCannotBeEmpty;
import dev.akindeleadebayo.box_delivery_service.exception.BatteryTooLowToLoadItems;
import dev.akindeleadebayo.box_delivery_service.repository.BoxRepository;
import dev.akindeleadebayo.box_delivery_service.repository.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BoxService {

    private final BoxRepository boxRepository;
    private final ItemRepository itemRepository;

    public BoxService(BoxRepository boxRepository, ItemRepository itemRepository) {
        this.boxRepository = boxRepository;
        this.itemRepository = itemRepository;
    }

    public Box createBox(Box box) {
        box.setState(BoxState.IDLE);
        return boxRepository.save(box);
    }

    @Transactional
    public void loadItems(String txRef, List<Item> items) {

        Box box = boxRepository.findByTxRef(txRef)
                .orElseThrow(() -> new BoxNotFoundException("Box not found: " + txRef));

        // 1. Validate incoming items
        if (items == null || items.isEmpty()) {
            throw new ItemsListCannotBeEmpty("Items list cannot be empty");
        }

        for (Item item : items) {
            if (item.getWeight() == null) {
                throw new ItemWeightCannotBeNull("Item weight cannot be null");
            }
        }

        // 2. Battery check
        if (box.getBatteryCapacity().compareTo(BigDecimal.valueOf(25)) < 0) {
            throw new BatteryTooLowToLoadItems("Battery too low to load items");
        }

        // 3. State check
        if (box.getState() != BoxState.IDLE && box.getState() != BoxState.LOADING) {
            throw new InvalidBoxStateException("Box is not available for loading");
        }

        // 4. Current weight (safe against nulls)
        BigDecimal currentWeight = box.getItems().stream()
                .map(item -> item.getWeight() != null ? item.getWeight() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 5. New items weight (safe)
        BigDecimal newItemsWeight = items.stream()
                .map(item -> item.getWeight() != null ? item.getWeight() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 6. Weight validation
        if (currentWeight.add(newItemsWeight).compareTo(box.getWeightLimit()) > 0) {
            throw new WeightLimitExceededException("Weight limit exceeded");
        }

        // 7. Add items to box
        for (Item item : items) {
            box.addItem(item);
        }

        // 8. Update state
        box.setState(BoxState.LOADING);

        // 9. Save (cascade handles items)
        boxRepository.save(box);
    }

    public List<Item> getItems(String txRef) {
        Box box = boxRepository.findByTxRef(txRef)
                .orElseThrow(() -> new BoxNotFoundException("Box not found: " + txRef));
        return itemRepository.findByBox(box);
    }

    public List<Box> getAvailableBoxes() {
        return boxRepository.findAll().stream()
                .filter(b -> b.getState() == BoxState.IDLE)
                .filter(b -> b.getBatteryCapacity().compareTo(BigDecimal.valueOf(25)) >= 0)
                .toList();
    }

    public BigDecimal getBatteryLevel(String txRef) {
        return boxRepository.findByTxRef(txRef)
                .orElseThrow(() -> new BoxNotFoundException("Box not found: " + txRef))
                .getBatteryCapacity();
    }

    public Box updateState(String txRef, BoxState newState) {

        Box box = boxRepository.findByTxRef(txRef)
                .orElseThrow(() -> new BoxNotFoundException("Box not found: " + txRef));

        box.setState(newState);

        return boxRepository.save(box);
    }
}