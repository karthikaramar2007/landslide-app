from fastapi import APIRouter,Query
from app.services.landslide_service import *
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,limit:int=Query(100, ge=1, le=2000),offset:int=Query(0, ge=0)): return {"success":True,**list_landslides(state,district,limit,offset)}
@router.get("/{inventory_id}")
def one(inventory_id:str): return {"success":True,"data":get_landslide(inventory_id)}
