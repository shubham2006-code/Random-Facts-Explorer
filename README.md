# 🐱 Random Facts Explorer

<div align="center">

### 🚀 Internship Task 2 – Java REST API Client

A clean and interactive Java console application that fetches **random facts** from a public REST API using **Java HttpClient** and parses JSON responses with **Gson**.

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge\&logo=openjdk)
![REST API](https://img.shields.io/badge/REST-API-blue?style=for-the-badge)
![JSON](https://img.shields.io/badge/JSON-Gson-success?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

</div>

---

# ✨ Features

* 🌐 Connects to a Public REST API
* 📡 Sends HTTP GET Requests
* 📦 Parses JSON Responses using Gson
* 🐱 Fetches a New Random Fact Every Time
* 🔄 Fetch Another Fact without restarting
* ⚠️ Handles API & Network Errors
* 🧩 Clean Object-Oriented Design
* 💻 Interactive Console Interface

---

# 🛠 Tech Stack

* ☕ Java 17
* 🌍 Java HttpClient
* 📄 HttpRequest / HttpResponse
* 📦 Gson
* 🖥 VS Code

---

# 📂 Project Structure

```text
RandomFactsExplorer/
│
├── Main.java
├── ApiService.java
├── CatFact.java
├── Utility.java
├── lib/
└── README.md
```

---

# 🌐 REST API Used

**Cat Fact Ninja API**

```
https://catfact.ninja/fact
```

Every request returns a completely new random cat fact.

Example Response

```json
{
  "fact": "Cats sleep for around 16 hours a day.",
  "length": 36
}
```

---

# 🚀 How to Run

### Compile

```bash
javac -cp "lib/*" *.java
```

### Run

```bash
java -cp ".;lib/*" Main
```

---

# 💻 Sample Output

```text
==========================================
        RANDOM FACTS EXPLORER
==========================================

Fetching Random Fact...

------------------------------------------
🐱 Random Fact

Cats have over 20 muscles that control
their ears.

Length : 48 characters

------------------------------------------

1. Fetch Another Fact
2. Exit
```

---

# 📚 What I Learned

✔ Java REST API Integration

✔ Java HttpClient

✔ JSON Parsing using Gson

✔ Exception Handling

✔ Object-Oriented Programming

✔ Working with External APIs

---

# 🎯 Future Improvements

* ⭐ Save favourite facts
* ⭐ Support multiple public APIs
* ⭐ Search facts by keyword
* ⭐ GUI version using JavaFX

---

# 👨‍💻 Developed By

**Shubham Tiwari**

B.Tech – Computer Science & Engineering

Internship Task 2 Submission

---

<div align="center">

⭐ If you like this project, consider giving it a star.

Made with ❤️ using Java

</div>
