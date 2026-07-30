package main.java.ir.ac.warehouse.core;

import java.time.LocalDate;

// ── MISSING ──────────────────────────────────────────
// TODO: field `private Product product;` does not exist.
//   A permit must reference a specific product, not just a quantity.
// TODO: constructor must accept `Product product` and set it.
// TODO: add getProduct()/setProduct().
// ───────────────────────────────────────────────────────────────────

public class Permit {
    private String id;
    private String title;
    private String description;
    private LocalDate date;
    private PermitType type;
    private int quantity;
    private PermitStatus status;
    private Product product;

    public Permit(String id, String title, String description, LocalDate date, PermitType type, Product product, int quantity, PermitStatus status) {
        this.id = id;
        setTitle(title);
        setDescription(description);
        setDate(date);
        setType(type);
        setProduct(product);
        setQuantity(quantity);
        setStatus(status);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public PermitType getType() { return type; }
    public void setType(PermitType type) { this.type = type; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) {this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        this.quantity = quantity;
    }

    public PermitStatus getStatus() { return status; }
    public void setStatus(PermitStatus status) { this.status = status; }
}
