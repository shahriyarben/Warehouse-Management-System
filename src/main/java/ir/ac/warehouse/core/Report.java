package main.java.ir.ac.warehouse.core;

import java.time.LocalDate;

public class Report {
    public static void printInitialData(Catalog catalog,
                                        WarehouseManager warehouse1,
                                        WarehouseManager warehouse2) {

        System.out.println("\nWAREHOUSES");

        System.out.println("--------------------------------");
        System.out.println("Warehouse ID : " + warehouse1.getWarehouseId());
        System.out.println("Name         : " + warehouse1.getWarehouseName());
        System.out.println("Address      : " + warehouse1.getWarehouseAddress());
        System.out.println("Capacity     : " + warehouse1.getWarehouseCapacity());

        System.out.println("--------------------------------");
        System.out.println("Warehouse ID : " + warehouse2.getWarehouseId());
        System.out.println("Name         : " + warehouse2.getWarehouseName());
        System.out.println("Address      : " + warehouse2.getWarehouseAddress());
        System.out.println("Capacity     : " + warehouse2.getWarehouseCapacity());

        System.out.println("\nCATEGORIES");

        for (Category category : catalog.getAllCategories()) {
            System.out.println(category.getCode() + " - " + category.getName());
        }

        System.out.println("\nPRODUCTS");

        for (Product product : catalog.getAllProducts()) {

            System.out.println("--------------------------------");
            System.out.println("Code      : " + product.getCode());
            System.out.println("Name      : " + product.getName());
            System.out.println("Category  : " + product.getCategory().getName());
        }

        System.out.println("\n✓ Task 1 completed successfully.");
    }
    public static void printInventoryReport(Catalog catalog,
                                            WarehouseManager warehouse) {

        System.out.println("\n========================================");
        System.out.println("INVENTORY REPORT");
        System.out.println("========================================");

        for (Product product : catalog.getAllProducts()) {

            String code = product.getCode();

            int realStock = warehouse.calculateCurrentStock(code);
            int incoming = warehouse.calculatePendingIn(code);
            int reserved = warehouse.calculatePendingOut(code);
            int available = realStock - reserved;

            System.out.println("----------------------------------------");
            System.out.println("Product   : " + product.getName());
            System.out.println("Code      : " + code);
            System.out.println("Real      : " + realStock);
            System.out.println("Incoming  : " + incoming);
            System.out.println("Reserved  : " + reserved);
            System.out.println("Available : " + available);
        }
    }

    public static void printPurchaseIssued(WarehouseManager warehouse,
                                           Permit purchase,
                                           Product product) {



        System.out.println("Permit Created Successfully");

        System.out.println("Status          : " + purchase.getStatus());

        System.out.println("Incoming Stock  : "
                + warehouse.calculatePendingIn(product.getCode()));

        System.out.println("Real Stock      : "
                + warehouse.calculateCurrentStock(product.getCode()));
    }
    public static void printPurchaseDone(WarehouseManager warehouse,
                                         Permit purchase,
                                         Product product) {

        System.out.println("Permit Completed.");

        System.out.println("Status          : " + purchase.getStatus());

        System.out.println("Incoming Stock  : "
                + warehouse.calculatePendingIn(product.getCode()));

        System.out.println("Real Stock      : "
                + warehouse.calculateCurrentStock(product.getCode()));
    }
    public static void printSaleIssued(WarehouseManager warehouse,
                                       Permit sale,
                                       Product product) {

        System.out.println("Sale Permit Created.");

        System.out.println("Status          : " + sale.getStatus());

        System.out.println("Reserved Stock  : "
                + warehouse.calculatePendingOut(product.getCode()));

        System.out.println("Real Stock      : "
                + warehouse.calculateCurrentStock(product.getCode()));
    }

    public static void printPermitReport(WarehouseManager warehouse) {

        System.out.println("\n========================================");
        System.out.println("PERMIT REPORT");
        System.out.println("========================================");

        for (Permit permit : warehouse.getAllPermits()) {

            System.out.println("----------------------------------------");
            System.out.println("ID       : " + permit.getId());
            System.out.println("Type     : " + permit.getType());
            System.out.println("Product  : " + permit.getProduct().getName());
            System.out.println("Quantity : " + permit.getQuantity());
            System.out.println("Status   : " + permit.getStatus());
            System.out.println("Date     : " + permit.getDate());
        }
    }
    public static void printSaleDone(WarehouseManager warehouse,
                                     AccountingManager accounting,
                                     Permit sale,
                                     Product product) {

        System.out.println("Sale Completed.");

        System.out.println("Status          : " + sale.getStatus());

        System.out.println("Reserved Stock  : "
                + warehouse.calculatePendingOut(product.getCode()));

        System.out.println("Real Stock      : "
                + warehouse.calculateCurrentStock(product.getCode()));

        System.out.println("Current Balance : "
                + accounting.getBalance());
    }
    public static void printAccountingReport(AccountingManager accounting) {

        System.out.println("\n========================================");
        System.out.println("ACCOUNTING REPORT");
        System.out.println("========================================");

        System.out.println("Current Balance : "
                + accounting.getBalance());
    }
}
