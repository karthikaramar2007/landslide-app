from pydantic import BaseModel,Field
class RiskPredictionRequest(BaseModel):
    state:str; district:str; latitude:float|None=None; longitude:float|None=None
    rainfall_24h_mm:float=Field(ge=0); rainfall_72h_mm:float=Field(ge=0)
    soil_moisture:float=Field(ge=0,le=100); elevation_m:float=Field(ge=0)
    slope_deg:float=Field(ge=0,le=90); distance_to_road_km:float=Field(ge=0)
