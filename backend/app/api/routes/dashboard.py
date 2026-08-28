from fastapi import APIRouter
from app.services.dashboard_service import get_summary
router=APIRouter()
@router.get("/summary")
def summary(): return {"success":True,"data":get_summary()}
