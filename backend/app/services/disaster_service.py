from app.services.common import select_rows,get_one
def list_disasters(state=None,district=None,disaster_type=None,severity=None,limit=100,offset=0): return select_rows("disasters",{"state":state,"district":district,"disaster_type":disaster_type,"severity":severity},limit,offset,"event_date")
def get_disaster(i): return get_one("disasters","disaster_id",i)
