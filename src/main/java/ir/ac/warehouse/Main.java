package main.java.ir.ac.warehouse;
import main.java.ir.ac.warehouse.core.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        // Categories
        catalog.addCategory("ELEC", "Electronics", null);
        catalog.addCategory("PHONE", "Phones", "ELEC");
        catalog.addCategory("FOOD", "Food", null);

        // Products
        catalog.addProduct("SKU-1", "iPhone 15", "Apple Smartphone", "PHONE");
        catalog.addProduct("SKU-2", "Dell XPS", "Laptop", "ELEC");
        catalog.addProduct("SKU-3", "Apple", "Fresh Red Apple", "FOOD");

        // Warehouses
        WarehouseManager warehouse1 =
                new WarehouseManager("WH1", "Main Warehouse", "Isfahan", 100);

        WarehouseManager warehouse2 =
                new WarehouseManager("WH2", "Food Warehouse", "Tehran", 50);

        warehouse1.setAllowedCategories(
                java.util.List.of(catalog.getCategory("ELEC"))
        );

        warehouse2.setAllowedCategories(
                java.util.List.of(catalog.getCategory("FOOD"))
        );

        AccountingManager accounting = new AccountingManager(50000);

        // ---------- TASK 1 ----------
        task1(catalog, warehouse1, warehouse2);

        Product phone = catalog.getProduct("SKU-1");

        // ---------- TASK 2 ----------
        Permit purchase = task2(catalog, warehouse1, accounting);

        // ---------- TASK 3 ----------
        task3(warehouse1, purchase, phone);

        // ---------- TASK 4 ----------
        Permit sale = task4(warehouse1, phone);

        // ---------- TASK 5 ----------
        task5(warehouse1, accounting, sale, phone);

        // ---------- TASK 6 ----------
        task6(catalog, warehouse1, accounting, purchase);

        // ---------- TASK 7 ----------
        task7(catalog, warehouse1, accounting);
    }
    private static void task1(Catalog catalog,
                              WarehouseManager warehouse1,
                              WarehouseManager warehouse2) {
        System.out.println("\n========================================");
        System.out.println("TASK 1 - INITIAL DATA");
        System.out.println("========================================");

        Report.printInitialData(
                catalog,
                warehouse1,
                warehouse2
        );

    }
    private static Permit task2(Catalog catalog,
                                WarehouseManager warehouse,
                                AccountingManager accounting) {
        System.out.println("\n========================================");
        System.out.println("TASK 2 - PURCHASE (ISSUED)");
        System.out.println("========================================");

        Product phone = catalog.getProduct("SKU-1");

        int quantity = 10;
        double unitPrice = 1000;

        accounting.processPurchase(quantity * unitPrice);

        Permit purchase = warehouse.issuePermit(
                "PER-001",
                "Purchase Phones",
                "Buying 10 phones",
                LocalDate.now(),
                PermitType.IN,
                quantity,
                phone
        );

        Report.printPurchaseIssued(
                warehouse,
                purchase,
                phone
        );

        return purchase;
    }
    private static void task3(WarehouseManager warehouse,
                              Permit purchase,
                              Product product) {
        System.out.println("\n========================================");
        System.out.println("TASK 3 - PURCHASE (DONE)");
        System.out.println("========================================");

        warehouse.completePermit(purchase.getId());

        Report.printPurchaseDone(
                warehouse,
                purchase,
                product
        );
    }
    private static Permit task4(WarehouseManager warehouse,
                                Product product) {
        System.out.println("\n========================================");
        System.out.println("TASK 4 - SALE (ISSUED)");
        System.out.println("========================================");

        Permit sale = warehouse.issuePermit(
                "PER-002",
                "Sell Phones",
                "Selling 4 phones",
                LocalDate.now(),
                PermitType.OUT,
                4,
                product
        );

        Report.printSaleIssued(
                warehouse,
                sale,
                product
        );

        return sale;
    }
    private static void task5(WarehouseManager warehouse,
                              AccountingManager accounting,
                              Permit sale,
                              Product product) {
        System.out.println("\n========================================");
        System.out.println("TASK 5 - SALE (DONE)");
        System.out.println("========================================");

        int quantity = 4;
        double unitPrice = 4000;

        double totalPrice = quantity * unitPrice;

        accounting.processSale(totalPrice);

        warehouse.completePermit(sale.getId());

        Report.printSaleDone(
                warehouse,
                accounting,
                sale,
                product
        );
    }
    private static void task6(Catalog catalog,
                              WarehouseManager warehouse,
                              AccountingManager accounting,
                              Permit purchase) {

        System.out.println("\n========================================");
        System.out.println("TASK 6 - VALIDATION");
        System.out.println("========================================");

        Product phone = catalog.getProduct("SKU-1");
        Product apple = catalog.getProduct("SKU-3");

        // ------------------------------
        System.out.println("\n1. Negative Quantity");

        try {
            warehouse.issuePermit(
                    "ERR-1",
                    "Negative Quantity",
                    "",
                    LocalDate.now(),
                    PermitType.IN,
                    -5,
                    phone
            );
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        // ------------------------------
        System.out.println("\n2. Capacity Exceeded");

        try {
            warehouse.issuePermit(
                    "ERR-2",
                    "Too Many Phones",
                    "",
                    LocalDate.now(),
                    PermitType.IN,
                    500,
                    phone
            );
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        // ------------------------------
        System.out.println("\n3. Insufficient Stock");

        try {
            warehouse.issuePermit(
                    "ERR-3",
                    "Sell Too Much",
                    "",
                    LocalDate.now(),
                    PermitType.OUT,
                    500,
                    phone
            );
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        // ------------------------------
        System.out.println("\n4. Category Not Allowed");

        try {
            warehouse.issuePermit(
                    "ERR-4",
                    "Food In Electronics Warehouse",
                    "",
                    LocalDate.now(),
                    PermitType.IN,
                    5,
                    apple
            );
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        // ------------------------------
        System.out.println("\n5. Insufficient Cash");

        try {
            accounting.processPurchase(9999999);
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        // ------------------------------
        System.out.println("\n6. Completing DONE Permit Again");

        try {
            warehouse.completePermit(purchase.getId());
        } catch (Exception e) {
            System.out.println("SUCCESS -> " + e.getMessage());
        }

        System.out.println("\nValidation completed successfully.");
    }
    private static void task7(Catalog catalog,
                              WarehouseManager warehouse,
                              AccountingManager accounting) {

        System.out.println("\n========================================");
        System.out.println("TASK 7 - REPORTS");
        System.out.println("========================================");

        Report.printInventoryReport(catalog, warehouse);

        Report.printPermitReport(warehouse);

        Report.printAccountingReport(accounting);
    }
}
