package main.java.ir.ac.warehouse.core;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class WarehouseManager {
    private final String warehouseName;
    private final int capacity;
    private final List<Permit> permits;
    private final Set<Category> allowedCategories;
    private final String warehouseId;
    private final String warehouseAddress;

    // ── MISSING ──────────────────────────────────────────
    // TODO: field allowedCategories (List/Set<Category>) does not exist.
    //   Warehouse must only allow certain categories. Empty = no restriction.
    // ───────────────────────────────────────────────────────────────────

    public WarehouseManager(String warehouseId, String name, String address, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
        this.permits = new ArrayList<>();
        this.allowedCategories = new HashSet<>();
        this.warehouseId = warehouseId;
        this.warehouseAddress = address;
        this.warehouseName = name;

    }

    public String getWarehouseId() {return warehouseId;}
    public String getWarehouseName() {return warehouseName;}
    public String getWarehouseAddress() {return warehouseAddress;}
    public int getWarehouseCapacity() {return capacity;}

    public List<Permit> getAllPermits() {
        return new ArrayList<>(permits);
    }

    public void loadPermits(List<Permit> loadedPermits) {
        if (loadedPermits != null) {
            this.permits.addAll(loadedPermits);
        }
    }

    public void setAllowedCategories(List<Category> categories) {
        if (categories == null) {
            throw new IllegalArgumentException("Categories cannot be null.");
        }

        for (Category category : categories) {
            if (category == null) {
                throw new IllegalArgumentException("Category cannot be null.");
            }
        }

        allowedCategories.clear();
        allowedCategories.addAll(categories);
    }

    public List<Category> getAllowedCategories(){
        return List.copyOf(allowedCategories);
    }

    // ── MISSING ──────────────────────────────────────────
    // TODO: method isCategoryAllowed(Category category):
    //        - if allowedCategories is empty -> true.
    //        - else true if category is one of the allowed ones, or a descendant
    //          of one of them (using Category.isDescendantOf).
    // ───────────────────────────────────────────────────────────────────
    public boolean isCategoryAllowed(Category category) {
        if (allowedCategories.isEmpty()) {
            return true;
        }

        for (Category allowedCategory : allowedCategories) {
            if (category.equals(allowedCategory) ||
                    category.isDescendantOf(allowedCategory)) {
                return true;
            }
        }

        return false;
    }
    // ── MISSING ──────────────────────────────────────────
    // TODO: per-product versions of these methods do not exist:
    //        - calculateCurrentStock(String productCode) <- only DONE of that product.
    //        - calculatePendingIn(String productCode) / calculatePendingOut(String productCode).
    //        - calculateTotalStock()  <- total warehouse stock (DONE).
    //   The methods below are "aggregate" and do not separate by product.
    // ───────────────────────────────────────────────────────────────────

    public int calculateCurrentStock(String productCode) {
        int stock = 0;
        for(Permit p : permits) {
                if (p.getProduct().getCode().equals(productCode) && p.getType() == PermitType.IN && p.getStatus() == PermitStatus.DONE){
                    stock = stock + p.getQuantity();
                }
                else if(p.getProduct().getCode().equals(productCode) && p.getType() == PermitType.OUT && p.getStatus() == PermitStatus.DONE){
                    stock = stock - p.getQuantity();
                }

        }
        return stock;
    }

    public int calculatePendingIn(String productCode) {
        int pendingIn = 0;
        for (Permit p : permits) {
                if (p.getProduct().getCode().equals(productCode) && p.getType() == PermitType.IN && p.getStatus() == PermitStatus.ISSUED) {
                    pendingIn += p.getQuantity();
                }

        }
        return pendingIn;
    }

    public int calculatePendingOut(String productCode) {
        int pendingOut = 0;
        for (Permit p : permits) {
            if (p.getProduct().getCode().equals(productCode) && p.getType() == PermitType.OUT && p.getStatus() == PermitStatus.ISSUED) {
                pendingOut += p.getQuantity();
            }
        }
        return pendingOut;
    }

    public int calculateTotalStock() {
        int stock = 0;
        for (Permit p : permits){
            if (p.getType() == PermitType.IN && p.getStatus() == PermitStatus.DONE) {
                stock = stock + p.getQuantity();
            }
            else if (p.getType() == PermitType.OUT && p.getStatus() == PermitStatus.DONE) {
                stock = stock - p.getQuantity();
            }

        }
        return stock;
    }

    // ── MISSING ────────────────────────
    // TODO: signature must accept `Product product` (not just quantity).
    // TODO: for IN, first check isCategoryAllowed(product.getCategory()); reject if not allowed.
    // TODO: IN capacity check must use calculateTotalStock() + total pendingIn.
    // TODO: OUT check must be per-product:
    //        quantity <= currentStock(productCode) - pendingOut(productCode).
    // ───────────────────────────────────────────────────────────────────
    public Permit issuePermit(String id, String title, String description, java.time.LocalDate date, PermitType type, int quantity, Product product) {
        if (!isCategoryAllowed(product.getCategory())) {
            throw new IllegalArgumentException("Product category is not allowed.");
        }

        Permit newPermit = new Permit(id, title, description, date, type, product, quantity, PermitStatus.ISSUED);

        if (type == PermitType.IN) {
            int totalPendingIn = calculatePendingIn(product.getCode());
            if (calculateTotalStock() + totalPendingIn > capacity) {
                throw new IllegalStateException("Cannot issue IN permit: exceeds warehouse capacity.");
            }
        } else if (type == PermitType.OUT) {
            int currentStock = calculateCurrentStock(product.getCode());
            int pendingOut = calculatePendingOut(product.getCode());
            if (quantity > (currentStock - pendingOut)) {
                throw new IllegalStateException("Cannot issue OUT permit: insufficient available stock.");
            }
        }

        permits.add(newPermit);
        return newPermit;
    }

    // ── MISSING ─────────────────────
    // TODO: for IN, re-check total capacity and isCategoryAllowed.
    // TODO: for OUT, prevent negative stock for that specific product (per-product DONE stock).
    //   The current checks are "aggregate" and do not separate by product.
    // ───────────────────────────────────────────────────────────────────
    public void completePermit(String id) {
        for (Permit p : permits) {
            if (p.getId().equals(id)) {
                if (p.getStatus() == PermitStatus.DONE) {
                    throw new IllegalStateException("Permit is already done.");
                }

                if (p.getType() == PermitType.IN) {
                    int currentStock = calculateCurrentStock(p.getProduct().getCode());
                    if (currentStock + p.getQuantity() > capacity) {
                        throw new IllegalStateException("Completing this permit exceeds capacity.");
                    }
                } else if (p.getType() == PermitType.OUT) {
                    int currentStock = calculateCurrentStock(p.getProduct().getCode());
                    if (p.getQuantity() > currentStock) {
                        throw new IllegalStateException("Completing this permit results in negative stock.");
                    }
                }

                p.setStatus(PermitStatus.DONE);
                return;
            }
        }
        throw new IllegalArgumentException("Permit not found.");
    }

    public List<Permit> filterPermits(PermitType type, PermitStatus status) {
        return permits.stream()
                .filter(p -> (type == null || p.getType() == type))
                .filter(p -> (status == null || p.getStatus() == status))
                .collect(Collectors.toList());
    }
}
