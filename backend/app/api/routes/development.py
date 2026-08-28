from fastapi import APIRouter,Query
from app.services.development_service import *
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,local_body_type:str|None=None,limit:int=Query(100, ge=1, le=400),offset:int=Query(0, ge=0)): return {"success":True,**list_development(state,district,local_body_type,limit,offset)}
@router.get("/{directory_id}")
def one(directory_id:str): return {"success":True,"data":get_development(directory_id)}
