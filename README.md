# API Testing Automation Framework

A comprehensive API testing framework using REST Assured, TestNG, and Postman collections for demonstrating professional API testing capabilities.

## 🚀 Features

- **REST Assured Integration**: Complete API testing with Java and REST Assured
- **TestNG Framework**: Advanced test execution and reporting
- **Postman Collections**: Ready-to-use API test collections
- **Data-Driven Testing**: CSV and JSON data sources
- **Comprehensive Reporting**: Allure and ExtentReports integration
- **CI/CD Ready**: GitHub Actions workflow included
- **Multiple API Types**: REST, GraphQL, and SOAP testing examples

## 🛠️ Technologies Used

- Java 11+
- REST Assured 5.3.0
- TestNG 7.7.0
- Maven 3.8+
- Allure Reporting
- Jackson for JSON processing
- Postman Collections

## 📁 Project Structure

```
api-testing-automation/
├── src/
│   ├── main/java/
│   │   ├── api/
│   │   │   ├── clients/          # API client classes
│   │   │   ├── models/           # Data models
│   │   │   └── utils/            # Utility classes
│   │   └── config/
│   │       └── TestConfig.java   # Configuration management
│   └── test/java/
│       ├── tests/
│       │   ├── rest/             # REST API tests
│       │   ├── graphql/          # GraphQL tests
│       │   └── soap/             # SOAP tests
│       ├── data/                 # Test data files
│       └── listeners/            # TestNG listeners
├── postman/
│   ├── collections/              # Postman collections
│   └── environments/             # Environment files
├── reports/                      # Test reports
├── pom.xml                       # Maven configuration
└── README.md
```

## 🚀 Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd api-testing-automation
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Run tests**
   ```bash
   mvn test
   ```

4. **Generate reports**
   ```bash
   mvn allure:serve
   ```

## 📊 Test Coverage

- **Authentication APIs**: Login, logout, token validation
- **CRUD Operations**: Create, Read, Update, Delete operations
- **Data Validation**: Schema validation, data type checking
- **Error Handling**: 4xx and 5xx error scenarios
- **Performance Testing**: Response time validation
- **Security Testing**: Authentication and authorization

## 🔧 Configuration

Update `src/main/resources/config.properties` for environment-specific settings:

```properties
# API Base URLs
api.base.url=https://jsonplaceholder.typicode.com
api.auth.url=https://reqres.in/api

# Test Data
test.data.path=src/test/resources/data/
report.path=reports/
```

## 📈 Reports

- **Allure Reports**: Detailed test execution reports
- **ExtentReports**: HTML reports with screenshots
- **TestNG Reports**: Standard TestNG reporting

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 👨‍💻 Author

**Mahad Siddiqui** - Senior Test Automation Engineer
- GitHub: [@Mahad28](https://github.com/Mahad28)
- Upwork: [Profile](https://www.upwork.com/freelancers/~0184717814212a8366)
- Email: mahadsiddiqui@gmail.com
