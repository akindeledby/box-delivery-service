package dev.akindeleadebayo.box_delivery_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Box {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20, unique = true, nullable = false)
    @Size(max = 20, message = "txRef must not exceed 20 characters")
    @NotBlank(message = "txRef is required")
    private String txRef;

    @Column(nullable = false)
    @DecimalMax(value = "500.0", message = "Weight limit cannot exceed 500 grams")
    @DecimalMin(value = "0.0", inclusive = false, message = "Weight limit must be greater than 0")
    private BigDecimal weightLimit;

    @Column(nullable = false)
    @DecimalMin(value = "0.0", message = "Battery cannot be less than 0")
    @DecimalMax(value = "100.0", message = "Battery cannot exceed 100 percent")
    private BigDecimal batteryCapacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BoxState state;

    @OneToMany(mappedBy = "box", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items = new ArrayList<>();

    public Box() {
    }

    public Box(String txRef, BigDecimal weightLimit, BigDecimal batteryCapacity, BoxState state) {
        this.txRef = txRef;
        this.weightLimit = weightLimit;
        this.batteryCapacity = batteryCapacity;
        this.state = state;
    }

    public void addItem(Item item) {
        items.add(item);
        item.setBox(this);
    }

    public void removeItem(Item item) {
        items.remove(item);
        item.setBox(null);
    }
}