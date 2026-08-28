from app.services.common import select_rows,get_one
from app.core.supabase import supabase
def zones(state=None,district=None,risk_level=None,limit=100,offset=0): return select_rows("risk_zones",{"state":state,"district":district,"risk_level":risk_level},limit,offset,"risk_score")
def predictions(state=None,district=None,risk_level=None,limit=100,offset=0): return select_rows("risk_predictions",{"state":state,"district":district,"risk_level":risk_level},limit,offset,"risk_score")
def prediction(i): return get_one("risk_predictions","prediction_id",i)
def factors(i): return supabase.table("risk_factors").select("*").eq("prediction_id",i).order("contribution",desc=True).execute().data or []
