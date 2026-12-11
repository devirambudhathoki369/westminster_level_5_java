# Product Domain — UML Class Diagram

```mermaid
classDiagram
    class Product {
        <<abstract>>
        -id : Long
        -name : String
        -price : double
        +Product()
        +Product(id : Long, name : String, price : double)
        +getId() : Long
        +getName() : String
        +setName(name : String) : void
        +getPrice() : double
        +setPrice(price : double) : void
        +setId(id : Long) : void
        +getSummary()* : String
    }

    class Discountable {
        <<interface>>
        +applyDiscount(rate : double) : void
        +getDiscountedPrice() : double
    }

    class DigitalProduct {
        -downloadUrl : String
        -fileSizeMB : double
        -discountRate : double
        +DigitalProduct()
        +DigitalProduct(id : Long, name : String, price : double, downloadUrl : String, fileSizeMB : double)
        +getDownloadUrl() : String
        +getFileSizeMB() : double
        +getSummary() : String
        +applyDiscount(rate : double) : void
        +getDiscountedPrice() : double
    }

    class PhysicalProduct {
        -weightKg : double
        -dimensions : String
        -discountedPrice : double
        +PhysicalProduct()
        +PhysicalProduct(id : Long, name : String, price : double, weightKg : double, dimensions : String)
        +getWeightKg() : double
        +setWeightKg(weightKg : double) : void
        +getDimensions() : String
        +setDimensions(dimensions : String) : void
        +getSummary() : String
        +applyDiscount(rate : double) : void
        +getDiscountedPrice() : double
    }

    class ProductService {
        -repository : ProductRepository
        +ProductService(repository : ProductRepository)
        +findAll() : List<Product>
        +findById(id : Long) : Product
        +addProduct(product : Product) : Product
        +deleteProduct(id : Long) : void
        +findByName(name : String) : List<Product>
        +getAllSummaries() : List<String>
    }

    class ProductRepository {
        <<interface>>
        +findAll() : List<Product>
        +findById(id : Long) : Optional<Product>
        +save(product : Product) : Product
        +delete(id : Long) : void
    }

    class InMemoryProductRepository {
        -store : Map<Long, Product>
        -nextId : Long
        +InMemoryProductRepository()
        +findAll() : List<Product>
        +findById(id : Long) : Optional<Product>
        +save(product : Product) : Product
        +delete(id : Long) : void
    }

    class ProductController {
        -productService : ProductService
        +ProductController(productService : ProductService)
        +getAllProducts() : List<Product>
        +getProductById(id : Long) : Product
        +deleteProduct(id : Long) : void
        +search(name : String) : List<Product>
        +getSummaries() : List<String>
        +createDigitalProduct(digitalProduct : DigitalProduct) : Product
        +createPhysicalProduct(physicalProduct : PhysicalProduct) : Product
    }

    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct
    Discountable <|.. DigitalProduct
    Discountable <|.. PhysicalProduct
    ProductRepository <|.. InMemoryProductRepository
    ProductController ..> ProductService
    ProductService ..> ProductRepository
```
