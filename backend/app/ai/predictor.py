from app.ai.feature_engineering import build_features
from app.ai.risk_engine import calculate
def predict(data):
    s,l,c=calculate(build_features(data))
    return {"risk_score":s,"risk_level":l,"confidence":round(min(98,max(70,78+abs(s-50)*.35)),2),"model_name":"LandslideRiskAI-Demo","model_version":"1.0.0","factors":[{"factor_name":k.upper(),"contribution":v,"impact":"HIGH" if v>=20 else "MEDIUM" if v>=10 else "LOW"} for k,v in sorted(c.items(),key=lambda x:x[1],reverse=True)],"explanation":"Demonstration risk engine based on rainfall, slope, soil moisture, elevation and road exposure; not a scientifically validated forecast."}
