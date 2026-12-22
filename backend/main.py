import os
import httpx
from datetime import date
from fastapi import FastAPI, HTTPException
from dotenv import load_dotenv

load_dotenv(os.path.join(os.path.dirname(__file__), ".env"))

API_KEY = os.getenv("API_FOOTBALL_KEY")
API_URL = "https://v3.football.api-sports.io"

app = FastAPI(title="FOOTBET PRO API")


@app.get("/health")
def health():
    return {"status": "ok", "service": "FOOTBET PRO"}


@app.get("/fixtures")
def fixtures(match_date: date):
    if not API_KEY:
        raise HTTPException(
            status_code=500,
            detail="API_FOOTBALL_KEY is not configured"
        )

    try:
        with httpx.Client(timeout=30) as client:
            response = client.get(
                f"{API_URL}/fixtures",
                headers={"x-apisports-key": API_KEY},
                params={"date": match_date.isoformat()}
            )
            response.raise_for_status()
            data = response.json()

        return {
            "date": match_date.isoformat(),
            "results": data.get("results", 0),
            "matches": data.get("response", [])
        }

    except httpx.HTTPStatusError as error:
        raise HTTPException(
            status_code=502,
            detail=f"API-Football HTTP {error.response.status_code}"
        )
    except httpx.RequestError as error:
        raise HTTPException(
            status_code=502,
            detail=f"API-Football connection error: {str(error)}"
        )