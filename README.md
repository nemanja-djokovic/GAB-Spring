# ucenje

Spring Boot REST API za oglase nekretnina sa JWT autentifikacijom.

**Ovo je projekat na kojem sam učio Spring.** Nije produkcioni kod: neke stvari su namerno ostavljene jednostavne, a poznata ograničenja su navedena pri dnu.

## Šta sam kroz projekat naučio
- **Slojevita (layered) arhitektura**: `controller` → `service` → `repository` → `model`. Kontroler samo prima zahtev i vraća odgovor, poslovna logika je u servisu, a pristup bazi u repozitorijumu.
- **DTO i mapiranje**: zasebni objekti za ulaz i izlaz (`DTO/`, `mapper/`), da entiteti ne idu direktno ka klijentu.
- **JWT autentifikacija**: login vraća potpisan token, a `JwtAuthFilter` ga na svakom zahtevu proverava i postavlja korisnika u `SecurityContext`. Lozinke se čuvaju kao BCrypt heš. Sesija je stateless.
- **Spring Security**: `SecurityFilterChain`, javne i zaštićene rute, `@PreAuthorize` i `@EnableMethodSecurity`.
- **Validacija i obrada grešaka**: `@Valid` na DTO-ima i `GlobalExceptionHandler` sa sopstvenim izuzecima.
- **Unit testovi**: testovi za kontroler (`RealEstateControllerTest`) i servis (`RealEstateServicesTest`), uključujući parametrizovane testove (`@ValueSource`).
- **Konfiguracija i tajne**: izdvajanje lozinki i JWT secret-a iz repoa (`application-local.properties`, promenljive okruženja).
- **Dokumentacija API-ja**: Swagger/OpenAPI preko springdoc-a.
- **Rad sa gitom**: inicijalizacija repoa, `.gitignore`, push na GitHub.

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
5. Unit testovi: `./mvnw test`
