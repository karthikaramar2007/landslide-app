from fastapi import APIRouter,Query
from app.services.terrain_service import list_terrain
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,limit:int=Query(100, ge=1, le=3000),offset:int=Query(0, ge=0)): return {"success":True,**list_terrain(state,district,limit,offset)}
