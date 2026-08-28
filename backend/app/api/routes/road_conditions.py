from fastapi import APIRouter
from pydantic import BaseModel

router = APIRouter()

class RoadConditionDto(BaseModel):
    roadId: str
    name: str
    status: str
    latitude: float
    longitude: float
    description: str
    timestamp: int

@router.post("")
async def update_road_condition(condition: RoadConditionDto):
    return {"success": True, "message": "Road condition updated"}
