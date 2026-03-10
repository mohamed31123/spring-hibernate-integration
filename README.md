# 🌱 Spring & Hibernate Integration

<div align="center">

![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/Spring_Framework-5.x-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate_ORM-5.x-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

**Un projet Java d'intégration complète entre Spring et Hibernate avec implémentation du pattern DAO.**

[Vue d'ensemble](#-vue-densemble) •
[Technologies](#-technologies) •
[Architecture](#-architecture) •
[Installation](#-installation) •
[Étapes du projet](#-étapes-du-projet) •
[Extensions](#-extensions-possibles)

</div>

---

## 📖 Vue d'ensemble

Ce projet illustre l'intégration du framework **Spring** avec l'ORM **Hibernate** dans une application Java d'entreprise. Il met en œuvre le **pattern DAO (Data Access Object)** pour la persistance des données, avec une entité `Product` mappée vers une base de données relationnelle MySQL.

L'objectif est de démontrer comment :
- Configurer Spring pour gérer la `SessionFactory` d'Hibernate
- Utiliser l'injection de dépendances de Spring dans les couches DAO
- Appliquer la gestion déclarative des transactions avec `@Transactional`
- Réaliser des opérations CRUD complètes via l'API Hibernate

---

## 🛠️ Technologies

| Technologie       | Version | Rôle                                       |
|-------------------|---------|--------------------------------------------|
| Java              | 8+      | Langage de programmation principal         |
| Spring Core       | 5.x     | Conteneur IoC & Injection de dépendances   |
| Spring ORM        | 5.x     | Intégration avec Hibernate                 |
| Hibernate ORM     | 5.x     | Mapping Objet-Relationnel (ORM)            |
| MySQL             | 8.x     | Système de gestion de base de données      |
| Maven             | 3.x     | Gestion des dépendances et build           |
| JUnit             | 4/5     | Tests unitaires                            |

---

## 🏗️ Architecture

Le projet suit une **architecture en couches** claire et découplée :


<img width="1409" height="1325" alt="Diagramme sans nom drawio (8)" src="https://github.com/user-attachments/assets/f19e9e49-59f5-4552-996f-710400abc0f1" />


---

## ✅ Prérequis

Assurez-vous d'avoir installé :

- [Java JDK 8+](https://www.oracle.com/java/technologies/downloads/)
- [Apache Maven 3.x](https://maven.apache.org/download.cgi)
- [MySQL Server 8.x](https://dev.mysql.com/downloads/mysql/)
- Un IDE : [IntelliJ IDEA](https://www.jetbrains.com/idea/) ou [Eclipse](https://www.eclipse.org/)

---



```xml
<!-- 1. DataSource -->
<bean id="dataSource"
      class="org.springframework.jdbc.datasource.DriverManagerDataSource">
    <property name="driverClassName" value="com.mysql.cj.jdbc.Driver"/>
    <property name="url"             value="jdbc:mysql://localhost:3306/spring_hibernate_db"/>
    <property name="username"        value="root"/>
    <property name="password"        value="root"/>
</bean>

<!-- 2. SessionFactory Hibernate -->
<bean id="sessionFactory"
      class="org.springframework.orm.hibernate5.LocalSessionFactoryBean">
    <property name="dataSource"     ref="dataSource"/>
    <property name="packagesToScan" value="com.example.model"/>
    <property name="hibernateProperties">
        <props>
            <prop key="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</prop>
            <prop key="hibernate.show_sql">true</prop>
            <prop key="hibernate.format_sql">true</prop>
            <prop key="hibernate.hbm2ddl.auto">update</prop>
        </props>
    </property>
</bean>

<!-- 3. Transaction Manager -->
<bean id="transactionManager"
      class="org.springframework.orm.hibernate5.HibernateTransactionManager">
    <property name="sessionFactory" ref="sessionFactory"/>
</bean>

<!-- 4. Active les transactions déclaratives -->
<tx:annotation-driven transaction-manager="transactionManager"/>

<!-- 5. DAO Bean -->
<bean id="productDao" class="com.example.dao.ProductDaoImpl">
    <property name="sessionFactory" ref="sessionFactory"/>
</bean>
```

### Propriétés Hibernate

| Propriété                | Valeur        | Description                               |
|--------------------------|---------------|-------------------------------------------|
| `hibernate.dialect`      | MySQL8Dialect | Dialecte SQL adapté à MySQL 8             |
| `hibernate.show_sql`     | true          | Affiche les requêtes SQL en console       |
| `hibernate.format_sql`   | true          | Formate les requêtes SQL affichées        |
| `hibernate.hbm2ddl.auto` | update        | Crée/met à jour le schéma automatiquement |


## 📋 Étapes du projet

Ce projet a été construit de manière incrémentale en 8 étapes :

---

### Étape 1 — Initialisation du projet Maven

Création d'un projet Java standard avec Maven. Configuration du `pom.xml` avec les dépendances Spring, Hibernate et MySQL :

```xml
<dependencies>
    <!-- Spring Context & ORM -->
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-context</artifactId>
        <version>5.3.23</version>
    </dependency>
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-orm</artifactId>
        <version>5.3.23</version>
    </dependency>
    <!-- Hibernate Core -->
    <dependency>
        <groupId>org.hibernate</groupId>
        <artifactId>hibernate-core</artifactId>
        <version>5.6.14.Final</version>
    </dependency>
    <!-- MySQL Connector -->
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
    <!-- JUnit -->
    <dependency>
        <groupId>junit</groupId>
        <artifactId>junit</artifactId>
        <version>4.13.2</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

### Étape 2 — Configuration de la base de données

Mise en place de la base de données MySQL et configuration du `DataSource` Spring dans `applicationContext.xml`.

---

### Étape 3 — Création de l'entité `Product`

Définition de la classe POJO `Product` avec les annotations JPA/Hibernate :

```java
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private double price;

    @Column(name = "quantity")
    private int quantity;

    // Constructeurs, Getters & Setters
}
```

---

### Étape 4 — Création de l'interface DAO

Définition du **contrat DAO** `ProductDao` avec les opérations CRUD :

```java
public interface ProductDao {
    void save(Product product);
    Product findById(int id);
    List<Product> findAll();
    void update(Product product);
    void delete(int id);
}
```

---

### Étape 5 — Implémentation du DAO `ProductDaoImpl`

Implémentation concrète utilisant la `SessionFactory` d'Hibernate injectée par Spring :

```java
@Repository
public class ProductDaoImpl implements ProductDao {

    private SessionFactory sessionFactory;

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public void save(Product product) {
        sessionFactory.getCurrentSession().save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        return sessionFactory.getCurrentSession().get(Product.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Product", Product.class)
                .list();
    }

    @Override
    @Transactional
    public void update(Product product) {
        sessionFactory.getCurrentSession().update(product);
    }

    @Override
    @Transactional
    public void delete(int id) {
        Product product = findById(id);
        if (product != null) {
            sessionFactory.getCurrentSession().delete(product);
        }
    }
}
```

---

### Étape 6 — Configuration de Spring et Hibernate

Câblage complet dans `applicationContext.xml` :
`DataSource` → `SessionFactory` → `TransactionManager` → `ProductDaoImpl`.

---

### Étape 7 — Vérification de la configuration

Test du contexte Spring pour vérifier que tous les beans sont correctement instanciés et que la connexion à la base de données fonctionne :

```java
public class App {
    public static void main(String[] args) {
        ApplicationContext context =
            new ClassPathXmlApplicationContext("applicationContext.xml");

        ProductDao productDao = context.getBean("productDao", ProductDao.class);
        System.out.println("✅ Spring & Hibernate configurés avec succès !");
        System.out.println("Bean ProductDao : " + productDao);
    }
}
```

---

### Étape 8 — Test et utilisation du DAO

Tests complets des opérations CRUD via JUnit :

```java
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:applicationContext.xml")
public class ProductDaoTest {

    @Autowired
    private ProductDao productDao;

    @Test
    public void testSaveProduct() {
        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("High-end laptop");
        p.setPrice(1299.99);
        p.setQuantity(10);
        productDao.save(p);
        assertNotNull(p.getId());
    }

    @Test
    public void testFindAll() {
        List<Product> products = productDao.findAll();
        assertNotNull(products);
        System.out.println("Nombre de produits : " + products.size());
    }

    @Test
    public void testUpdateProduct() {
        Product p = productDao.findById(1);
        p.setPrice(999.99);
        productDao.update(p);
        assertEquals(999.99, productDao.findById(1).getPrice(), 0.01);
    }

    @Test
    public void testDeleteProduct() {
        productDao.delete(1);
        assertNull(productDao.findById(1));
    }
}
```

---

## 🚀 Extensions possibles

### 1. Entité `Category` avec relation `@ManyToOne`

```java
@Entity
@Table(name = "category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;
}

// Dans Product.java — ajouter :
@ManyToOne
@JoinColumn(name = "category_id")
private Category category;
```

### 2. Interface web via Spring MVC ou Servlets

Ajout d'un `DispatcherServlet`, de contrôleurs `@Controller` et de vues JSP pour exposer les opérations CRUD via HTTP.

### 3. Tests unitaires avancés avec JUnit et Spring

Utilisation de `@RunWith(SpringJUnit4ClassRunner.class)` et `@ContextConfiguration` pour des tests d'intégration complets sur la couche DAO.

---

## 🔑 Concepts clés

| Concept | Description |
|---|---|
| `SessionFactory` | Fabrique de sessions Hibernate, configurée comme bean Spring |
| `@Transactional` | Gestion déclarative des transactions via Spring AOP |
| `LocalSessionFactoryBean` | FactoryBean Spring qui crée la `SessionFactory` Hibernate |
| `HibernateTransactionManager` | Gestionnaire de transactions pour Hibernate |
| `@Entity` / `@Table` | Annotations JPA pour mapper une classe Java à une table SQL |
| `@Repository` | Stéréotype Spring pour les composants d'accès aux données |
| `getCurrentSession()` | Récupère la session Hibernate liée à la transaction courante |

---





## 👤 Auteur

**Mohamed Eddinari**
- GitHub : [@mohamed31123](https://github.com/mohamed31123)
- Cours : [MLIAEdu — Spring & Hibernate Integration](https://mliaedu.toubkalit.com/student/courses/17/labs/214)

---

<div align="center">

> 💡 *Ce projet est idéal comme base de démarrage pour toute application Java nécessitant une persistance avec Spring et Hibernate.*

</div>
