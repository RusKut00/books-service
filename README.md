# ⚙️ Технологический стек

| Компонент | Версия / Технология |
|------------|--------------------|
| Java | 1.8 |
| Spring Boot | 2.7.18 |
| Build Tool | Maven |
| Database | PostgreSQL 14 |
| ORM | Spring Data JPA (Hibernate) |
| Frontend | Thymeleaf, HTML5 |
| Контейнеризация | Docker, Docker Compose |

---
## 🐘 PostgreSQL через Docker

Файл `docker-compose.yml` уже включён в проект:

```yaml
version: "3.9"
services:
  postgres:
    image: postgres:14
    container_name: pg-books
    environment:
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
      POSTGRES_DB: books
    ports:
      - "5432:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data
volumes:
  pgdata:
```
### 🐘 Запуск базы данных

Для запуска PostgreSQL используется Docker Compose.  
Команда создаст контейнер `pg-books` и поднимет БД на порт **5432**.

```bash
docker compose up -d
```
Проверка запуска контейнера
```bash
docker ps
```
После запуска приложение будет доступно по следующим адресам:

- Главная страница (книги): [http://localhost:8080/books](http://localhost:8080/books)
- Клиенты: [http://localhost:8080/clients](http://localhost:8080/clients)
- Выдача книг: [http://localhost:8080/reading](http://localhost:8080/reading)
- REST API (JSON): [http://localhost:8080/api/readings](http://localhost:8080/api/readings)
