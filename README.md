# AI-Based Crop Recommendation System

A comprehensive full-stack application that provides intelligent crop recommendations to farmers based on various environmental and geographical factors.

## 🌾 Features

- **AI-Powered Recommendations**: Advanced algorithm analyzes multiple factors to suggest the best crops
- **React Frontend**: Modern, responsive UI with Tailwind CSS
- **Java Spring Boot Backend**: Robust REST API with MongoDB integration
- **Real-time Analysis**: Instant crop recommendations based on:
  - Temperature
  - Humidity
  - Rainfall
  - Soil Type
  - Location
  - Season

## 📋 Prerequisites

Before running this application, ensure you have:

1. **Node.js** (v16 or higher)
2. **Java JDK 17** or higher
3. **MongoDB** (v5 or higher)
4. **Maven** (for backend dependencies)

## 🚀 Installation & Setup

### 1. MongoDB Setup

Install and start MongoDB:

```bash
# Windows (if MongoDB is installed as a service)
net start MongoDB

# Or run mongod manually
mongod --dbpath C:\data\db
```

### 2. Backend Setup (Java Spring Boot)

Navigate to the backend directory:

```bash
cd backend
```

The backend uses Maven for dependency management. The `pom.xml` file includes:
- Spring Boot Starter Web
- Spring Boot Data MongoDB
- Spring Boot Validation
- Lombok
- Spring Boot DevTools

Run the Spring Boot application:

```bash
# Using Maven wrapper (if available)
mvnw spring-boot:run

# Or using system Maven
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**Default crops will be automatically initialized** in the database on first run.

### 3. Frontend Setup (React + Vite)

Open a new terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies (already done):

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend will start on `http://localhost:3000`

## 🎯 Usage

1. **Access the Application**: Open your browser and go to `http://localhost:3000`

2. **Enter Farming Conditions**:
   - Temperature (°C)
   - Humidity (%)
   - Rainfall (mm)
   - Soil Type (dropdown)
   - Location
   - Season (Kharif/Rabi/Zaid)

3. **Get Recommendation**: Click "Get Crop Recommendation" button

4. **View Results**: The application displays:
   - Recommended crop with confidence score
   - Expected yield per hectare
   - Growing period (days to harvest)
   - Market price (₹ per quintal)
   - Care instructions
   - Expert tips
   - Alternative crop options

## 🏗️ Architecture

### Frontend (React + Vite + Tailwind CSS)
- **Components**:
  - `App.jsx`: Main application component
  - `CropForm.jsx`: Input form for farming conditions
  - `RecommendationDisplay.jsx`: Results display component
- **State Management**: React Hooks (useState)
- **HTTP Client**: Axios for API calls
- **Styling**: Tailwind CSS for responsive design

### Backend (Java Spring Boot)
- **Layers**:
  - **Controller**: REST API endpoints
  - **Service**: Business logic and AI-based recommendation engine
  - **Repository**: Database operations
  - **Model**: Entity classes
  - **DTO**: Data Transfer Objects
- **AI Algorithm**: Rule-based scoring system that matches crop requirements with provided conditions

### Database (MongoDB)
- **Collections**:
  - `crops`: Stores crop information with optimal conditions
  - `recommendations`: Stores historical recommendations

## 🔧 Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/crop_recommendation_db
server.port=8080
```

### Frontend Configuration

Edit `frontend/vite.config.js` for proxy settings:

```javascript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true,
    }
  }
}
```

## 📊 Default Crops

The system comes pre-loaded with these crops:
- Rice
- Wheat
- Maize
- Cotton
- Soybean
- Sugarcane
- Groundnut
- Pulses

## 🛠️ Development

### Adding New Crops

You can add new crops via MongoDB Compass or programmatically:

```java
Crop crop = new Crop();
crop.setName("Your Crop");
crop.setOptimalTemperature(25.0);
crop.setOptimalHumidity(65.0);
crop.setOptimalRainfall(100.0);
crop.setSuitableSoilType("loamy");
crop.setSeason("kharif");
crop.setYieldEstimate("X tons/ha");
crop.setGrowingPeriod(90);
crop.setMarketPrice(2000.0);
crop.setLocation("Region");
cropRepository.save(crop);
```

### Customizing the AI Algorithm

Modify the `calculateCropScore()` method in `RecommendationService.java` to adjust the recommendation weights.

## 🐛 Troubleshooting

### Backend Issues

**MongoDB Connection Error:**
```
Ensure MongoDB is running: net start MongoDB
Check connection string in application.properties
```

**Port 8080 already in use:**
```
Change server.port in application.properties
```

### Frontend Issues

**API Connection Failed:**
```
Ensure backend is running on port 8080
Check CORS configuration in CorsConfig.java
```

## 📝 API Endpoints

### POST /api/recommend
Get crop recommendation based on input conditions.

**Request Body:**
```json
{
  "temperature": 25.5,
  "humidity": 65.0,
  "rainfall": 120.5,
  "soilType": "loamy",
  "location": "Punjab",
  "season": "kharif"
}
```

**Response:**
```json
{
  "crop": "Rice",
  "confidence": 85.5,
  "yieldEstimate": "4-5 tons/ha",
  "growingPeriod": 120,
  "marketPrice": 2000.0,
  "careInstructions": [...],
  "additionalTips": "...",
  "alternatives": [...]
}
```

### GET /api/health
Health check endpoint.

## 🔮 Future Enhancements

- Machine Learning model integration (TensorFlow/PyTorch)
- Weather API integration for real-time data
- Image-based pest detection
- Multi-language support
- Mobile app version
- Farmer community features
- Market price trends
- Soil health card integration

## 📄 License

This project is open-source and available for educational purposes.

## 👥 Support

For issues or questions, please create an issue in the repository.

---

**Happy Farming! 🌾**
