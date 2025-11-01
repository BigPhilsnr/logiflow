package com.logiflow.config;

import com.logiflow.model.*;
import com.logiflow.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create sample users
        Set<Role> adminRoles = new HashSet<>(Arrays.asList(Role.ADMIN));
        Set<Role> managerRoles = new HashSet<>(Arrays.asList(Role.MANAGER));
        Set<Role> employeeRoles = new HashSet<>(Arrays.asList(Role.EMPLOYEE));

        User admin = new User("admin", passwordEncoder.encode("admin123"), "admin@logiflow.com", adminRoles);
        User manager = new User("manager", passwordEncoder.encode("manager123"), "manager@logiflow.com", managerRoles);
        User employee = new User("employee", passwordEncoder.encode("employee123"), "employee@logiflow.com", employeeRoles);

        userRepository.saveAll(Arrays.asList(admin, manager, employee));

        // Create sample suppliers
        Supplier supplier1 = new Supplier();
        supplier1.setName("Global Electronics Ltd");
        supplier1.setContactPerson("John Smith");
        supplier1.setEmail("contact@globalelectronics.com");
        supplier1.setPhone("+1-555-0101");
        supplier1.setAddress("123 Tech Street, Silicon Valley, CA");

        Supplier supplier2 = new Supplier();
        supplier2.setName("Fashion Forward Inc");
        supplier2.setContactPerson("Sarah Johnson");
        supplier2.setEmail("orders@fashionforward.com");
        supplier2.setPhone("+1-555-0202");
        supplier2.setAddress("456 Style Avenue, New York, NY");

        supplierRepository.saveAll(Arrays.asList(supplier1, supplier2));

        // Create sample customers
        Customer customer1 = new Customer();
        customer1.setName("TechCorp Solutions");
        customer1.setEmail("procurement@techcorp.com");
        customer1.setPhone("+1-555-0303");
        customer1.setAddress("789 Business Blvd, Austin, TX");
        customer1.setCustomerType("Corporate");

        Customer customer2 = new Customer();
        customer2.setName("RetailMax Stores");
        customer2.setEmail("buying@retailmax.com");
        customer2.setPhone("+1-555-0404");
        customer2.setAddress("321 Commerce Drive, Chicago, IL");
        customer2.setCustomerType("Retail");

        customerRepository.saveAll(Arrays.asList(customer1, customer2));

        // Create sample warehouses
        Warehouse warehouse1 = new Warehouse();
        warehouse1.setName("Main Distribution Center");
        warehouse1.setLocation("500 Logistics Way, Atlanta, GA");
        warehouse1.setCapacity(10000);

        Warehouse warehouse2 = new Warehouse();
        warehouse2.setName("West Coast Facility");
        warehouse2.setLocation("200 Harbor Drive, Los Angeles, CA");
        warehouse2.setCapacity(8000);

        warehouseRepository.saveAll(Arrays.asList(warehouse1, warehouse2));

        // Create sample products
        Product product1 = new Product();
        product1.setName("Wireless Headphones");
        product1.setDescription("High-quality wireless headphones with noise cancellation");
        product1.setSku("WH-001");
        product1.setPrice(new BigDecimal("199.99"));
        product1.setCategory("Electronics");

        Product product2 = new Product();
        product2.setName("Designer T-Shirt");
        product2.setDescription("Cotton t-shirt with modern design");
        product2.setSku("TS-002");
        product2.setPrice(new BigDecimal("29.99"));
        product2.setCategory("Clothing");

        Product product3 = new Product();
        product3.setName("Office Chair");
        product3.setDescription("Ergonomic office chair with lumbar support");
        product3.setSku("OC-003");
        product3.setPrice(new BigDecimal("349.99"));
        product3.setCategory("Furniture");

        productRepository.saveAll(Arrays.asList(product1, product2, product3));

        // Create sample inventory
        Inventory inventory1 = new Inventory();
        inventory1.setProduct(product1);
        inventory1.setWarehouse(warehouse1);
        inventory1.setQuantity(150);
        inventory1.setMinStockLevel(20);
        inventory1.setMaxStockLevel(500);
        inventory1.setLastUpdated(LocalDateTime.now());

        Inventory inventory2 = new Inventory();
        inventory2.setProduct(product2);
        inventory2.setWarehouse(warehouse1);
        inventory2.setQuantity(300);
        inventory2.setMinStockLevel(50);
        inventory2.setMaxStockLevel(1000);
        inventory2.setLastUpdated(LocalDateTime.now());

        Inventory inventory3 = new Inventory();
        inventory3.setProduct(product3);
        inventory3.setWarehouse(warehouse2);
        inventory3.setQuantity(75);
        inventory3.setMinStockLevel(10);
        inventory3.setMaxStockLevel(200);
        inventory3.setLastUpdated(LocalDateTime.now());

        inventoryRepository.saveAll(Arrays.asList(inventory1, inventory2, inventory3));

        // Create sample purchase order
        PurchaseOrder po1 = new PurchaseOrder();
        po1.setSupplier(supplier1);
        po1.setOrderDate(LocalDateTime.now().minusDays(5));
        po1.setExpectedDeliveryDate(LocalDateTime.now().plusDays(10));
        po1.setStatus(OrderStatus.PENDING);

        // Add order items
        OrderItem item1 = new OrderItem();
        item1.setProduct(product1);
        item1.setQuantity(50);
        item1.setUnitPrice(product1.getPrice());
        item1.setPurchaseOrder(po1);

        po1.setOrderItems(Arrays.asList(item1));

        purchaseOrderRepository.save(po1);

        // Create sample sales order
        SalesOrder so1 = new SalesOrder();
        so1.setCustomer(customer1);
        so1.setOrderDate(LocalDateTime.now().minusDays(2));
        so1.setExpectedDeliveryDate(LocalDateTime.now().plusDays(5));
        so1.setStatus(OrderStatus.CONFIRMED);

        // Add order items
        OrderItem item2 = new OrderItem();
        item2.setProduct(product1);
        item2.setQuantity(10);
        item2.setUnitPrice(product1.getPrice());
        item2.setSalesOrder(so1);

        OrderItem item3 = new OrderItem();
        item3.setProduct(product2);
        item3.setQuantity(25);
        item3.setUnitPrice(product2.getPrice());
        item3.setSalesOrder(so1);

        so1.setOrderItems(Arrays.asList(item2, item3));

        salesOrderRepository.save(so1);

        // Create sample shipment
        Shipment shipment1 = new Shipment();
        shipment1.setSalesOrder(so1);
        shipment1.setShipmentDate(LocalDateTime.now().minusDays(1));
        shipment1.setDeliveryDate(LocalDateTime.now().plusDays(3));
        shipment1.setStatus(ShipmentStatus.IN_TRANSIT);
        shipment1.setTrackingNumber("TRK123456789");
        shipment1.setCarrier("FedEx");

        shipmentRepository.save(shipment1);
    }
}