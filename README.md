# Advanced Product Management System

A comprehensive web-based product inventory management system with multi-user support and secure Spring Security authentication.

## 🚀 Features

- **Multi-User Authentication** - User registration and login with BCrypt password encryption
- **Product Management** - Full CRUD operations (Create, Read, Update, Delete)
- **Image Upload** - File upload with size validation (1MB limit)
- **User-Specific Data** - Each user can only manage their own products
- **Responsive UI** - Beautiful interface with purple gradient background
- **Spring Security** - Robust authentication and authorization
- **Database Integration** - MySQL with JPA/Hibernate

## 🛠️ Technology Stack

- **Backend**: Spring Boot, Java 17, Spring Security, JPA/Hibernate
- **Frontend**: JSP, HTML5, CSS3, JavaScript
- **Database**: MySQL
- **Build Tool**: Maven
- **Version Control**: Git

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- IDE (Eclipse, IntelliJ, VS Code)

## 🗄️ Database Setup

1. **Create Database:**
   ```sql
   CREATE DATABASE product_management;
   ```

2. **Create Users Table:**
   ```sql
   CREATE TABLE users (
       id BIGINT AUTO_INCREMENT PRIMARY KEY,
       username VARCHAR(50) UNIQUE NOT NULL,
       email VARCHAR(100) UNIQUE NOT NULL,
       password VARCHAR(255) NOT NULL,
       role VARCHAR(20) DEFAULT 'USER'
   );
   ```

3. **Create Products Table:**
   ```sql
   CREATE TABLE stock_products (
       id BIGINT AUTO_INCREMENT PRIMARY KEY,
       title VARCHAR(255) NOT NULL,
       quantity INT NOT NULL,
       size VARCHAR(50),
       image_path VARCHAR(255),
       user_id BIGINT NOT NULL,
       FOREIGN KEY (user_id) REFERENCES users(id)
   );
   ```

## ⚙️ Configuration

### Application Properties (src/main/resources/application.properties)

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/product_management
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Server Configuration
server.port=8080

# File Upload Configuration
spring.servlet.multipart.max-file-size=1MB
spring.servlet.multipart.max-request-size=1MB

# JSP Configuration
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

## 🚀 Running the Application

### Method 1: Using Maven
```bash
mvn clean install
mvn spring-boot:run
```

### Method 2: Using IDE
- Import as Maven project
- Run `AdvJavaTask3Application.java` as Java Application

### Access the Application
- **URL**: http://localhost:8080
- **Login**: Use registered credentials
- **Register**: http://localhost:8080/register

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── Controller/          # REST Controllers
│   │   ├── Service/            # Business Logic
│   │   ├── Model/              # JPA Entities
│   │   ├── Repository/         # Data Access Layer
│   │   └── Config/            # Spring Security Config
│   └── webapp/
│       ├── WEB-INF/views/       # JSP Pages
│       └── css/               # Stylesheets
└── test/                     # Unit Tests
```

## 🔐 Security Configuration

### Spring Security Features:
- **Form-based Authentication** at `/login`
- **Password Encoding** with BCrypt
- **Session Management** 
- **CSRF Protection** (disabled for simplicity)
- **URL Protection** - authenticated users only
- **Logout** functionality at `/logout`

### Default Login Credentials:
- **Username**: Check your database users table
- **Password**: Use registered user credentials

## 🌐 Deployment

### GitHub Setup & Clone on Another Machine

1. **Push to GitHub:**
   ```bash
   git init
   git add .
   git commit -m "Spring Boot product management system"
   git branch -M main
   git remote add origin https://github.com/yourusername/Adv_Java_Task3.git
   git push -u origin main
   ```

2. **Clone on Another Laptop:**
   ```bash
   git clone https://github.com/yourusername/Adv_Java_Task3.git
   cd Adv_Java_Task3
   ```

3. **Setup Environment:**
   - Install Java 17 and Maven
   - Install MySQL and create database
   - Update `application.properties` with new database credentials

4. **Run Application:**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

### Production Deployment Options:
- **Railway**: Full-stack deployment with database
- **Heroku**: Platform-as-a-Service deployment
- **AWS EC2**: Cloud server deployment
- **DigitalOcean**: Cloud hosting solution

## 📱 API Endpoints

### Authentication:
- `GET /` - Login page
- `GET /login` - Login form
- `POST /login` - Login processing (Spring Security)
- `GET /register` - Registration page
- `POST /register` - User registration
- `GET /logout` - Logout (Spring Security)
- `GET /password-reset` - Password reset page

### Product Management:
- `GET /dashboard` - User's product list
- `POST /product/add` - Add new product
- `GET /product/edit/{id}` - Edit product form
- `POST /product/update` - Update product
- `GET /product/delete/{id}` - Delete product

## 🧪 Testing

### Run Unit Tests:
```bash
mvn test
```

### Test Coverage:
- **UserService Tests** - User registration and authentication
- **ProductService Tests** - Product CRUD operations
- **Controller Tests** - Web layer testing
- **Security Tests** - Authentication and authorization

## 🔧 Troubleshooting

### Common Issues:

1. **Database Connection Error:**
   - Check MySQL service is running
   - Verify database credentials in `application.properties`
   - Ensure database exists

2. **Login Issues:**
   - Verify BCrypt password encoding in database
   - Check `CustomUserDetailsService` configuration
   - Ensure Spring Security is properly configured

3. **File Upload Issues:**
   - Check `uploads/` folder permissions
   - Verify file size limits (1MB)
   - Ensure disk space is available

4. **JSP Rendering Issues:**
   - Check JSP dependencies in `pom.xml`
   - Verify view resolver configuration
   - Ensure JSP files are in correct location

## 📝 Important Notes

- **Password Storage**: All passwords are BCrypt-encoded
- **User Isolation**: Each user can only access their own products
- **File Upload**: Images stored in `uploads/` directory
- **Session Management**: Handled by Spring Security
- **Database Schema**: Auto-created by Hibernate (ddl-auto=update)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Author

- **Name**: [Your Name]
- **Email**: [Your Email]
- **Project**: Advanced Product Management System
- **Duration**: January 2024 - February 2024
