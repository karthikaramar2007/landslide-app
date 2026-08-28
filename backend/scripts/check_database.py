from app.core.config import settings
from app.core.supabase import supabase
tables=["historical_landslides",settings.rainfall_table,"disasters","terrain","infrastructure","local_development_directory","risk_zones","risk_predictions","risk_factors","alerts","alert_deliveries","field_reports","verifications"]
for t in tables:
    try:
        r=supabase.table(t).select("*",count="exact").limit(1).execute()
        print(f"{t:35} {r.count or 0}")
    except Exception as e: print(f"{t:35} ERROR {e}")
