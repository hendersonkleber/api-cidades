# 🌍 API de Cidades e Países

[![Java](https://img.shields.io/badge/Java-17+-red.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-Build-blue.svg)](https://maven.apache.org/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-14+-blue.svg)](https://www.postgresql.org/)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

API REST desenvolvida em **Spring Boot** para gerenciamento de países e cidades.  
O projeto utiliza **Java**, **JPA/Hibernate**, **Flyway** para migrações de banco de dados, **PostgreSQL** como banco relacional, **Swagger/OpenAPI** para documentação interativa e **JUnit/Mockito** para testes automatizados.

---

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3+**
- **Spring Data JPA**
- **Flyway** (controle de versão do banco)
- **PostgreSQL**
- **Swagger/OpenAPI**
- **JUnit 5 + Mockito**

---

## 🗄️ Banco de Dados

### Criação via **Flyway**
Os scripts SQL de criação de tabelas e inserts iniciais estão em `src/main/resources/db/migration`.

---

## 📖 Documentação da API (Swagger)

Após rodar o projeto, acesse:

👉 [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

---

## 🔗 Endpoints Principais

### Países
- `GET /paises` → Lista todos os países
- `GET /paises/{id}` → Busca país por ID
- `GET /paises/pesquisa/{pesquisa}` → Pesquisa países por um termo
- `POST /paises` → Cria novo país
- `PUT /paises` → Atualiza país
- `DELETE /paises/{id}` → Remove país

### Cidades
- `GET /cidades` → Lista todas as cidades
- `GET /cidades/{id}` → Busca cidade por ID
- - `GET /cidades/pesquisa/{pesquisa}` → Pesquisa cidades por um termo
- `POST /cidades` → Cria nova cidade
- `PUT /cidades` → Atualiza cidade
- `DELETE /cidades/{id}` → Remove cidade

---

## ✅ Testes

Rodar os testes:

```bash
./mvnw test
```

Os testes incluem:
- **Unitários** (Mockito para services e repositories)

---

## 📌 Melhorias Futuras

- Aumentar o coverage dos testes
- Cache de consultas frequentes
- CI/CD com GitHub Actions

---

## 👨‍💻 Autor

Desenvolvido por **Henderson Kleber**
