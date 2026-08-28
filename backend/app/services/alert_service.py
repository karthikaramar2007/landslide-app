from datetime import datetime,timezone
from app.core.supabase import supabase
from app.services.common import select_rows,get_one
def list_alerts(state=None,district=None,severity=None,status=None,limit=100,offset=0): return select_rows("alerts",{"state":state,"district":district,"severity":severity,"status":status},limit,offset,"created_at")
def get_alert(i): return get_one("alerts","alert_id",i)
def update_status(i,status):
    p={"status":status}
    if status=="ACKNOWLEDGED":p["acknowledged_at"]=datetime.now(timezone.utc).isoformat()
    if status=="RESOLVED":p["resolved_at"]=datetime.now(timezone.utc).isoformat()
    return supabase.table("alerts").update(p).eq("alert_id",i).execute().data or []
