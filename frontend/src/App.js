import React, { useEffect, useState } from 'react';
import axios from 'axios';

function App() {

  const [meals, setMeals] = useState([]);

  const search = async (name) => {
    const response = await axios.get(
      `http://localhost:8080/api/meals/search/${name}`
    );

    setMeals(response.data.meals || []);
  };

  const randomMeal = async () => {
    const response = await axios.get(
      'http://localhost:8080/api/meals/random'
    );

    setMeals(response.data.meals || []);
  };

  useEffect(() => {
    search('chicken');
  }, []);

  return (
    <div style={{padding:'20px'}}>
      <h1>TheMealDB Explorer</h1>

      <button onClick={() => search('paneer')}>
        Search Paneer
      </button>

      <button onClick={randomMeal} style={{marginLeft:'10px'}}>
        Random Meal
      </button>

      <div style={{display:'grid',gridTemplateColumns:'repeat(auto-fit,minmax(250px,1fr))',gap:'20px',marginTop:'20px'}}>
        {meals.map((meal) => (
          <div key={meal.idMeal} style={{border:'1px solid #ddd',padding:'10px'}}>
            <img src={meal.strMealThumb} alt={meal.strMeal} width="100%" />
            <h3>{meal.strMeal}</h3>
          </div>
        ))}
      </div>
    </div>
  );
}

export default App;