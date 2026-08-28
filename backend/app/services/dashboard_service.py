from app.core.config import settings
from app.services.common import count_rows
def get_summary():
    return {"total_landslides":count_rows("historical_landslides"),"total_rainfall_records":count_rows(settings.rainfall_table),"total_disasters":count_rows("disasters"),"total_risk_zones":count_rows("risk_zones"),"total_predictions":count_rows("risk_predictions"),"high_risk_predictions":count_rows("risk_predictions",{"risk_level":["HIGH","CRITICAL"]}),"critical_predictions":count_rows("risk_predictions",{"risk_level":"CRITICAL"}),"total_alerts":count_rows("alerts"),"active_alerts":count_rows("alerts",{"status":"ACTIVE"}),"total_field_reports":count_rows("field_reports"),"total_infrastructure":count_rows("infrastructure")}
