package main.java.ir.ac.warehouse.core;

// ── MISSING ──────────────────────────────────────────────
// TODO: this class does not exist yet.
// TODO: fields: code (String), name (String), parent (Category, may be null).
// TODO: method isDescendantOf(Category other):
//        true if this category is other itself, or other is in its parent chain.
// TODO: equals/hashCode based on code.
// ───────────────────────────────────────────────────────────────────────

import java.util.Objects;

public class Category {

    private String code;
    private String name;
    private Category parent;

    public Category(String code, String name, Category parent) {
        this.code = code;
        this.name = name;
        this.parent = parent;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Category getParent() {
        return parent;
    }

    public boolean isDescendantOf(Category other) {
        Category current = this;

        while (current != null) {
            if (current.equals(other)) {
                return true;
            }
            current = current.parent;
        }

        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Category))
            return false;

        Category other = (Category) obj;

        return Objects.equals(code, other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}