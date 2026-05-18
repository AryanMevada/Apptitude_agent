"use client";
export type Question = { id: number; text: string; options: string[]; correct?: number; explanation?: string };
export default function QuestionCard({ question, onSelect, selected }: {question: Question; onSelect: (i:number)=>void; selected?: number;}) {
  return <div className="rounded-xl border border-slate-700 bg-slate-900 p-5"><h3 className="mb-4 text-lg font-semibold">{question.text}</h3><div className="space-y-2">{question.options.map((op,i)=><button key={i} onClick={()=>onSelect(i)} className={`w-full rounded-md p-3 text-left ${selected===i?"bg-indigo-700":"bg-slate-800 hover:bg-slate-700"}`}>{String.fromCharCode(65+i)}. {op}</button>)}</div></div>;
}