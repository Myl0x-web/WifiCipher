from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="WifiCipher API", version="0.1.0")

class HealthResponse(BaseModel):
    status: str
    mode: str

@app.get("/health", response_model=HealthResponse)
def health() -> HealthResponse:
    """Basic service health check; does not inspect the local network."""
    return HealthResponse(status="ok", mode="demo")

@app.get("/api/v1/overview")
def overview() -> dict:
    """Empty demo overview until an owner-authorised agent is implemented."""
    return {
        "mode": "demo",
        "monitoring_enabled": False,
        "devices": [],
        "events": [],
        "message": "No network access or device control is enabled in this prototype."
    }
