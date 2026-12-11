# Design Notes - Tutorial 7

1. Modularity: I applied the Dependency Inversion principle in `ProductService.java`, which depends on the `ProductRepository` interface (in the `repository` package) and gets it through its constructor, so it never names `InMemoryProductRepository` and does not know how products are stored.

2. Testability: because `ProductService` now receives its repository through the constructor, `ProductServiceTest.java` can build the service with a Mockito mock of `ProductRepository` and test `findById` and `deleteProduct` (including the `ProductNotFoundException` case) without starting Spring, which I could not do in Lecture 6 when the service created and held its own product list.

3. Swap test: moving to a database would only mean writing a new class such as `JdbcProductRepository` that implements `ProductRepository` and removing `@Repository` from `InMemoryProductRepository`, while `ProductService.java`, `ProductController.java` and `GlobalExceptionHandler.java` would not change at all.
