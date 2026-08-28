def norm(v,a,b): return max(0,min(1,(float(v)-a)/(b-a))) if b>a else 0
def build_features(d):
    return {"rainfall_24h":norm(d.rainfall_24h_mm,0,200),"rainfall_72h":norm(d.rainfall_72h_mm,0,400),"soil_moisture":norm(d.soil_moisture,0,100),"slope":norm(d.slope_deg,0,60),"elevation":norm(d.elevation_m,0,3500),"road_exposure":1-norm(d.distance_to_road_km,0,10)}
