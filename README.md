# 🏡 EstateFlow

### Your Trusted Real Estate Assistant


EstateFlow is a modern JavaFX desktop application designed to assist real estate professionals in managing customers, properties, and transactions efficiently. The application features customer and property management, deal tracking, interactive dashboard analytics, image handling, and automated HTML email notifications through an intuitive and user-friendly interface.

| Project | EstateFlow |
|---------|------------|
| Type | JavaFX Desktop Application |
| Language | Java |
| Database | MySQL |
| Build Tool | Maven |
| Status | ✅ Completed |

---
## 📌 Modules

| Module | Features |
|--------|----------|
| Authentication | Secure Login |
| Customer | Add, Search, Update, Delete, View |
| Property | Add, Search, Update, Delete, Images |
| Deals | Ongoing, Completed, Cancelled |
| Dashboard | Statistics & Charts |
| Email | HTML Email Notifications |

---
## ✨ Features

### 🔐 Authentication
- Secure Login

### 👤 Customer Module
- Add Customer
- Search Customer
- Update Customer
- Delete Customer
- View Customers
- Upload Customer Photo
- Upload PAN Card
- Upload Aadhaar Card
- Automated Email Notifications

### 🏡 Property Module
- Add Property
- Search Property
- Update Property
- Delete Property
- View Properties
- Upload Multiple Property Images
- Automatic Property Status Tracking
- Email Notifications

### 🤝 Deal Module
- Create Deals
- Modify Deals
- Ongoing / Completed / Cancelled Status
- Automatic Property Status Updates
- Commission Tracking
- Buyer & Seller Email Notifications

### 📊 Dashboard
- Customer Statistics
- Property Statistics
- Deal Statistics
- Pie Charts
- Bar Charts

### 📧 Email Automation
- Welcome Email
- Customer Deletion Email
- Property Notifications
- Deal Notifications
- HTML Email Templates

### 🎨 User Interface
- Modern JavaFX UI
- CSS Styling
- Custom Toast Notifications

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java 21 | Programming Language |
| JavaFX 21 | Desktop User Interface |
| MySQL | Database |
| JDBC | Database Connectivity |
| Maven | Dependency Management |
| Jakarta Mail | Email Notifications |
| Dotenv | Environment Variables |
| CSS | User Interface Styling |
| IntelliJ IDEA | Development Environment |

---

# 📁 Project Structure

```
EstateFlow
│
├── src
│   └── main
│       ├── java
│       │   ├── BeanClasses
│       │   ├── Controller
│       │   ├── Util
│       │   ├── com.example.estateflow
│       │   └── module-info.java
│       │
│       └── resources
│           ├── css
│           ├── view
│           └── com.example.estateflow
│
├── pom.xml
├── .gitignore
└── README.md
```

---

## 🗄 Database

EstateFlow uses a relational MySQL database consisting of four interconnected tables.

- Users
- Customers
- Properties
- Deals

Foreign key constraints maintain referential integrity and ensure consistency across customer, property, and transaction records.

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/malikmittal0802/EstateFlow.git
```

---

## Configure Database

Create the required MySQL database and tables.

Update the database configuration inside:

```java
Util/Database_Connection.java
```

---

## Configure Environment Variables

Create a `.env` file in the project root.

```env
DB_HOST=localhost
DB_PORT=3306
DB_USER=your_username
DB_PASSWORD=your_password

EMAIL_USERNAME=your_email@gmail.com
EMAIL_APP_PASSWORD=your_app_password
```

> The `.env` file is ignored by Git to keep sensitive information secure.

---

## Run Application

```bash
mvn clean javafx:run
```

Or simply open the project in IntelliJ IDEA and run the application.

---

# 📷 Screenshots

Screenshots of the application will be added soon.

---

# 🔮 Future Enhancements

Future versions of EstateFlow may include:

- PDF Agreement Generation
- Excel Report Export
- Multi-user Support
- Cloud Image Storage
- Appointment Scheduling
- WhatsApp Notifications
- Advanced Property Search


---

## 📄 License

This project is intended for educational and portfolio purposes.

---

# 👨‍💻 Developer

**Malik Mittal**

Computer Engineering Student
Thapar Institute of Engineering and Technology

Passionate about Java, AI/ML, and Full-Stack Development.

---

## ⭐ If you found this project useful, consider giving it a star.
