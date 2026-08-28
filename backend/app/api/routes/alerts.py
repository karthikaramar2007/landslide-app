from fastapi import APIRouter,Query
from app.services.alert_service import *
from app.schemas.alert import AlertStatusUpdate
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,severity:str|None=None,status:str|None=None,limit:int=Query(100, ge=1, le=300),offset:int=Query(0, ge=0)): return {"success":True,**list_alerts(state,district,severity,status,limit,offset)}
@router.get("/{alert_id}")
def one(alert_id:str): return {"success":True,"data":get_alert(alert_id)}
@router.patch("/{alert_id}/status")
def status(alert_id:str,payload:AlertStatusUpdate): return {"success":True,"data":update_status(alert_id,payload.status)}
@router.patch("/{alert_id}/acknowledge")
def ack(alert_id:str): return {"success":True,"data":update_status(alert_id,"ACKNOWLEDGED")}
@router.patch("/{alert_id}/resolve")
def resolve(alert_id:str): return {"success":True,"data":update_status(alert_id,"RESOLVED")}
