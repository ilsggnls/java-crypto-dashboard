# Java Crypto Dashboard 🚀

A modern desktop application designed to track cryptocurrency prices in real-time. This project demonstrates how to work with external REST APIs, handle asynchronous programming in Java, and build graphical user interfaces (GUI) using JavaFX.

<img width="447" height="626" alt="image" src="https://github.com/user-attachments/assets/e5880134-f23d-456f-aaab-1ea5e24df806" />


## ✨ Features

* **Real-Time Data:** Fetches live market prices via the CoinGecko REST API.
* **Asynchronous Processing:** Keeps the UI responsive during data fetching using non-blocking I/O.
* **Dynamic UI:** Automatic color-coding for price changes (Green for gains, Red for losses).
* **Demo Mode:** Includes a built-in Mock Service to test the app without an internet connection or when hitting API rate limits.
* **Modern Java:** Leverages Java 17+ features such as `Records` and the modern `HttpClient`.

## 🛠 Tech Stack & Concepts

* **Language:** Java 17
* **Framework:** JavaFX (UI)
* **Build Tool:** Maven
* **JSON Parsing:** Google Gson
* **API:** [CoinGecko API](https://www.coingecko.com/en/api)
* **Core Concepts:** Multithreading (`CompletableFuture`), REST API Consumption, Clean Architecture (Separation of UI and Service logic).

## 🚀 Getting Started

### Prerequisites
* Java JDK 17 or higher
* Apache Maven installed

### Running the Application
1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR-USERNAME/Dashboard.git](https://github.com/YOUR-USERNAME/Dashboard.git)
