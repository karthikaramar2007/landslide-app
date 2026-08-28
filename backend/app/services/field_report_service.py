from datetime import datetime,timezone
from app.core.supabase import supabase
from app.services.common import select_rows,get_one
def list_reports(state=None,district=None,status=None,limit=100,offset=0): return select_rows("field_reports",{"state":state,"district":district,"status":status},limit,offset,"created_at")
def get_report(i): return get_one("field_reports","report_id",i)
def create_report(p):
    p=p.copy(); p.setdefault("status","PENDING"); p.setdefault("created_at",datetime.now(timezone.utc).isoformat()); p.setdefault("updated_at",datetime.now(timezone.utc).isoformat())
    return supabase.table("field_reports").insert(p).execute().data or []
def update_status(i,status): return supabase.table("field_reports").update({"status":status,"updated_at":datetime.now(timezone.utc).isoformat()}).eq("report_id",i).execute().data or []
def verify(i,name,status,comments=None):
    p={"verification_id":f"VER-{int(datetime.now(timezone.utc).timestamp()*1000)}","report_id":i,"verifier_name":name,"status":status,"comments":comments,"verified_at":datetime.now(timezone.utc).isoformat(),"created_at":datetime.now(timezone.utc).isoformat()}
    v=supabase.table("verifications").insert(p).execute().data or []; update_status(i,status); return v
