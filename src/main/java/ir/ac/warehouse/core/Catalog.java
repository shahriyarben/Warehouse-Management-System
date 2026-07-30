package main.java.ir.ac.warehouse.core;
// ── MISSING ──────────────────────────────────────────────
// TODO: central registry to guarantee code uniqueness does not exist.
// TODO: hold categories and products in LinkedHashMap<String, Category> and LinkedHashMap<String, Product>.
// TODO: addCategory(...)  -> reject duplicate code, resolve parentCode from existing categories.
// TODO: addProduct(...)  -> reject duplicate code, resolve categoryCode from existing categories.
// TODO: getCategory, getProduct, hasProduct, getAllCategories, getAllProducts.
// ───────────────────────────────────────────────────────────────────────

import java.util.ArrayList;
import java.util.LinkedHashMap;
public class Catalog {
    private final LinkedHashMap<String, Category> categories = new LinkedHashMap<>();
    private final LinkedHashMap<String, Product> products = new LinkedHashMap<>();

    public void addCategory(String code, String name , String parentCode){
        if (categories.containsKey(code)){
            throw new IllegalArgumentException("Duplicate Category Code ");
        }
        Category parent;
        if (parentCode == null){ parent = null; }
        else {
            parent = categories.get(parentCode);
            if (parent == null){
                throw new IllegalArgumentException("Parent Category doesn't exist");
            }
        }

        Category category = new Category(code, name, parent);
        categories.put(code, category);

    }

    public void addProduct(String code, String name, String description, String categoryCode) {

        if (products.containsKey(code)) {
            throw new IllegalArgumentException("Duplicate product code");
        }

        Category category = categories.get(categoryCode);

        if (category == null) {
            throw new IllegalArgumentException("Category does not exist");
        }

        Product product = new Product(code, name, description, category);

        products.put(code, product);
    }

    public Category getCategory(String code){
        return categories.get(code);
    }

    public Product getProduct(String code){
        return products.get(code);
    }

    public boolean hasProduct(String code){
        return products.containsKey(code);
    }

    public ArrayList<Category> getAllCategories(){
        return new ArrayList<Category>(categories.values());
    }

    public ArrayList<Product> getAllProducts(){
        return new ArrayList<Product>(products.values());
    }

}
