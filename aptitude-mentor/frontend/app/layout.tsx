import "./globals.css";
import type { Metadata } from "next";
export const metadata: Metadata = { title: "AI Aptitude Mentor", description: "AI-powered aptitude platform" };
export default function RootLayout({ children }: { children: React.ReactNode }) { return (<html lang="en"><body className="font-inter bg-slate-950 text-white antialiased">{children}</body></html>);}