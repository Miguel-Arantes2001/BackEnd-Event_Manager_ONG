# 🧑‍🤝‍🧑 Sistema de Gestão de Voluntários (Backend)

API REST desenvolvida com **Java + Spring Boot** para gerenciar eventos, turnos e inscrições de voluntários.

Este projeto tem como objetivo apoiar a organização de ações sociais, permitindo um controle simples e eficiente de participantes.

---

## 🚀 Funcionalidades

* Cadastro e listagem de eventos
* Criação de turnos com limite de vagas
* Inscrição de voluntários em turnos
* Validação básica de regras (ex: limite de vagas)

---

## 🛠️ Tecnologias utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* Maven

---

## 📁 Estrutura do projeto

```
src/main/java
├── controller   # Endpoints da API
├── service      # Regras de negócio
├── repository   # Acesso ao banco de dados
├── model        # Entidades
├── dto          # Objetos de transferência de dados
├── exception    # Tratamento de erros
```

---

## ▶️ Como executar

### 1. Clonar o repositório

```bash
git clone https://github.com/seu-usuario/seu-repo.git
cd seu-repo
```

### 2. Configurar o banco de dados

Edite o arquivo:

```
src/main/resources/application.properties
```

Exemplo:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/voluntarios
spring.datasource.username=root
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
```

---

### 3. Rodar a aplicação

```bash
./mvnw spring-boot:run
```

Ou execute pela IDE a classe principal do projeto.

---

## 📡 Endpoints principais

### Eventos

* `POST /eventos`
* `GET /eventos`
* `GET /eventos/{id}`

### Turnos

* `POST /turnos`
* `GET /turnos`

### Inscrições

* `POST /inscricoes`
* `GET /inscricoes`

---

## 📌 Observações

* Projeto em desenvolvimento
* Estrutura pensada para evolução futura (autenticação, frontend, integrações, etc.)

---

## 👨‍💻 Autor

Miguel Arantes
