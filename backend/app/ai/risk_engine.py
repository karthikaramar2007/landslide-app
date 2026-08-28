def level(s):
    return "CRITICAL" if s>=90 else "HIGH" if s>=75 else "MODERATE" if s>=50 else "LOW"
def calculate(f):
    w={"rainfall_24h":.30,"rainfall_72h":.15,"soil_moisture":.15,"slope":.25,"elevation":.05,"road_exposure":.10}
    c={k:round(f[k]*w[k]*100,2) for k in w}; s=round(sum(c.values()),2)
    return s,level(s),c
