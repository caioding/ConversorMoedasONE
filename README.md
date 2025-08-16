# 💱 Currency Converter

A simple **Java console application** for converting currencies using real-time exchange rates from [Exchange Rate API](https://www.exchangerate-api.com/).  
The app provides a **menu-driven interface** for conversions between USD, ARS, BRL, and COP.

---

## ✨ Features

- 🔄 Real-time exchange rates via Exchange Rate API
- 📜 Menu-driven user interface
- 💵 Converts between:
    - USD ⇆ ARS (Argentine Peso)
    - USD ⇆ BRL (Brazilian Real)
    - USD ⇆ COP (Colombian Peso)

---

## 🛠️ Requirements

- ☕ Java **11 or higher**
- 📦 Maven
- 🌐 Internet connection (for API requests)
- 📚 Gson library (already included in dependencies)

---

## 🚀 How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/your-username/currency-converter.git
   cd currency-converter
   ```

2. Build the project with Maven:

   ```bash
   mvn clean install
   ```

3. Run the application:

   ```bash
   mvn exec:java -Dexec.mainClass="org.example.ConversorMoedas"
   ```

---

## ⚙️ Configuration

- The API key is defined in the source code (`ConversorMoedas.java`).  
  If necessary, replace it with your own API key from [Exchange Rate API](https://www.exchangerate-api.com/).

---

## 📋 Example Menu

```
Seja bem-vindo/a ao Conversor de Moeda =]

1. Dólar => Peso argentino
2. Peso argentino => Dólar
3. Dólar => Real brasileiro
4. Real brasileiro => Dólar
5. Dólar => Peso colombiano
6. Peso colombiano => Dólar
7. Sair

Escolha uma opção válida:
```

---

## 📄 License

This project is for **educational purposes** only.  
Feel free to use and modify it for learning.  
