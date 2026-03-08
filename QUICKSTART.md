# 🌾 AI-Based Crop Recommendation System - Quick Start Guide

## ✅ Application Successfully Created and Running!

Your complete full-stack AI-based crop recommendation system is now up and running with:
- **Frontend**: React + Vite + Tailwind CSS on `http://localhost:3000`
- **Backend**: Java Spring Boot on `http://localhost:8080`
- **Database**: MongoDB connected to `crop_recommendation_db`

---

## 🎯 How to Use the Application

### Step 1: Access the Application
Click the preview button above or open your browser to: `http://localhost:3000`

### Step 2: Enter Farming Conditions
Fill in the form with your local conditions:
- **Temperature** (°C) - e.g., 25.5
- **Humidity** (%) - e.g., 65.0
- **Rainfall** (mm) - e.g., 120.5
- **Soil Type** - Choose from dropdown (Loamy, Sandy, Clay, etc.)
- **Location** - e.g., Punjab, Maharashtra
- **Season** - Kharif/Rabi/Zaid

### Step 3: Get AI Recommendation
Click "Get Crop Recommendation" button to receive:
- ✅ **Recommended Crop** with confidence score
- 📊 **Expected Yield** per hectare
- ⏱️ **Growing Period** (days to harvest)
- 💰 **Market Price** (₹ per quintal)
- 📋 **Care Instructions**
- 💡 **Expert Tips**
- 🔄 **Alternative Crops** options

---

## 🏗️ Complete Project Structure

```
samsulpro/
├── frontend/                          # React Frontend
│   ├── src/
│   │   ├── components/
│   │   │   ├── CropForm.jsx          # Input form component
│   │   │   └── RecommendationDisplay.jsx  # Results display
│   │   ├── App.jsx                    # Main app component
│   │   ├── main.jsx                   # Entry point
│   │   └── index.css                  # Tailwind styles
│   ├── index.html
│   ├── vite.config.js
│   ├── tailwind.config.js
│   └── package.json
│
├── backend/                           # Java Spring Boot Backend
│   ├── src/main/java/com/croprecommendation/
│   │   ├── model/
│   │   │   ├── Recommendation.java
│   │   │   ├── CropRecommendationRequest.java
│   │   │   ├── CropRecommendationResult.java
│   │   │   ├── AlternativeCrop.java
│   │   │   └── Crop.java
│   │   ├── dto/
│   │   │   ├── RecommendationRequestDTO.java
│   │   │   ├── RecommendationResponseDTO.java
│   │   │   └── AlternativeCropDTO.java
│   │   ├── repository/
│   │   │   ├── CropRepository.java
│   │   │   └── RecommendationRepository.java
│   │   ├── service/
│   │   │   └── RecommendationService.java  # AI logic
│   │   ├── controller/
│   │   │   └── RecommendationController.java
│   │   ├── config/
│   │   │   └── CorsConfig.java
│   │   └── CropRecommendationApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
└── README.md                          # Detailed documentation
```

---

## 🔧 Technologies Used

### Frontend Stack
- **React 19** - Modern UI library
- **Vite 7** - Fast build tool and dev server
- **Tailwind CSS 4** - Utility-first CSS framework
- **Axios** - HTTP client for API calls

### Backend Stack
- **Java 17** - Programming language
- **Spring Boot 3.2** - Web framework
- **Maven** - Dependency management
- **MongoDB** - NoSQL database
- **Spring Data MongoDB** - Database integration
- **Lombok** - Code simplification

---

## 🤖 AI Algorithm Details

The recommendation engine uses a **rule-based scoring system** that evaluates crops based on:

1. **Temperature Matching (25% weight)**
   - Compares input temperature with crop's optimal temperature
   - Score decreases as difference increases

2. **Humidity Matching (20% weight)**
   - Matches humidity levels with crop requirements
   - Partial scoring for close matches

3. **Rainfall Matching (20% weight)**
   - Evaluates rainfall adequacy for the crop
   - Considers water availability needs

4. **Soil Type Matching (20% weight)**
   - Binary matching for soil compatibility
   - Full points for exact match, partial for others

5. **Season Matching (15% weight)**
   - Checks if crop grows in the specified season
   - Kharif/Rabi/Zaid compatibility

### Scoring Formula
```
Total Score = Temp_Score + Humidity_Score + Rainfall_Score + Soil_Score + Season_Score
Confidence = (Crop_Max_Score / Total_All_Crops_Scores) × 100
```

---

## 📊 Default Crops in Database

The system automatically initializes these crops:

| Crop | Optimal Temp | Optimal Humidity | Optimal Rainfall | Soil Type | Season | Yield | Growing Period | Market Price |
|------|-------------|------------------|------------------|-----------|--------|-------|----------------|--------------|
| Rice | 25°C | 70% | 150mm | Loamy | Kharif | 4-5 tons/ha | 120 days | ₹2000/q |
| Wheat | 22°C | 65% | 80mm | Clay | Rabi | 3-4 tons/ha | 90 days | ₹2200/q |
| Maize | 28°C | 60% | 100mm | Sandy | Kharif | 5-6 tons/ha | 100 days | ₹1800/q |
| Cotton | 30°C | 55% | 90mm | Black | Kharif | 8-10 q/ha | 150 days | ₹5500/q |
| Soybean | 27°C | 65% | 110mm | Loamy | Kharif | 2-3 tons/ha | 95 days | ₹3500/q |
| Sugarcane | 32°C | 75% | 120mm | Clay | Zaid | 80-100 t/ha | 365 days | ₹290/q |
| Groundnut | 28°C | 60% | 85mm | Sandy | Kharif | 2-3 tons/ha | 105 days | ₹4800/q |
| Pulses | 26°C | 55% | 70mm | Loamy | Rabi | 1-2 tons/ha | 85 days | ₹5000/q |

