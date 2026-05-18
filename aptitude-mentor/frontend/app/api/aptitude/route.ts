import { NextRequest, NextResponse } from "next/server";
export async function POST(req: NextRequest) { const body=await req.json(); const response=await fetch(`${process.env.BACKEND_URL ?? "http://localhost:8080"}/api/v1/questions/generate`, { method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(body)});
 const data=await response.json(); return NextResponse.json(data); }
