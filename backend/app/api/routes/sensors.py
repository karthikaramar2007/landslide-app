from fastapi import APIRouter
from pydantic import BaseModel
from typing import List

router = APIRouter()

class SensorDto(BaseModel):
    sensorId: str
    name: str
    type: str
    status: str
    value: str
    latitude: float
    longitude: float
    batteryPercent: int
    signalStrength: str

MOCK_SENSORS = [
    SensorDto(
        sensorId="S-021",
        name="Tilt Sensor S-021",
        type="TILT",
        status="WARNING",
        value="INCREASING",
        latitude=11.6,
        longitude=76.1,
        batteryPercent=18,
        signalStrength="WEAK"
    )
]

@router.get("/nearby", response_model=List[SensorDto])
async def get_nearby_sensors(lat: float, lng: float):
    return MOCK_SENSORS