---

## 🔌 API Endpoints

### POST /api/recommend
Get crop recommendation based on environmental conditions.

**Request:**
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
  "careInstructions": [
    "Maintain 2-5 cm of water level in the field",
    "Apply nitrogen fertilizer in split doses",
    "Control weeds manually or with herbicides",
    "Monitor for blast disease and stem borers"
  ],
  "additionalTips": "Based on your location (Punjab), Rice is well-suited for kharif season...",
  "alternatives": [
    {
      "crop": "Maize",
      "confidence": 72.3
    },
    {
      "crop": "Soybean",
      "confidence": 68.5
    }
  ]
}
```

### GET /api/health
Health check endpoint.

**Response:** `"Crop Recommendation System is running!"`

---

## 🛠️ Development Commands

### Frontend (in `frontend/` directory)
```bash
# Install dependencies
npm install

# Run development server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

### Backend (in `backend/` directory)
```bash
# Compile project
mvn clean compile

# Run Spring Boot application
mvn spring-boot:run

# Package as JAR
mvn clean package
```

---

## 📝 Customization Guide

### Adding New Crops

You can add new crops via MongoDB Compass or through code:

**Option 1: MongoDB Compass**
1. Open MongoDB Compass
2. Connect to `mongodb://localhost:27017`
3. Navigate to `crop_recommendation_db` → `crops` collection
4. Insert document:
```json
{
  "name": "Your Crop",
  "optimalTemperature": 25.0,
  "optimalHumidity": 65.0,
  "optimalRainfall": 100.0,
  "suitableSoilType": "loamy",
  "season": "kharif",
  "yieldEstimate": "X tons/ha",
  "growingPeriod": 90,
  "marketPrice": 2000.0,
  "location": "Region Name"
}
```

**Option 2: Add via Code**
Create a REST endpoint or use the repository directly in `CropRepository.java`.

### Modifying AI Weights

Edit `RecommendationService.java`, method `calculateCropScore()`:

```java
// Current weights
Temperature: 25%  // Adjust the multiplier (25 - tempDiff * 2)
Humidity: 20%     // Adjust the multiplier (20 - humidityDiff * 0.5)
Rainfall: 20%     // Adjust the multiplier (20 - rainfallDiff * 0.3)
Soil Type: 20%    // Adjust points for match/mismatch
Season: 15%       // Adjust points for seasonal match
```

### Styling Changes

Modify `tailwind.config.js` for custom colors, fonts, and themes:

```javascript
module.exports = {
  theme: {
    extend: {
      colors: {
        'custom-green': '#10B981',
      }
    }
  }
}
```

---

## 🐛 Troubleshooting

### Backend Not Starting?

**Issue**: MongoDB connection error
```bash
# Solution: Start MongoDB service
net start MongoDB

# Or run mongod manually
mongod --dbpath C:\data\db
```

**Issue**: Port 8080 already in use
```bash
# Solution: Change port in application.properties
server.port=8081
```

### Frontend Not Loading?

**Issue**: Vite not found
```bash
# Solution: Reinstall dependencies
cd frontend
npm install
```

**Issue**: Cannot connect to backend
```bash
# Check CORS configuration in CorsConfig.java
# Ensure backend is running on port 8080
# Verify proxy settings in vite.config.js
```

### Database Issues?

**Issue**: Empty recommendations
```bash
# The system auto-initializes 8 default crops
# Check MongoDB connection in application.properties
# Verify CropRepository is injecting correctly
```

---

## 🚀 Future Enhancements

Consider adding these features:

1. **Machine Learning Integration**
   - Train ML models on historical crop data
   - Use TensorFlow or PyTorch for predictions
   - Implement classification algorithms

2. **Real-time Weather API**
   - Integrate OpenWeatherMap API
   - Auto-fill weather parameters
   - Provide real-time recommendations

3. **Image Recognition**
   - Upload field photos
   - Analyze soil health visually
   - Detect pests and diseases

4. **Multi-language Support**
   - i18n for regional languages
   - Hindi, Tamil, Telugu, etc.
   - Voice input/output

5. **Mobile App**
   - React Native version
   - Offline capabilities
   - GPS-based location detection

6. **Community Features**
   - Farmer forums
   - Expert consultations
   - Marketplace integration

7. **Analytics Dashboard**
   - Historical recommendations
   - Success rate tracking
   - Profit analysis

8. **Government Schemes**
   - Subsidy information
   - Scheme eligibility
   - Application links

---

## 📞 Support & Questions

For issues or questions:
1. Check the main README.md for detailed documentation
2. Review the code comments in service classes
3. Inspect MongoDB collections using Compass
4. Check Spring Boot logs for backend errors

---

## 🎉 Congratulations!

You now have a fully functional AI-based crop recommendation system with:
- ✅ Modern React frontend with beautiful UI
- ✅ Robust Java Spring Boot backend
- ✅ MongoDB database integration
- ✅ Intelligent recommendation algorithm
- ✅ Responsive design for all devices
- ✅ Real-time results display

**Happy Farming! 🌾🚜**

---

*Built with ❤️ for Farmers*
