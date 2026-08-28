from fastapi import APIRouter,Query
from app.services.rainfall_service import *
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,start_date:str|None=None,end_date:str|None=None,limit:int=Query(365, ge=1, le=5000),offset:int=Query(0, ge=0)): return {"success":True,**list_rainfall(state,district,start_date,end_date,limit,offset)}
@router.get("/latest/{district}")
def latest_route(district:str): return {"success":True,"data":latest(district)}
