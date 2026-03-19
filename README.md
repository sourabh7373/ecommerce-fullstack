E-Commerce Dashboard (Full-Stack)

A full-stack web application built using Spring Boot (Java) and React.js that allows users to manage products with basic CRUD operations.

🚀 Tech Stack
Backend

Java

Spring Boot

Spring Data JPA

H2 / MySQL Database

Frontend

React.js

Axios

HTML, CSS

📂 Project Structure
ecommerce-fullstack/
├── backend/        # Spring Boot backend
│   ├── src/main/java/com/example/backend/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   └── BackendApplication.java
│   └── pom.xml
│
├── frontend/       # React frontend
│   ├── src/
│   │   ├── components/
│   │   ├── App.js
│   │   └── index.js
│   └── package.json
⚙️ Features

Add new products

View all products

Delete products

REST API integration

Clean UI with React Hooks

🛠️ Backend Setup (Spring Boot)
cd backend
./mvnw spring-boot:run

Runs on: http://localhost:8080

API Endpoint: http://localhost:8080/products

💻 Frontend Setup (React)
cd frontend
npm install
npm start

Runs on: http://localhost:3000

🔗 API Endpoints
Method	Endpoint	Description
GET	/products	Get all products
POST	/products	Add product
DELETE	/products/{id}	Delete product
🧪 Sample Request (POST)
{
  "name": "Laptop",
  "price": 50000
}