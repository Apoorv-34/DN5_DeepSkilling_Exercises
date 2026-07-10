# Difference between JPA, Hibernate, and Spring Data JPA

## 1. Evolution of ORM Solutions
Object-Relational Mapping (ORM) abstracts interactions with database systems, mapping Java objects directly to database tables to eliminate boiler-plate JDBC code.

* **Hibernate XML Configuration**: Early ORM versions mapped Java objects using XML files (`Employee.hbm.xml`) alongside a database configuration XML file (`hibernate.cfg.xml`). This approach separated database mappings from source code but was tedious to maintain.
* **Hibernate Annotation Configuration**: Simplified mapping by replacing XML files with inline Java annotations (`@Entity`, `@Table`, `@Id`, `@Column`) directly inside the domain model classes.
* **Spring Data JPA**: A high-level abstraction layer that builds on top of JPA providers (such as Hibernate) to remove standard data-access boiler-plate code by dynamically generating implementation classes for repositories at runtime.

---

## 2. Core Objects of the Hibernate Framework

* **SessionFactory**: A thread-safe, heavyweight object created once during application startup. It acts as a factory for producing Hibernate Session instances.
* **Session**: A lightweight, non-thread-safe object representing a single physical connection/transaction with the database. Used to perform CRUD operations.
* **Transaction**: Represents a single unit of work in the database. Managed using `beginTransaction()`, `commit()`, and `rollback()` methods.
* **ConnectionProvider**: Configures and manages JDBC connection pooling.

---

## 3. Comparison Matrix

| Aspect | Java Persistence API (JPA) | Hibernate | Spring Data JPA |
| :--- | :--- | :--- | :--- |
| **Type** | Specification (JSR 338) | ORM Implementation Provider | Abstraction Layer |
| **Concrete Code** | Interfaces & definitions only | Concrete database mapping engine | Generates repository code at runtime |
| **Usage** | Standard API for persistence | Implements JPA specs directly | Wraps JPA provider to ease development |

---

## 4. Code Comparison

### Hibernate Implementation
```java
public Integer addEmployee(Employee employee) {
    Session session = factory.openSession();
    Transaction tx = null;
    Integer employeeID = null;
    try {
        tx = session.beginTransaction();
        employeeID = (Integer) session.save(employee); 
        tx.commit();
    } catch (HibernateException e) {
        if (tx != null) tx.rollback();
        e.printStackTrace(); 
    } finally {
        session.close(); 
    }
    return employeeID;
}
```

### Spring Data JPA Implementation
```java
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    public void addEmployee(Employee employee) {
        employeeRepository.save(employee);
    }
}
```
