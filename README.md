<div align="center">

# 🌿 Spring Data JPA Practice  
### 📚 Books & 👤 Employees CRUD Project

A clean and simple practice project using **Spring Boot + Spring Data JPA + MySQL**.

</div>


---

## 🏷️ **Overview**
This project is a **Spring Boot + Spring Data JPA practice application** demonstrating CRUD operations, custom finder methods, JPQL queries, sorting, pagination, and more.  
It includes two modules:

- **Book Management**
- **Employee Management**

This project is ideal for learning and practicing **Spring Data JPA** in a simple and clean way.

---

# 📑 Table of Contents
- [What is Spring Data JPA?](#what-is-spring-data-jpa)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Entities](#entities)
- [Database Configuration](#database-configuration)
- [Features Implemented](#features-implemented)
- [Custom Finder Methods](#custom-finder-methods)
- [Sorting](#sorting)
- [Pagination](#pagination)
- [JPQL & Native Queries](#jpql--native-queries)
- [ER Diagram](#er-diagram)
- [UML Class Diagram](#uml-class-diagram)
- [How to Run](#how-to-run)
- [GitHub Push Steps (Eclipse)](#github-push-steps-eclipse)
- [Author](#author)

---

# 📌 What is Spring Data JPA?

**Spring Data JPA** is a Spring framework module that makes database access extremely easy.

### ✔ Features:
- Auto-generated CRUD methods  
- Custom finder methods without SQL  
- Pagination & sorting built-in  
- Integration with Hibernate  
- Cleaner code with Repository pattern  
- JPQL and Native queries support  

---

# 🚀 Technologies Used

- **Java 17 / 21**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **Hibernate ORM**
- **MySQL**
- **Maven**
- **Lombok (optional)**

---

# 🗂 Project Structure

src/main/java/com.tejasandjava/
│
├── entity/
│ ├── Book.java
│ └── Employee.java
│
├── repository/
│ ├── BookRepository.java
│ └── EmployeeRepository.java
│
└── Sbms2DataJpaApplication.java


---

# 👤 Entities

## Employee Entity Fields
- id  
- name  
- city  
- gender  
- dep  
- salary  

## Book Entity Fields
- bookId  
- bookName  
- bookAuthor  
- bookPrice  
- bookQuantity  

---

# 🛢 Database Configuration

Add in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/jpadb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

🔥 Features Implemented
1️⃣ CRUD Operations
save(entity);
findAll();
findById(id);
deleteById(id);
deleteAll();
count();

2️⃣ Custom Finder Methods
List<Employee> findByName(String name);
List<Employee> findByCity(String city);
List<Employee> findByGender(String gender);
List<Employee> findByDep(String dep);

List<Employee> findByNameOrDep(String name, String dep);
List<Employee> findByNameContains(String keyword);
List<Employee> findBySalaryBetween(Double min, Double max);
List<Employee> findByCityStartingWith(String prefix);

📊 Sorting
Sort sort = Sort.by("salary").ascending();
employeeRepository.findAll(sort);


Multiple sorting:

Sort sort = Sort.by("dep").ascending()
                .and(Sort.by("salary").descending());

📃 Pagination
Pageable pageable = PageRequest.of(0, 5);
Page<Employee> page = employeeRepository.findAll(pageable);
page.getContent().forEach(System.out::println);

▶️ How to Run

Clone repository
Import into Eclipse as Maven Projec
Setup MySQL database
Run Sbms2DataJpaApplication.java
See output in console

🙌 Author

Tejas Indurkar
Java Developer | Spring Boot Learner
