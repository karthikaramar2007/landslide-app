# Landslide Alert AI Backend
FastAPI + Supabase + WeatherAPI backend.

Install:
python -m venv venv
venv\Scripts\activate
pip install -r requirements.txt

Configure .env, then:
uvicorn app.main:app --reload

Swagger: http://127.0.0.1:8000/docs
Health: http://127.0.0.1:8000/health

Important: keep server-side Supabase credentials and weather credentials in .env only.
