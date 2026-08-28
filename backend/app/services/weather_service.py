import httpx
from fastapi import HTTPException
from app.core.config import settings
async def current_weather(location):
    if settings.weather_provider.lower()!="weatherapi": raise HTTPException(500,"Unsupported weather provider")
    try:
        async with httpx.AsyncClient(timeout=15) as client:
            r=await client.get("https://api.weatherapi.com/v1/current.json",params={"key":settings.weather_api_key,"q":location,"aqi":"no"})
        if r.status_code!=200: raise HTTPException(502,"Weather provider request failed")
        x=r.json()
        return {"location":{"name":x["location"]["name"],"region":x["location"]["region"],"country":x["location"]["country"],"latitude":x["location"]["lat"],"longitude":x["location"]["lon"]},"current":{"temperature_c":x["current"]["temp_c"],"humidity":x["current"]["humidity"],"wind_kph":x["current"]["wind_kph"],"precipitation_mm":x["current"]["precip_mm"],"condition":x["current"]["condition"]["text"],"pressure_mb":x["current"]["pressure_mb"],"last_updated":x["current"]["last_updated"]},"source":"WeatherAPI.com"}
    except httpx.RequestError: raise HTTPException(502,"Weather service unavailable")
