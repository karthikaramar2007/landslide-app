from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from app.core.config import settings
from app.api.routes.dashboard import router as dashboard_router
from app.api.routes.landslides import router as landslides_router
from app.api.routes.rainfall import router as rainfall_router
from app.api.routes.disasters import router as disasters_router
from app.api.routes.terrain import router as terrain_router
from app.api.routes.infrastructure import router as infrastructure_router
from app.api.routes.development import router as development_router
from app.api.routes.risk import router as risk_router
from app.api.routes.alerts import router as alerts_router
from app.api.routes.field_reports import router as field_reports_router
from app.api.routes.weather import router as weather_router
from app.api.routes.auth import router as auth_router
from app.api.routes.tasks import router as tasks_router
from app.api.routes.upload import router as upload_router
from app.api.routes.sensors import router as sensors_router
from app.api.routes.road_conditions import router as road_conditions_router
from fastapi.staticfiles import StaticFiles
import os

app=FastAPI(title="Landslide Alert AI API",version="1.0.0")
os.makedirs("uploads", exist_ok=True)
app.mount("/uploads", StaticFiles(directory="uploads"), name="uploads")
app.add_middleware(CORSMiddleware,allow_origins=[settings.frontend_url,"http://localhost:3000","http://localhost:5173"],allow_credentials=True,allow_methods=["*"],allow_headers=["*"])
for router,prefix,tags in [
(dashboard_router,"/api/dashboard",["Dashboard"]),(landslides_router,"/api/landslides",["Landslides"]),
(rainfall_router,"/api/rainfall",["Rainfall"]),(disasters_router,"/api/disasters",["Disasters"]),
(terrain_router,"/api/terrain",["Terrain"]),(infrastructure_router,"/api/infrastructure",["Infrastructure"]),
(development_router,"/api/development",["Development"]),(risk_router,"/api/risk",["Risk"]),
(alerts_router,"/api/alerts",["Alerts"]),(field_reports_router,"/api/field-reports",["Field Reports"]),
(weather_router,"/api/weather",["Weather"]),(auth_router,"/api/auth",["Auth"]),(tasks_router,"/api/tasks",["Tasks"]),(upload_router,"/api/upload",["Upload"]),(sensors_router,"/api/sensors",["Sensors"]),(road_conditions_router,"/api/road-condition",["Road Conditions"])]:
    app.include_router(router,prefix=prefix,tags=tags)
@app.get("/")
def root(): return {"application":"Landslide Alert AI","status":"online","version":"1.0.0"}
@app.get("/health")
def health(): return {"status":"healthy"}
