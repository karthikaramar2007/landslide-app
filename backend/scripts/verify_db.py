import os
import sys

# Add the root directory to the python path
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from app.core.supabase import supabase

tables = [
    "historical_landslides",
    "historical_rainfall",
    "disasters",
    "terrain",
    "infrastructure",
    "local_development_directory",
    "risk_zones",
    "risk_predictions",
    "risk_factors",
    "alerts",
    "alert_deliveries",
    "field_reports",
    "verifications"
]

def verify_tables():
    print("Verifying Supabase Tables...")
    for table in tables:
        try:
            # We fetch 1 row with exact count to see if the table exists
            response = supabase.table(table).select("*", count="exact").limit(1).execute()
            count = response.count
            print(f"{table} -> EXISTS -> {count}")
        except Exception as e:
            # Usually raises an exception if the table doesn't exist
            print(f"{table} -> MISSING -> 0 (Error: {str(e)})")

if __name__ == "__main__":
    verify_tables()
