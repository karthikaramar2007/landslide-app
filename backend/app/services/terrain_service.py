from app.services.common import select_rows
def list_terrain(state=None,district=None,limit=100,offset=0): return select_rows("terrain",{"state":state,"district":district},limit,offset)
