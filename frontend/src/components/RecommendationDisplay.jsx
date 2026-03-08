const RecommendationDisplay = ({ recommendation }) => {
  if (!recommendation) return null

  return (
    <div className="mt-6 bg-white rounded-lg shadow-xl p-8">
      <h2 className="text-3xl font-bold mb-6 text-green-700 text-center">
        🌾 Recommended Crop: {recommendation.crop}
      </h2>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {/* Confidence Score */}
        <div className="bg-gradient-to-br from-blue-50 to-blue-100 p-6 rounded-lg border-l-4 border-blue-500">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Confidence Score</h3>
          <p className="text-3xl font-bold text-blue-600">{recommendation.confidence}%</p>
          <div className="mt-2 bg-blue-200 rounded-full h-2">
            <div 
              className="bg-blue-500 h-2 rounded-full transition-all"
              style={{ width: `${recommendation.confidence}%` }}
            ></div>
          </div>
        </div>

        {/* Yield Estimate */}
        <div className="bg-gradient-to-br from-green-50 to-green-100 p-6 rounded-lg border-l-4 border-green-500">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Expected Yield</h3>
          <p className="text-2xl font-bold text-green-600">{recommendation.yieldEstimate}</p>
          <p className="text-sm text-gray-600 mt-1">per hectare</p>
        </div>

        {/* Growing Period */}
        <div className="bg-gradient-to-br from-yellow-50 to-yellow-100 p-6 rounded-lg border-l-4 border-yellow-500">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Growing Period</h3>
          <p className="text-2xl font-bold text-yellow-600">{recommendation.growingPeriod}</p>
          <p className="text-sm text-gray-600 mt-1">days to harvest</p>
        </div>

        {/* Market Price */}
        <div className="bg-gradient-to-br from-purple-50 to-purple-100 p-6 rounded-lg border-l-4 border-purple-500">
          <h3 className="text-lg font-semibold text-gray-700 mb-2">Market Price</h3>
          <p className="text-2xl font-bold text-purple-600">₹{recommendation.marketPrice}</p>
          <p className="text-sm text-gray-600 mt-1">per quintal (approx)</p>
        </div>
      </div>

      {/* Care Instructions */}
      <div className="mt-6 bg-gradient-to-br from-gray-50 to-gray-100 p-6 rounded-lg">
        <h3 className="text-xl font-semibold text-gray-700 mb-4">📋 Care Instructions</h3>
        <ul className="space-y-2">
          {recommendation.careInstructions.map((instruction, index) => (
            <li key={index} className="flex items-start">
              <span className="text-green-500 mr-2">✓</span>
              <span className="text-gray-700">{instruction}</span>
            </li>
          ))}
        </ul>
      </div>

      {/* Additional Tips */}
      <div className="mt-6 bg-gradient-to-br from-orange-50 to-orange-100 p-6 rounded-lg border-l-4 border-orange-500">
        <h3 className="text-xl font-semibold text-gray-700 mb-3">💡 Expert Tips</h3>
        <p className="text-gray-700 leading-relaxed">{recommendation.additionalTips}</p>
      </div>

      {/* Alternative Crops */}
      {recommendation.alternatives && recommendation.alternatives.length > 0 && (
        <div className="mt-6">
          <h3 className="text-xl font-semibold text-gray-700 mb-4">Alternative Crops</h3>
          <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-4">
            {recommendation.alternatives.map((alt, index) => (
              <div 
                key={index}
                className="bg-white border-2 border-gray-200 rounded-lg p-4 hover:border-green-400 transition-all cursor-pointer"
              >
                <h4 className="font-semibold text-lg text-gray-800">{alt.crop}</h4>
                <p className="text-sm text-gray-600 mt-1">Confidence: {alt.confidence}%</p>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  )
}

export default RecommendationDisplay
