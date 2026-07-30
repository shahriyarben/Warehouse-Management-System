package main.java.ir.ac.warehouse.core;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class MultiWarehouseManager {
    private final LinkedHashMap<String , WarehouseManager> warehouses = new LinkedHashMap<>();

    public WarehouseManager getWarehouse(String id) {return warehouses.get(id);}
    public List<WarehouseManager> getAllWarehouses() {return new ArrayList<>(warehouses.values());}
    public void removeWarehouse(String id) {warehouses.remove(id);}

    public void addWarehouse(String warehouseId,String warehouseName, String warehouseAddress, int capacity) {
        if(warehouses.containsKey(warehouseId)) {throw new IllegalArgumentException("Duplicate warehouse id");}
        WarehouseManager warehouse = new WarehouseManager(warehouseId, warehouseName, warehouseAddress, capacity);
        warehouses.put(warehouseId, warehouse);
    }
    public void transferStock(String sourceId, String destId, String title, String description , int quantity, Product product) {

        if (!warehouses.containsKey(sourceId)) {
            throw new IllegalArgumentException("The sourceID does not exist");
        }
        if (!warehouses.containsKey(destId)) {
            throw new IllegalArgumentException("The destID does not exist");
        }
        if (sourceId.equals(destId)){
            throw new IllegalArgumentException("The IDs cannot be the same");
        }

        WarehouseManager srcWarehouse = warehouses.get(sourceId);
        WarehouseManager destWarehouse = warehouses.get(destId);

// Remember this method is not atomic so if one Permits fails the other one still exist!

        srcWarehouse.issuePermit("Giving Per", title , description, LocalDate.now(), PermitType.OUT, quantity, product);
        destWarehouse.issuePermit("Receiving Per", title , description, LocalDate.now(), PermitType.IN, quantity, product);

    }
    public int getStock(String warehouseId) {
        if (!warehouses.containsKey(warehouseId)){
            throw new IllegalArgumentException("The warehouseID does not exist");
        }
        return warehouses.get(warehouseId).calculateTotalStock();
    }
    public int getTotalSystemStock() {
        int stocks = 0;
        for (WarehouseManager warehouse : warehouses.values()){
            stocks += warehouse.calculateTotalStock();        }
        return stocks;
    }
}
