from app.services.common import select_rows,get_one
def list_landslides(state=None,district=None,limit=100,offset=0): return select_rows("historical_landslides",{"state":state,"district":district},limit,offset,"event_date")
def get_landslide(i): return get_one("historical_landslides","inventory_id",i)
