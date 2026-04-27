package dev.akindeleadebayo.box_delivery_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    @Pattern(
            regexp = "^[A-Za-z0-9_-]+$",
            message = "Name can only contain letters, numbers, hyphen and underscore"
    )
    private String name;

    @Column(nullable = false)
    @Positive(message = "Weight must be greater than 0")
    private BigDecimal weight;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Code is required")
    @Pattern(
            regexp = "^[A-Z0-9_]+$",
            message = "Code can only contain uppercase letters, numbers and underscore"
    )
    private String code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "box_id")
    private Box box;

    public Item() {
    }

    public Item(String name, BigDecimal weight, String code) {
        this.name = name;
        this.weight = weight;
        this.code = code;
    }
}