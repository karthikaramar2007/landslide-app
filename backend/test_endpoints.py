import httpx
import asyncio

BASE_URL = "http://127.0.0.1:8000"

endpoints = [
    "/",
    "/health",
    "/api/dashboard/summary",
    "/api/landslides",
    "/api/rainfall",
    "/api/disasters",
    "/api/terrain",
    "/api/infrastructure",
    "/api/development",
    "/api/risk/zones",
    "/api/risk/predictions",
    "/api/alerts",
    "/api/field-reports",
    "/api/weather/current?location=Gangtok",
]

async def test_endpoints():
    async with httpx.AsyncClient() as client:
        for ep in endpoints:
            try:
                r = await client.get(f"{BASE_URL}{ep}")
                status = r.status_code
                print(f"{ep} -> {status}")
                if status != 200:
                    print(f"Error for {ep}: {r.text}")
            except Exception as e:
                print(f"{ep} -> FAILED: {str(e)}")

async def test_ai_predict():
    payload = {
        "state": "Sikkim",
        "district": "Gangtok",
        "latitude": 27.33,
        "longitude": 88.61,
        "rainfall_24h_mm": 145,
        "rainfall_72h_mm": 280,
        "soil_moisture": 82,
        "elevation_m": 1800,
        "slope_deg": 42,
        "distance_to_road_km": 1.2
    }
    try:
        async with httpx.AsyncClient() as client:
            r = await client.post(f"{BASE_URL}/api/risk/predict", json=payload)
            print(f"/api/risk/predict -> {r.status_code}")
            if r.status_code != 200:
                print(f"Error: {r.text}")
            else:
                print(r.json())
    except Exception as e:
        print(f"/api/risk/predict -> FAILED: {str(e)}")

if __name__ == "__main__":
    asyncio.run(test_endpoints())
    asyncio.run(test_ai_predict())
