from fastapi import APIRouter, HTTPException
from pydantic import BaseModel
from typing import Optional

router = APIRouter()

class LoginRequest(BaseModel):
    email: str
    password: str
    role: str

class LoginResponse(BaseModel):
    token: str
    userId: str
    name: str
    role: str
    district: str
    village: str
    officerId: Optional[str] = None

@router.post("/login", response_model=LoginResponse)
async def login(request: LoginRequest):
    # Mock implementation of login. In a real app, validate credentials against DB.
    if request.password == "wrong":  # Mock password check
        raise HTTPException(status_code=401, detail="Invalid credentials")
    
    return LoginResponse(
        token="mock_jwt_token_12345",
        userId="usr_001",
        name="John Doe",
        role=request.role,
        district="Wayanad",
        village="Munnar",
        officerId="OFF-101" if request.role == "FIELD_OFFICER" else None
    )
