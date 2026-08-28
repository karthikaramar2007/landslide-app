from fastapi import APIRouter,Query
from app.services.infrastructure_service import list_infrastructure
router=APIRouter()
@router.get("")
def all(state:str|None=None,district:str|None=None,infrastructure_type:str|None=None,vulnerability_level:str|None=None,limit:int=Query(100, ge=1, le=600),offset:int=Query(0, ge=0)): return {"success":True,**list_infrastructure(state,district,infrastructure_type,vulnerability_level,limit,offset)}
