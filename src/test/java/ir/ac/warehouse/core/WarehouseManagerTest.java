//package test.java.ir.ac.warehouse.core;
//
//import main.java.ir.ac.warehouse.core.Permit;
//import main.java.ir.ac.warehouse.core.PermitStatus;
//import main.java.ir.ac.warehouse.core.PermitType;
//import main.java.ir.ac.warehouse.core.WarehouseManager;
//import org.junit.jupiter.api.Test;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class WarehouseManagerTest {
////*****************CONSTRUCTOR'S TESTS********************//
//    @Test
//        void constructor_shouldThrowException_whenCapacityIsZero(){
//            assertThrows(IllegalArgumentException.class,
//                    () -> new WarehouseManager(0)
//            );
//        }
//
//    @Test
//        void constructor_shouldThrowException_whenCapacityIsNegative(){
//            assertThrows(IllegalArgumentException.class,
//                    () -> new WarehouseManager(-10)
//            );
//    }
//
//    @Test
//        void constructor_shouldCreateWarehouse_whenCapacityIsPositive(){
//        WarehouseManager warehouse = new WarehouseManager(10);
//        assertNotNull(warehouse);
//    }
////***************CALCULATECURRENTSTOCK'S TESTS**************//
//private Permit createPermit(
//        String id,
//        PermitType type,
//        int quantity,
//        PermitStatus status) {
//
//    return new Permit(
//            id,
//            "Title",
//            "Description",
//            LocalDate.of(2026, 1, 1),
//            type,
//            quantity,
//            status
//    );
//}
//    @Test
//        void calculateCurrentStock_shouldReturnZero_whenNoPermitsExist(){
//        WarehouseManager warehouse = new WarehouseManager(10);
//        assertEquals(0,warehouse.calculateCurrentStock());
//    }
//    @Test
//        void calculateCurrentStock_shouldReturnStock_whenOneDoneInPermitExists(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permit =  createPermit("100110",PermitType.IN,50,PermitStatus.DONE);
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit);
//        warehouse.loadPermits(permits);
//        assertEquals(50,warehouse.calculateCurrentStock());
//    }
//
//    @Test
//        void calculateCurrentStock_shouldReturnNetStock_whenDoneInAndDoneOutPermitsExist(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permit1 = createPermit("100111",PermitType.IN,80,PermitStatus.DONE);
//        Permit permit2 = createPermit("100112",PermitType.OUT, 45,PermitStatus.DONE );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(35,warehouse.calculateCurrentStock());
//    }
//    @Test
//        void calculateCurrentStock_shouldIgnoreIssued_whenDoneInAndIssuedOutPermitsExist(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permit1 = createPermit("100111",PermitType.IN,80,PermitStatus.DONE);
//        Permit permit2 = createPermit("100112",PermitType.OUT, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(80,warehouse.calculateCurrentStock());
//    }
////****************CALCULATEPENDINGIN'S TESTS***************//
//    @Test
//    void calculatePendingIn_shouldReturnZero_whenNoPermitsExist(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        assertEquals(0,warehouse.calculatePendingIn());
//    }
//    @Test
//    void calculatePendingIn_shouldReturnQuantity_whenOneIssuedInPermitExists(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permit1 = createPermit("100111",PermitType.IN,80,PermitStatus.ISSUED);
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        warehouse.loadPermits(permits);
//        assertEquals(80,warehouse.calculatePendingIn());
//    }
//    @Test
//    void calculatePendingIn_shouldIgnoreDoneInPermits(){
//        WarehouseManager warehouse = new WarehouseManager(150);
//        Permit permit1 = createPermit("100111",PermitType.IN,80,PermitStatus.DONE);
//        Permit permit2 = createPermit("100112",PermitType.IN, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(45,warehouse.calculatePendingIn());
//    }
//    @Test
//    void calculatePendingIn_shouldIgnoreOutPermits(){
//        WarehouseManager warehouse = new WarehouseManager(150);
//        Permit permit1 = createPermit("100111",PermitType.OUT,80,PermitStatus.DONE);
//        Permit permit2 = createPermit("100112",PermitType.OUT, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(0,warehouse.calculatePendingIn());
//    }
//    @Test
//    void calculatePendingIn_shouldReturnSumOfIssuedInPermits(){
//        WarehouseManager warehouse = new WarehouseManager(150);
//        Permit permit1 = createPermit("100111",PermitType.IN,80,PermitStatus.ISSUED);
//        Permit permit2 = createPermit("100112",PermitType.IN, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(125,warehouse.calculatePendingIn());
//    }
////*************CALCULATEPENDINGOUT'S TESTS*****************//
//    @Test
//    void calculatePendingOut_shouldReturnZero_whenNoPermitsExist(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        assertEquals(0,warehouse.calculatePendingOut());
//    }
//    @Test
//    void calculatePendingOut_shouldReturnQuantity_whenOneIssuedInPermitExists(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permit1 = createPermit("100111",PermitType.OUT,80,PermitStatus.ISSUED);
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        warehouse.loadPermits(permits);
//        assertEquals(80,warehouse.calculatePendingOut());
//    }
//    @Test
//    void calculatePendingOut_shouldIgnoreDoneOutPermits(){
//        WarehouseManager warehouse = new WarehouseManager(155);
//        Permit permit1 = createPermit("100111",PermitType.OUT,90,PermitStatus.DONE);
//        Permit permit2 = createPermit("100112",PermitType.OUT, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(45,warehouse.calculatePendingOut());
//    }
//    @Test
//    void calculatePendingOut_shouldIgnoreInPermits(){
//        WarehouseManager warehouse = new WarehouseManager(155);
//        Permit permit1 = createPermit("100111",PermitType.OUT,90,PermitStatus.ISSUED);
//        Permit permit2 = createPermit("100112",PermitType.IN, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(90, warehouse.calculatePendingOut());
//    }
//    @Test
//    void calculatePendingOut_shouldReturnSumOfIssuedOutPermits(){
//        WarehouseManager warehouse = new WarehouseManager(155);
//        Permit permit1 = createPermit("100111",PermitType.OUT,90,PermitStatus.ISSUED);
//        Permit permit2 = createPermit("100112",PermitType.OUT, 45,PermitStatus.ISSUED );
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permit1);
//        permits.add(permit2);
//        warehouse.loadPermits(permits);
//        assertEquals(135, warehouse.calculatePendingOut());
//    }
//
////    #COMMIT POINT#   //
////*************ISSUEPERMIT'S TESTS************//
//    @Test
//    void shouldIssueInPermitSuccessfully(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        assertTrue(warehouse.getAllPermits().isEmpty());
//
//        warehouse.issuePermit(
//                "P001",
//                "Purchase",
//                "New products",
//                LocalDate.now(),
//                PermitType.IN,
//                10
//        );
//
//        assertEquals(1, warehouse.getAllPermits().size());
//
//        Permit permit = warehouse.getAllPermits().get(0);
//
//        assertEquals("P001", permit.getId());
//        assertEquals("Purchase", permit.getTitle());
//        assertEquals("New products", permit.getDescription());
//        assertEquals(LocalDate.now(), permit.getDate());
//        assertEquals(PermitType.IN, permit.getType());
//        assertEquals(10, permit.getQuantity());
//        assertEquals(PermitStatus.ISSUED, permit.getStatus());
//    }
//    @Test
//    void shouldThrowExceptionWhenIdIsNull(){
//    WarehouseManager warehouse = new WarehouseManager(100);
//
//    assertThrows(IllegalArgumentException.class, () ->
//            warehouse.issuePermit(
//                    null,
//                    "Purchase",
//                    "New products",
//                    LocalDate.now(),
//                    PermitType.IN,
//                    10
//            )
//    );
//
//    assertTrue(warehouse.getAllPermits().isEmpty());
//    }
//    @Test
//    void shouldThrowExceptionWhenTitleIsNull(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//
//        assertThrows(IllegalArgumentException.class, () ->
//                warehouse.issuePermit(
//                        "1002",
//                        null,
//                        "New products",
//                        LocalDate.now(),
//                        PermitType.IN,
//                        10
//                )
//        );
//
//        assertTrue(warehouse.getAllPermits().isEmpty());
//
//    }
//    @Test
//    void shouldThrowExceptionWhenDescriptionIsNull(){
//            WarehouseManager warehouse = new WarehouseManager(100);
//
//            assertThrows(IllegalArgumentException.class, () ->
//                    warehouse.issuePermit(
//                            "1002",
//                            "Purchase",
//                            null,
//                            LocalDate.now(),
//                            PermitType.IN,
//                            10
//                    )
//            );
//
//            assertTrue(warehouse.getAllPermits().isEmpty());
//    }
//    @Test
//    void shouldThrowExceptionWhenDateIsNull(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//
//        assertThrows(IllegalArgumentException.class, () ->
//                warehouse.issuePermit(
//                        "1002",
//                        "Purchase",
//                        "Product",
//                        null,
//                        PermitType.IN,
//                        10
//                )
//        );
//
//        assertTrue(warehouse.getAllPermits().isEmpty());
//    }
//    @Test
//    void shouldThrowExceptionWhenTypeIsNull(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//
//        assertThrows(IllegalArgumentException.class, () ->
//                warehouse.issuePermit(
//                        "1002",
//                        "Purchase",
//                        "Product",
//                        LocalDate.now(),
//                        null,
//                        10
//                )
//        );
//
//        assertTrue(warehouse.getAllPermits().isEmpty());
//    }
//    @Test
//    void shouldThrowExceptionWhenQuantityIsNotPositive(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//
//        assertThrows(IllegalArgumentException.class, () ->
//                warehouse.issuePermit(
//                        "1002",
//                        "Purchase",
//                        "Product",
//                        LocalDate.now(),
//                        PermitType.IN,
//                        0
//
//                )
//        );
//        assertThrows(IllegalArgumentException.class, () ->
//                warehouse.issuePermit(
//                        "1002",
//                        "Purchase",
//                        "Product",
//                        LocalDate.now(),
//                        PermitType.IN,
//                        -13
//
//                )
//        );
//
//        assertTrue(warehouse.getAllPermits().isEmpty());
//
//    }
//    @Test
//    void shouldThrowExceptionWhenIssuingInPermitExceedsWarehouseCapacity(){
//        WarehouseManager warehouse = new WarehouseManager(100);
//        Permit permitIssued = createPermit("100200", PermitType.IN, 50, PermitStatus.ISSUED);
//        Permit permitDone = createPermit("100201", PermitType.IN, 40, PermitStatus.DONE);
//        List<Permit> permits = new ArrayList<>();
//        permits.add(permitIssued);
//        permits.add(permitDone);
//        warehouse.loadPermits(permits);
//
//        int initialStock = warehouse.getAllPermits().size();
//
//        assertThrows(IllegalStateException.class,() ->
//                warehouse.issuePermit( "1002",
//                        "Purchase",
//                        "Product",
//                        LocalDate.now(),
//                        PermitType.IN,
//                        85
//                )
//        );
//
//        assertEquals(initialStock, warehouse.getAllPermits().size());
//    }
//
//}
