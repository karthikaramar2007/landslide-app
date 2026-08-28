from app.core.config import settings
from app.core.supabase import supabase
def list_rainfall(state=None,district=None,start_date=None,end_date=None,limit=365,offset=0):
    q=supabase.table(settings.rainfall_table).select("*",count="exact")
    for c,v in [("state",state),("district",district)]: 
        if v:q=q.eq(c,v)
    if start_date:q=q.gte("observation_date",start_date)
    if end_date:q=q.lte("observation_date",end_date)
    r=q.order("observation_date",desc=True).range(offset,offset+limit-1).execute()
    return {"count":r.count or len(r.data or []),"data":r.data or []}
def latest(district):
    r=supabase.table(settings.rainfall_table).select("*").eq("district",district).order("observation_date",desc=True).limit(1).execute()
    return r.data[0] if r.data else None
