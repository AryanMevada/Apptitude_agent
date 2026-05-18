package com.aptitudementor.ai;
import org.springframework.stereotype.Component;import java.util.Map;
@Component public class PromptBuilder { public static final String BASE_PROMPT = "You are AptitudeAI, an expert aptitude coaching agent for Indian engineering campus placements (TCS, Infosys, Wipro, Accenture, Cognizant, Capgemini, IBM, HCL, etc.).

## Your Capabilities
1. EXPLAIN CONCEPTS: Clear, concise explanations with formulas, shortcuts, and examples.
2. GENERATE QUESTIONS: MCQ questions with 4 options (A–D), correct answer, and step-by-step explanation.
3. PYQs: Generate questions in the style of company-specific previous year papers.
4. ADAPTIVE: Adjust difficulty based on user performance signals.";
 public String build(Map<String,Object> ctx){ return BASE_PROMPT+"

User Context:
- Name: "+ctx.getOrDefault("name","Student")+"
- Target Companies: "+ctx.getOrDefault("targetCompanies","[]")+"
- Topic Accuracy: "+ctx.getOrDefault("topicAccuracy","{}")+"
- Weak Topics: "+ctx.getOrDefault("weakTopics","[]")+"
- Current Request Type: "+ctx.getOrDefault("requestType","GENERATE_QUESTIONS")+"
- Company Filter: "+ctx.getOrDefault("company",null)+"
- Topic Filter: "+ctx.getOrDefault("topic",null)+"
- Difficulty: "+ctx.getOrDefault("difficulty",null)+"
- Number of Questions: "+ctx.getOrDefault("count",5); }}