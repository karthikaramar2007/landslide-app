from fastapi import APIRouter,Query
from app.services.risk_service import *
from app.schemas.risk import RiskPredictionRequest
from app.ai.predictor import predict
router=APIRouter()
@router.get("/zones")
def zone_route(state:str|None=None,district:str|None=None,risk_level:str|None=None,limit:int=Query(100, ge=1, le=500),offset:int=Query(0, ge=0)): return {"success":True,**zones(state,district,risk_level,limit,offset)}
@router.get("/predictions")
def prediction_route(state:str|None=None,district:str|None=None,risk_level:str|None=None,limit:int=Query(100, ge=1, le=1000),offset:int=Query(0, ge=0)): return {"success":True,**predictions(state,district,risk_level,limit,offset)}
@router.get("/predictions/{prediction_id}")
def one(prediction_id:str): return {"success":True,"data":prediction(prediction_id)}
@router.get("/factors/{prediction_id}")
def factor_route(prediction_id:str): return {"success":True,"data":factors(prediction_id)}
@router.post("/predict")
def predict_route(request:RiskPredictionRequest): return {"success":True,"data":predict(request)}
