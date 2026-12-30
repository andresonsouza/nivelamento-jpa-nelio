# ☕ Nivelamento sobre JPA & Hibernate — Curso Spring Boot (Prof. Nélio Alves)

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-Atual-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![JPA](https://img.shields.io/badge/JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white) ![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white) ![Status](https://img.shields.io/badge/Status-Conclu%C3%ADdo-brightgreen?style=for-the-badge)

> Repositório criado para armazenar os projetos práticos do **módulo de nivelamento sobre JPA (Java Persistence API) e Hibernate** do curso **Java Completo / Spring Boot** ministrado pelo **Prof. Nélio Alves** na Udemy.

---

## 📌 Sobre o Projeto

Antes de avançar para o ecossistema Spring Data JPA, este módulo tem como objetivo consolidar os fundamentos do **Mapeamento Objeto-Relacional (ORM)** com JPA puro e Hibernate.

O repositório está dividido em duas etapas práticas que mostram a evolução da configuração de um projeto Java:

1. **`aulajpa`**: Projeto Java simples demonstrando a estrutura básica de entidades de domínio (ex.: `Pessoa`) e persistência inicial sem gerenciador de dependências.
2. **`aulajpamavem`**: Projeto convertido/criado com **Apache Maven**, integrando **Hibernate**, **JPA (`persistence.xml`)** e conexão com banco de dados relacional para realizar operações CRUD completas com `EntityManager` e `EntityManagerFactory`.

---

## 📂 Estrutura do Repositório

```text
nivelamento-jpa-nelio/
├── aulajpa/           # Projeto Java inicial (sem Maven) - estrutura de domínio
├── aulajpamavem/      # Projeto com Maven + JPA/Hibernate + persistence.xml
├── .gitignore
└── README.md
```

---

## 🧠 Conceitos Abordados

Durante o desenvolvimento deste módulo, foram praticados os seguintes conceitos:

* **Mapeamento Objeto-Relacional (ORM)** com anotações JPA (`jakarta.persistence.*`):
  * `@Entity`
  * `@Id`
  * `@GeneratedValue(strategy = GenerationType.IDENTITY)`
* **Gerenciamento de dependências** com **Maven (`pom.xml`)**
* **Configuração da unidade de persistência** via `META-INF/persistence.xml`
* **Ciclo de vida das entidades** e uso de:
  * `EntityManagerFactory`
  * `EntityManager`
* **Controle de transações** (`getTransaction().begin()` e `commit()`)
* **Operações básicas (CRUD)**:
  * **Inserir** (`em.persist(...)`)
  * **Buscar por ID** (`em.find(...)`)
  * **Remover** (`em.remove(...)`) — entendendo a diferença entre objeto *monitorado* e *destacado*

---

## 🛠️ Tecnologias Utilizadas

* **Java 21 (LTS)**
* **Spring Boot** *(4.2.1)*
* **JPA (Jakarta Persistence API)**
* **Hibernate** (implementação JPA)
* **Apache Maven**
* **MySQL / MariaDB** *(ou banco relacional configurado no `persistence.xml`)*
* **IDE**: Eclipse / STS / IntelliJ IDEA

---

## 🚀 Como Executar o Projeto

### Pré-requisitos

* Ter o **Java JDK 21** instalado
* Ter o **Maven** configurado (para o módulo `aulajpamavem`)
* Ter um banco de dados relacional ativo (ex.: MySQL via XAMPP/Docker/local) compatível com as credenciais do `persistence.xml`

### Passo a passo

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/andresonsouza/nivelamento-jpa-nelio.git
   ```

2. **Acesse a pasta desejada:**

   ```bash
   cd nivelamento-jpa-nelio/aulajpamavem
   ```

3. **Configure o banco de dados:**

   * Abra o arquivo `src/main/resources/META-INF/persistence.xml`
   * Ajuste a URL JDBC, usuário e senha de acordo com o seu ambiente local

4. **Execute pela sua IDE:**

   * Importe `aulajpamavem` como um **Maven Project**
   * Aguarde o download das dependências
   * Execute a classe principal (`Programa.java` ou equivalente)

---

## 🎓 Créditos

* **Curso:** Java Completo / Spring Boot — Udemy
* **Instrutor:** [Prof. Nélio Alves](https://github.com/acenelio)

---

## 👨‍💻 Autor

Desenvolvido por **Andreson Souza**\
[![GitHub](https://img.shields.io/badge/GitHub-andresonsouza-181717?style=flat&logo=github)](https://github.com/andresonsouza)

---

> Se este repositório ajudou você nos seus estudos de JPA e Spring Boot, deixe uma ⭐ no projeto!
