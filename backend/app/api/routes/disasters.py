from fastapi import APIRouter,Query
from app.services.disaster_service import *
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,disaster_type:str|None=None,severity:str|None=None,limit:int=Query(100, ge=1, le=500),offset:int=Query(0, ge=0)): return {"success":True,**list_disasters(state,district,disaster_type,severity,limit,offset)}
@router.get("/{disaster_id}")
def one(disaster_id:str): return {"success":True,"data":get_disaster(disaster_id)}
