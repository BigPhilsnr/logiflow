# LogiFlow - Supply Chain Management System

A comprehensive Spring Boot application for managing supply chain operations including inventory, orders, shipments, and warehouse management.

## Features

- **JWT Authentication & Authorization** with role-based access control (ADMIN, MANAGER, EMPLOYEE)
- **Product Management** - CRUD operations for products with categories and SKUs
- **Inventory Management** - Track stock levels across multiple warehouses
- **Order Management** - Purchase orders from suppliers and sales orders to customers
- **Shipment Tracking** - Monitor delivery status with tracking numbers
- **Warehouse Management** - Manage multiple warehouse locations and capacities
- **Supplier & Customer Management** - Maintain relationships with business partners
- **RESTful APIs** with comprehensive endpoints
- **H2 Database** with web console for development

## Technology Stack

- **Java 17**
- **Spring Boot 3.4.0**
- **Spring Security** with JWT
- **Spring Data JPA**
- **H2 Database**
- **Maven** for dependency management
- **Jakarta Validation**

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd logiflow
```

2. Build the application:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Database Access

H2 Console is available at: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:mem:logiflow`
- **Username**: `sa`
- **Password**: (leave blank)

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration

### Products
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `POST /api/products` - Create new product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product
- `GET /api/products/category/{category}` - Get products by category
- `GET /api/products/search?name={name}` - Search products by name

### Inventory
- `GET /api/inventory` - Get all inventory items
- `GET /api/inventory/{id}` - Get inventory by ID
- `POST /api/inventory` - Create inventory item
- `PUT /api/inventory/{id}` - Update inventory
- `DELETE /api/inventory/{id}` - Delete inventory
- `GET /api/inventory/product/{productId}` - Get inventory by product
- `GET /api/inventory/warehouse/{warehouseId}` - Get inventory by warehouse
- `GET /api/inventory/low-stock` - Get low stock items

### Orders
- `GET /api/purchase-orders` - Get all purchase orders
- `GET /api/sales-orders` - Get all sales orders
- `POST /api/purchase-orders` - Create purchase order
- `POST /api/sales-orders` - Create sales order
- `GET /api/purchase-orders/supplier/{supplierId}` - Get orders by supplier
- `GET /api/sales-orders/customer/{customerId}` - Get orders by customer

### Shipments
- `GET /api/shipments` - Get all shipments
- `GET /api/shipments/{id}` - Get shipment by ID
- `POST /api/shipments` - Create shipment
- `PUT /api/shipments/{id}` - Update shipment
- `DELETE /api/shipments/{id}` - Delete shipment
- `GET /api/shipments/status/{status}` - Get shipments by status
- `GET /api/shipments/tracking/{trackingNumber}` - Get shipment by tracking number

### Warehouses
- `GET /api/warehouses` - Get all warehouses
- `GET /api/warehouses/{id}` - Get warehouse by ID
- `POST /api/warehouses` - Create warehouse
- `PUT /api/warehouses/{id}` - Update warehouse
- `DELETE /api/warehouses/{id}` - Delete warehouse
- `GET /api/warehouses/location/{location}` - Get warehouses by location

### Suppliers & Customers
- `GET /api/suppliers` - Get all suppliers
- `GET /api/customers` - Get all customers
- `POST /api/suppliers` - Create supplier
- `POST /api/customers` - Create customer
- `GET /api/suppliers/search?name={name}` - Search suppliers
- `GET /api/customers/search?name={name}` - Search customers

## Sample Data

The application includes sample data for:
- Users with different roles (admin, manager, employee)
- Products across various categories
- Warehouses in different locations
- Suppliers and customers
- Inventory items
- Sample orders and shipments

## Security

- JWT tokens are required for all API endpoints except authentication
- Role-based access control with ADMIN, MANAGER, and EMPLOYEE roles
- Passwords are encrypted using BCrypt

## Testing the Application

1. Register a new user or use existing sample users
2. Login to get JWT token
3. Use the token in Authorization header for API calls: `Bearer <token>`

Example login request:
```json
POST /api/auth/login
{
  "username": "admin",
  "password": "admin123"
}
```

## Development

### Project Structure
```
src/main/java/com/logiflow/
├── controller/     # REST controllers
├── model/         # JPA entities
├── repository/    # Data access layer
├── service/       # Business logic
├── security/      # JWT security configuration
├── config/        # Application configuration
└── payload/       # Request/Response DTOs
```

### Adding New Features

1. Create entity in `model/` package
2. Create repository interface in `repository/` package
3. Add business logic in `service/` package
4. Create REST controller in `controller/` package
5. Update sample data in `DataLoader.java`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.