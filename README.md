# ucenje

Spring Boot REST API za oglase nekretnina sa JWT autentifikacijom. Projekat za učenje.

## Tehnologije
- Spring Boot 4.1.1, Java 27, Maven (`mvnw`)
- Spring Web, Data JPA (Hibernate), Validation, Security
- MS SQL Server (`mssql-jdbc`)
- JWT (jjwt 0.12.6), springdoc OpenAPI (Swagger UI)

## Struktura (`com.example.ucenje.ucenje`)
- `controller/` – `AuthController` (`/auth/login`, `/auth/register`), `RealEstateController` (CRUD), `HomeController`
- `service/` – `AuthService`, `UserService`, `JwtService`, `RealEstateServices`, `CityService`
- `repository/` – JPA repozitorijumi
- `model/` – entiteti `RealEstate`, `City`, `Company`, `User`, `UserBasic`
- `DTO/` – DTO klase, `Auth/*`, `HTTPResponse/ApiResponse` (zajednički omotač odgovora)
- `mapper/` – `RealEstateMapper`
- `exceptions/` – `NotFoundExceptions`, `ConflictException`, `GlobalExceptionHandler`
- `config/` – `SecurityConfig`, `JwtAuthFilter`, `OpenApiConfig`, `DevDataSeeder`

## Šta je urađeno
- **Nekretnine (CRUD)**: `GET /realestate` (javno), `GET /realestate/{id}`, `POST`, `PUT /realestate/{id}`, `DELETE /realestate/{id}`. Pri kreiranju/izmeni proverava se grad; `status=0`, `isActive=1`, `registered=false` postavljaju se automatski.
- **Autentifikacija**: registracija i login, BCrypt lozinke, JWT u `Authorization: Bearer <token>`, `JwtAuthFilter`, stateless sesija, CSRF isključen, `@PreAuthorize` na metodama.
- **Validacija i greške**: `@Valid` na DTO-ima, `GlobalExceptionHandler`.
- **Swagger UI**: `/swagger-ui.html`.

## Pokretanje
1. Potreban je SQL Server sa bazom `phpapp` (`localhost:1433\SQLEXPRESS`). Šemu ne pravi Hibernate (`ddl-auto=none`), tabele moraju postojati.
2. Kopiraj `src/main/resources/application-local.properties.example` u `application-local.properties` i popuni korisnika, lozinku i JWT secret (fajl je u `.gitignore`). Alternativa: promenljive okruženja `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`.
3. Pokreni: `./mvnw spring-boot:run`
4. Testiranje: `POST /auth/register`, pa `POST /auth/login`, token u `Authorization` header. Primer zahteva je u `body.json`.

## Poznate napomene
- `GET /realestate/{id}` zahteva token, jer je u `SecurityConfig` javna samo putanja `/realestate`.
- Neki servisi bacaju opšti `RuntimeException` umesto `NotFoundExceptions`.
- Update uvek resetuje `status`, `isActive` i `registered`.
- `jwt.expiration=360000` (ms) je 6 minuta.
- `Task`, `TaskNotFoundException` i `UserRepository` u korenu paketa su ostaci ranijeg učenja.

