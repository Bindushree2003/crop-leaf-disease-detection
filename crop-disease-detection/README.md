# Crop Leaf Disease Detection System

A Spring Boot web application that helps farmers identify crop diseases by analyzing leaf images. Upload a leaf image and get instant disease diagnosis with treatment recommendations.

## Features

- Upload leaf images for disease analysis
- Detect common crop diseases (Bacterial Blight, Leaf Rust, Early Blight, etc.)
- Get treatment recommendations for detected diseases
- View analysis history
- Browse disease database
- Search and filter diseases by crop type

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.2, Spring MVC
- **Database:** MySQL, Spring Data JPA
- **Frontend:** HTML, CSS, Bootstrap 5, Thymeleaf
- **Build Tool:** Maven

## Project Structure

```
src/main/java/com/crophealth/
├── CropDiseaseApplication.java       # Main application class
├── controller/
│   ├── HomeController.java           # Home page controller
│   └── DiseaseController.java        # Disease & analysis controller
├── model/
│   ├── Disease.java                  # Disease entity
│   └── AnalysisRecord.java           # Analysis history entity
├── repository/
│   ├── DiseaseRepository.java        # Disease database operations
│   └── AnalysisRepository.java       # Analysis history operations
└── service/
    └── DiseaseService.java           # Business logic

src/main/resources/
├── templates/                        # Thymeleaf HTML templates
│   ├── index.html
│   ├── analyze.html
│   ├── result.html
│   ├── diseases.html
│   ├── disease-details.html
│   └── history.html
├── application.properties            # Configuration
└── data.sql                          # Initial data
```

## Database Schema

```sql
CREATE TABLE diseases (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    crop_type VARCHAR(50),
    symptoms TEXT,
    treatment TEXT,
    prevention TEXT
);

CREATE TABLE analysis_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    image_name VARCHAR(255),
    detected_disease VARCHAR(100),
    confidence_score DOUBLE,
    analysis_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## How to Run

### Prerequisites
- Java 17 or higher
- MySQL 8.0
- Maven 3.8+

### Step 1: Setup MySQL Database

```sql
CREATE DATABASE crop_disease_db;
```

### Step 2: Configure Database

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/crop_disease_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### Step 3: Run the Application

```bash
# Clone the repository
git clone https://github.com/Bindushree2003/crop-disease-detection.git
cd crop-disease-detection

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Step 4: Access the Application

Open your browser and visit: `http://localhost:8080`

## Application Pages

| Page | URL | Description |
|------|-----|-------------|
| Home | `/` | Dashboard with statistics |
| Analyze | `/analyze` | Upload leaf image |
| Result | `/result` | Disease detection result |
| Diseases | `/diseases` | Browse all diseases |
| History | `/history` | View analysis history |

## Screenshots

### Home Page
- Statistics cards showing total diseases and analyses
- Quick access to analyze feature
- How it works section

### Analyze Page
- Drag and drop image upload
- Image preview before analysis
- Tips for best results

### Result Page
- Detected disease name
- Confidence score
- Color analysis chart
- Treatment recommendations

## How Disease Detection Works

1. **Image Upload**: User uploads a leaf image
2. **Color Analysis**: System extracts color features (green, brown, yellow, red percentages)
3. **Pattern Matching**: Features are compared against disease patterns
4. **Classification**: Disease is identified based on color distribution
5. **Result**: Disease name, confidence score, and treatment are displayed

## Author

**Bindushree G**  
B.E. Computer Science Engineering  
Jnanavikas Institute of Technology, Bengaluru

- Email: bindushreegowda525@gmail.com
- LinkedIn: [linkedin.com/in/bindushree-g-a03ba3259](https://linkedin.com/in/bindushree-g-a03ba3259)
- GitHub: [github.com/Bindushree2003](https://github.com/Bindushree2003)

## License

This project is for educational purposes.
