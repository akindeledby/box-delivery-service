package dev.akindeleadebayo.box_delivery_service.controller;

import dev.akindeleadebayo.box_delivery_service.model.Box;
import dev.akindeleadebayo.box_delivery_service.model.Item;
import dev.akindeleadebayo.box_delivery_service.model.BoxState;
import dev.akindeleadebayo.box_delivery_service.service.BoxService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BoxController {

    private final BoxService boxService;

    public BoxController(BoxService boxService) {
        this.boxService = boxService;
    }

    @PostMapping("/boxes")
    public ResponseEntity<Box> createBox(@Valid @RequestBody Box box) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(boxService.createBox(box));
    }

    @PostMapping("/boxes/{txRef}/load")
    public ResponseEntity<String> loadItems(
            @PathVariable String txRef,
            @Valid @RequestBody List<Item> items) {

        boxService.loadItems(txRef, items);
        return ResponseEntity.ok("Items loaded successfully");
    }

    @GetMapping("/boxes/{txRef}/items")
    public ResponseEntity<List<Item>> getItems(@PathVariable String txRef) {
        return ResponseEntity.ok(boxService.getItems(txRef));
    }

    @GetMapping("/boxes/available")
    public ResponseEntity<List<Box>> getAvailableBoxes() {
        return ResponseEntity.ok(boxService.getAvailableBoxes());
    }

    @GetMapping("/boxes/{txRef}/battery")
    public ResponseEntity<BigDecimal> getBattery(@PathVariable String txRef) {
        return ResponseEntity.ok(boxService.getBatteryLevel(txRef));
    }

    @PatchMapping("/boxes/{txRef}/state")
    public ResponseEntity<Box> updateState(
            @PathVariable String txRef,
            @RequestParam BoxState state) {

        return ResponseEntity.ok(boxService.updateState(txRef, state));
    }
}