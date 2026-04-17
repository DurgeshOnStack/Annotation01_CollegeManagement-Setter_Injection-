# 🎓 Spring Core Dependency Injection Example

A simple Java project demonstrating **Dependency Injection using Spring Core (Annotation-based configuration)**.
This project models a basic **College system** with `Professor` and `Department` beans injected into a `College` bean.

---

## 🚀 Features

* Annotation-based Spring configuration
* Loose coupling using **Dependency Injection**
* Component scanning with `@ComponentScan`
* Bean wiring using `@Autowired`
* Clean and simple project structure for beginners

---

## 🧱 Project Structure

```
com.nit
│
├── config
│   └── AppConfig.java
│
├── main
│   └── AppMain.java
│
└── sbeans
    ├── College.java
    ├── Department.java
    └── Professor.java
```

---

## ⚙️ Technologies Used

* Java
* Spring Core (IOC Container)
* Eclipse IDE (optional)

---

## 📄 Class Overview

### 🔹 Configuration Class

* **AppConfig.java**

  * Enables component scanning for Spring beans
  *

---

### 🔹 Main Class

* **AppMain.java**

  * Loads Spring container
  * Retrieves beans and sets values
  * Prints final output
  *

---

### 🔹 Model Classes

* **College.java**

  * Main class containing `Professor` and `Department`
  * Uses `@Autowired` for dependency injection
  *

* **Department.java**

  * Holds department details
  *

* **Professor.java**

  * Holds professor details
  *

---

## 🔄 How It Works

1. Spring container is initialized using `AnnotationConfigApplicationContext`
2. Beans are automatically detected via `@Component`
3. Dependencies are injected using `@Autowired`
4. Values are set manually in the main method
5. Final object (`College`) prints all details

---

## ▶️ Sample Output

```
College: ABC Engineering College
Professor: Rajesh Subject: (Java)
Department: CSE Building: Block A
```

---

## 🧪 How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/your-repo-name.git
   ```

2. Open in IDE (Eclipse / IntelliJ)

3. Run:

   ```
   AppMain.java
   ```

---

## 💡 Key Concepts Demonstrated

* Inversion of Control (IoC)
* Dependency Injection (DI)
* Spring Beans Lifecycle
* Annotation-based configuration

---

## 📌 Future Improvements

* Add constructor injection
* Introduce interfaces for better abstraction
* Convert to Spring Boot project
* Add REST API layer

---

## 🤝 Contributing

Feel free to fork this repo and submit pull requests!

---

## 📜 License

This project is open-source and available under the MIT License.

---

⭐ If this helped you, consider giving it a star!
