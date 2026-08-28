from app.services.common import select_rows
def list_infrastructure(state=None,district=None,infrastructure_type=None,vulnerability_level=None,limit=100,offset=0): return select_rows("infrastructure",{"state":state,"district":district,"infrastructure_type":infrastructure_type,"vulnerability_level":vulnerability_level},limit,offset)
