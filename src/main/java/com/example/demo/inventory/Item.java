package com.example.demo.inventory;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "items")
public class Item {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "SKU is required")
	@Size(max = 64, message = "SKU must be at most 64 characters")
	@Column(name = "sku", nullable = false, unique = true, length = 64)
	private String sku;

	@NotBlank(message = "Name is required")
	@Size(max = 200, message = "Name must be at most 200 characters")
	@Column(name = "name", nullable = false, length = 200)
	private String name;

	@Size(max = 2000, message = "Description must be at most 2000 characters")
	@Column(name = "description", length = 2000)
	private String description;

	@PositiveOrZero(message = "Quantity must be 0 or more")
	@Column(name = "quantity", nullable = false)
	private int quantity = 0;

	@PositiveOrZero(message = "Unit price must be 0 or more")
	@JdbcTypeCode(SqlTypes.DECIMAL)
	@Column(name = "unit_price", precision = 12, scale = 2)
	private BigDecimal unitPrice;

	@Size(max = 120, message = "Location must be at most 120 characters")
	@Column(name = "location", length = 120)
	private String location;
}

