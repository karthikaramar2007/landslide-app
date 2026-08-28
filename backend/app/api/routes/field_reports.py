from fastapi import APIRouter,Query
from app.services.field_report_service import *
from app.schemas.field_report import *
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,status:str|None=None,limit:int=Query(100, ge=1, le=250),offset:int=Query(0, ge=0)): return {"success":True,**list_reports(state,district,status,limit,offset)}
@router.get("/{report_id}")
def one(report_id:str): return {"success":True,"data":get_report(report_id)}
@router.post("")
def create(payload:FieldReportCreate): return {"success":True,"data":create_report(payload.model_dump())}
@router.patch("/{report_id}/status")
def status(report_id:str,payload:FieldReportStatus): return {"success":True,"data":update_status(report_id,payload.status)}
@router.post("/{report_id}/verify")
def verify_route(report_id:str,payload:VerificationCreate): return {"success":True,"data":verify(report_id,payload.verifier_name,payload.status,payload.comments)}
