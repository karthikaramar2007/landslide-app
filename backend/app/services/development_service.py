from app.services.common import select_rows,get_one
def list_development(state=None,district=None,local_body_type=None,limit=100,offset=0): return select_rows("local_development_directory",{"state":state,"district":district,"local_body_type":local_body_type},limit,offset)
def get_development(i): return get_one("local_development_directory","directory_id",i)
