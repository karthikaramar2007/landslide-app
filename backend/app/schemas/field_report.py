from pydantic import BaseModel
class FieldReportCreate(BaseModel):
    report_id:str; state:str; district:str; latitude:float|None=None; longitude:float|None=None
    incident_type:str; description:str|None=None; image_url:str|None=None; video_url:str|None=None
    reporter_name:str|None=None; reporter_phone:str|None=None; status:str="PENDING"
class FieldReportStatus(BaseModel): status:str
class VerificationCreate(BaseModel): verifier_name:str; status:str; comments:str|None=None
