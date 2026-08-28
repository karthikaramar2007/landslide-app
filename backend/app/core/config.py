import os
from dotenv import load_dotenv
load_dotenv()
class Settings:
    supabase_url=os.getenv("SUPABASE_URL","")
    supabase_key=os.getenv("SUPABASE_KEY","")
    weather_api_key=os.getenv("WEATHER_API_KEY","")
    weather_provider=os.getenv("WEATHER_PROVIDER","weatherapi")
    rainfall_table=os.getenv("RAINFALL_TABLE","district_rainfall")
    frontend_url=os.getenv("FRONTEND_URL","http://localhost:5173")
settings=Settings()
for name,value in [("SUPABASE_URL",settings.supabase_url),("SUPABASE_KEY",settings.supabase_key),("WEATHER_API_KEY",settings.weather_api_key)]:
    if not value: raise RuntimeError(f"{name} is missing in .env")
