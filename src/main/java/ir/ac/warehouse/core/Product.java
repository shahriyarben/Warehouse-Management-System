package main.java.ir.ac.warehouse.core;
import main.java.ir.ac.warehouse.core.Category;
// ── MISSING ──────────────────────────────────────────────
// TODO: this class does not exist yet.
// TODO: fields: code (String, unique, entered by user), name, description, category (Category).
// TODO: equals/hashCode based on code.
// ───────────────────────────────────────────────────────────────────────

import java.util.Objects;

public class Product {

    private String code;
    private String name;
    private String description;
    private Category category;

    public Product(String code, String name, String description, Category category){
        this.code = code; this.name = name;
        this.description = description; this.category = category;
    }
    public String getCode(){ return this.code; }
    public String getName(){ return this.name; }
    public String getDescription(){ return this.description; }
    public Category getCategory(){ return this.category; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Product))
            return false;

        Product other = (Product) obj;

        return Objects.equals(code, other.code);
    }
    @Override
    public int hashCode(){
        return Objects.hash(code);
    }


}
