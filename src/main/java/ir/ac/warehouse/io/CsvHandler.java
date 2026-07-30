package main.java.ir.ac.warehouse.io;

import main.java.ir.ac.warehouse.core.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CsvHandler {

    private static final String SEP = ",";

    private static String esc(String v) {
        if (v == null) return "";
        return v.replace("\\", "\\\\").replace(",", "\\c").replace("\n", "\\n");
    }

    private static String unesc(String v) {
        if (v == null) return "";
        return v.replace("\\n", "\n").replace("\\c", ",").replace("\\\\", "\\");
    }

    // ---------------- Categories ----------------
    public void saveCategories(Catalog catalog, String path) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(Path.of(path))) {
            for (Category c : catalog.getAllCategories()) {
                String parent = (c.getParent() == null) ? "" : c.getParent().getCode();
                w.write(esc(c.getCode()) + SEP + esc(c.getName()) + SEP + esc(parent));
                w.newLine();
            }
        }
    }

    public void loadCategories(Catalog catalog, String path) throws IOException {
        File f = new File(path);
        if (!f.exists()) return;
        try (BufferedReader r = Files.newBufferedReader(Path.of(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(SEP, -1);
                String code = unesc(parts[0]);
                String name = unesc(parts[1]);
                String parent = unesc(parts[2]);
                catalog.addCategory(code, name, parent.isBlank() ? null : parent);
            }
        }
    }

    // ---------------- Products ----------------
    public void saveProducts(Catalog catalog, String path) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(Path.of(path))) {
            for (Product p : catalog.getAllProducts()) {
                // ADDED: esc(p.getDescription())
                w.write(esc(p.getCode()) + SEP + esc(p.getName())
                        + SEP + esc(p.getDescription())
                        + SEP + esc(p.getCategory().getCode()));
                w.newLine();
            }
        }
    }

    public void loadProducts(Catalog catalog, String path) throws IOException {
        File f = new File(path);
        if (!f.exists()) return;
        try (BufferedReader r = Files.newBufferedReader(Path.of(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(SEP, -1);

                String code = unesc(parts[0]);
                String name = unesc(parts[1]);
                String desc = parts.length > 3 ? unesc(parts[2]) : "";
                String catCode = parts.length > 3 ? unesc(parts[3]) : unesc(parts[2]);

                catalog.addProduct(code, name, desc, catCode);
            }
        }
    }

    // ---------------- Permits ----------------
    public void savePermits(WarehouseManager manager, String path) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(Path.of(path))) {
            for (Permit p : manager.getAllPermits()) {
                w.write(String.join(SEP,
                        esc(p.getId()),
                        esc(p.getTitle()),
                        esc(p.getDescription()),
                        p.getDate().toString(),
                        p.getType().name(),
                        esc(p.getProduct().getCode()),
                        String.valueOf(p.getQuantity()),
                        p.getStatus().name()));
                w.newLine();
            }
        }
    }

    public List<Permit> loadPermits(Catalog catalog, String path) throws IOException {
        List<Permit> result = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) return result;
        try (BufferedReader r = Files.newBufferedReader(Path.of(path))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = line.split(SEP, -1);
                String id = unesc(parts[0]);
                String title = unesc(parts[1]);
                String desc = unesc(parts[2]);
                LocalDate date = LocalDate.parse(parts[3]);
                PermitType type = PermitType.valueOf(parts[4]);
                Product product = catalog.getProduct(unesc(parts[5]));
                int qty = Integer.parseInt(parts[6]);
                PermitStatus status = PermitStatus.valueOf(parts[7]);
                result.add(new Permit(id, title, desc, date, type, product, qty, status));
            }
        }
        return result;
    }
}
