from fastapi import APIRouter,Query
from app.services.weather_service import current_weather
router=APIRouter()
@router.get("/current")
async def current(location:str=Query(...,min_length=2)): return {"success":True,"data":await current_weather(location)}
