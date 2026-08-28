from fastapi import HTTPException
from app.core.supabase import supabase
def select_rows(table,filters=None,limit=100,offset=0,order_by=None):
    q=supabase.table(table).select("*",count="exact")
    for c,v in (filters or {}).items():
        if v not in (None,""): q=q.eq(c,v)
    if order_by: q=q.order(order_by,desc=True)
    r=q.range(offset,offset+limit-1).execute()
    return {"count":r.count or len(r.data or []),"data":r.data or []}
def get_one(table,column,value):
    r=supabase.table(table).select("*").eq(column,value).limit(1).execute()
    if not r.data: raise HTTPException(404,f"{table} record not found")
    return r.data[0]
def count_rows(table,filters=None):
    q=supabase.table(table).select("*",count="exact").limit(1)
    for c,v in (filters or {}).items():
        q=q.in_(c,v) if isinstance(v,list) else q.eq(c,v)
    return q.execute().count or 0
