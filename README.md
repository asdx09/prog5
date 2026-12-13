# Étterem – étlapkezelő alkalmazás

Egyszerű étterem-weboldal: a vendégek kategóriánként böngészhetik az étlapot (képekkel, árakkal, allergénekkel) és megnézhetik a mai napi menüt, az adminisztrátor pedig kezelheti az ételeket, kategóriákat, allergéneket és az előre ütemezett napi menüket.

## Technológiák

- **Backend:** Spring Boot, Spring Data JPA, Spring Security (HTTP Basic), ModelMapper, Bean Validation
- **Frontend:** Angular (standalone komponensek, signalok)
- **Adatbázis:** PostgreSQL 17
- **Futtatás:** Docker Compose (nginx szolgálja ki a frontendet és továbbítja az `/api` hívásokat a backendnek)

## Mappák

| Mappa | Tartalom |
|---|---|
| `etterem-backend` | Spring Boot REST API (`hu.mik.pte.prog5.etterem`) |
| `etterem-angular` | Angular frontend |
| `etterem-database` | Csak az adatbázis Docker Compose fájlja, fejlesztéshez |
| `docker-compose.yml` | A teljes alkalmazás (adatbázis + backend + frontend) |

## Indítás Dockerrel (ajánlott)

Követelmény: Docker Desktop.

```bash
docker compose up --build
```

- Alkalmazás: http://localhost:8080
- Admin felület: http://localhost:8080/admin (felhasználónév: `admin`, jelszó: `admin`)
- Backend API közvetlenül: http://localhost:8082/api
- Swagger UI (API-dokumentáció): http://localhost:8082/swagger-ui.html

Első induláskor a backend létrehozza a táblákat és feltölti az adatbázist mintaadatokkal (kategóriák, ételek, allergének, a következő 7 nap napi menüi).

Az adatbázis teljes törlése és újratöltése:

```bash
docker compose down -v
docker compose up --build
```

## Indítás fejlesztői módban (Docker nélkül a backend és a frontend)

Követelmények: Java 25, Node.js 24, Docker (csak az adatbázishoz).

1. Adatbázis (a 5436-os porton):
   ```bash
   cd etterem-database
   docker compose up -d
   ```
2. Backend (a 8082-es porton):
   ```bash
   cd etterem-backend
   ./mvnw spring-boot:run
   ```
3. Frontend (a 4200-as porton, az `/api` hívásokat a `proxy.conf.json` továbbítja a backendnek):
   ```bash
   cd etterem-angular
   npm install
   npm start
   ```
   Ezután: http://localhost:4200

## Funkciók

**Vendég**
- Étlap kategóriánként, kategóriaszűrővel
- Ételek képpel, leírással, árral és allergénekkel
- Csak az elérhető ételek jelennek meg
- Mai napi menü

**Admin** (bejelentkezés után)
- Ételek létrehozása, szerkesztése, törlése, elérhetőség ki/be kapcsolása
- Kategóriák létrehozása, szerkesztése, törlése
- Allergének felvétele és törlése
- Napi menük összeállítása előre, adott dátumra, több étellel (egy napra egy menü)

## REST API

Publikus végpontok:

| Metódus | Útvonal | Leírás |
|---|---|---|
| GET | `/api/categories` | Kategóriák |
| GET | `/api/allergens` | Allergének |
| GET | `/api/dishes?categoryId=` | Elérhető ételek (opcionálisan kategóriára szűrve) |
| GET | `/api/dishes/{id}` | Egy étel |
| GET | `/api/daily-menus/today` | Mai napi menü |
| GET | `/api/daily-menus?date=YYYY-MM-DD` | Adott napi menü |

Admin végpontok (HTTP Basic, `ADMIN` szerepkör):

| Útvonal | Műveletek |
|---|---|
| `/api/admin/me` | GET – bejelentkezés ellenőrzése |
| `/api/admin/dishes` | GET, POST, `/{id}`: GET, PUT, DELETE, `/{id}/available?value=`: PATCH |
| `/api/admin/categories` | GET, POST, `/{id}`: GET, PUT, DELETE |
| `/api/admin/allergens` | GET, POST, `/{id}`: DELETE |
| `/api/admin/daily-menus?from=&to=` | GET, POST, `/{id}`: GET, PUT, DELETE |

## Tesztek

```bash
cd etterem-angular
npx ng test --watch=false
```
