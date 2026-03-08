import { useState } from 'react'
import axios from 'axios'
import CropForm from './components/CropForm'
import RecommendationDisplay from './components/RecommendationDisplay'
import './App.css'

function App() {
  const [recommendation, setRecommendation] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState(null)

  const getRecommendation = async (formData) => {
    setLoading(true)
    setError(null)
    
    try {
      const response = await axios.post('http://localhost:8080/api/recommend', formData)
      setRecommendation(response.data)
    } catch (err) {
      setError('Failed to get recommendation. Please try again.')
      console.error(err)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-gradient-to-br from-green-100 to-blue-200">
      <header className="bg-green-700 text-white py-6 shadow-lg">
        <div className="container mx-auto px-4 text-center">
          <h1 className="text-4xl font-bold mb-2">AI-Based Crop Recommendation System</h1>
          <p className="text-lg opacity-90">Smart Farming Solutions for Modern Farmers</p>
        </div>
      </header>

      <main className="container mx-auto px-4 py-8">
        <div className="max-w-4xl mx-auto">
          <CropForm onSubmit={getRecommendation} loading={loading} />
          
          {error && (
            <div className="mt-6 bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded relative">
              {error}
            </div>
          )}
          
          {recommendation && !loading && (
            <RecommendationDisplay recommendation={recommendation} />
          )}
        </div>
      </main>

      <footer className="bg-gray-800 text-white py-4 mt-12">
        <div className="container mx-auto text-center">
          <p>&copy; 2026 AI Crop Recommendation System. All rights reserved.</p>
        </div>
      </footer>
    </div>
  )
}

export default App
