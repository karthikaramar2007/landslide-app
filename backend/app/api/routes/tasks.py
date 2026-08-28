from fastapi import APIRouter
from pydantic import BaseModel
from typing import List

router = APIRouter()

class TaskDto(BaseModel):
    taskId: str
    priority: int
    title: str
    zoneId: str
    riskScore: int
    riskLevel: str
    reason: str
    distanceKm: float
    status: str

# Mock task data
MOCK_TASKS = [
    TaskDto(
        taskId="TSK-001",
        priority=1,
        title="Verify ground crack",
        zoneId="Z-101",
        riskScore=89,
        riskLevel="HIGH",
        reason="High AI prediction",
        distanceKm=2.5,
        status="PENDING"
    )
]

@router.get("/", response_model=List[TaskDto])
async def get_tasks():
    return MOCK_TASKS

class TaskStatusUpdate(BaseModel):
    status: str

@router.patch("/{task_id}/status")
async def update_task_status(task_id: str, update: TaskStatusUpdate):
    for task in MOCK_TASKS:
        if task.taskId == task_id:
            task.status = update.status
            return {"success": True, "message": "Task updated"}
    return {"success": False, "message": "Task not found"}
