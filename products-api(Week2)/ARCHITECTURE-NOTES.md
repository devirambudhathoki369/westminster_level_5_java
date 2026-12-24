# Architecture Notes - Tutorial 9

## Layer audit

- A - Pass. No controller references a repository, `ProductController` only calls `ProductService`.
- B - Pass. `ProductService` does not use `ResponseEntity`, `HttpStatus` or any `org.springframework.http` class.
- C - Pass. Every `ProductController` method is one line that calls one service method.
- D - Pass. `ProductService` throws `ProductNotFoundException` and only `GlobalExceptionHandler` turns it into a 404.
- E - Pass. The field and constructor parameter in `ProductService` are the `ProductRepository` interface.
- F - Pass. Constructor injection is used everywhere, there is no field `@Autowired` or `new ProductService`.
- G - Pass. The only fields in the controllers and the service are final collaborators.

## Architecture rationale

### 1. Name the architecture

The application uses a three-layer architecture. `ProductController` handles HTTP only, `ProductService` holds the business logic, such as rejecting an unknown id, and `InMemoryProductRepository` stores the data behind the `ProductRepository` interface. `GlobalExceptionHandler` turns a `ProductNotFoundException` into a 404 response.

### 2. Justify it with a quality

`ProductService` receives a `ProductRepository` through its constructor and never names `InMemoryProductRepository`, so coupling between the business logic and storage is low. Cohesion is high because each class has one job: a change to a URL only affects `ProductController`, and a change to storage only affects the repository class.

### 3. Show the evidence

Figure 1 (`docs/diagrams/post-sequence.png`) shows POST /products/digital passing through every layer in order. Figure 2 (`docs/diagrams/class-diagram.png`) shows the service pointing at the interface. `ProductServiceTest` replaces the repository with a Mockito mock, and the layer audit above found no violations.

### 4. State the trade-off

Storage is in-memory by design, to keep the scope on object-oriented design. The cost is that products are lost on every restart and two running copies would not share data. Moving to a database would require a new class implementing `ProductRepository` and database configuration, but no change to `ProductService`.

## Still to do

1. Add a `@WebMvcTest` for `ProductController` and write `TESTING-NOTES.md` - by 31 December 2026
2. Reject a negative price when a product is created with POST - by 4 January 2027
3. Write the AI-use notes for the report - by 7 January 2027
