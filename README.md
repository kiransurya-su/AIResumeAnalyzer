# AI Resume Analyzer – How to Run

This is a Java application that reads a resume PDF and analyzes it using a local **LLaMA 3** model via **Ollama**.

---

## Requirements

- Java **17 or higher**
- Maven
- Ollama installed

---

## Setup Ollama

1. Install Ollama:  
   https://ollama.com

2. Pull the model:
   ```bash
   ollama pull llama3
3. Start Ollama:
     ```bash
   ollama serve

---

## Run the Application
1. Clone the repository:
   ```bash
   git clone <your-repository-url>
   cd AIResumeAnalyzer
2. Place your resume file in the project root:
   ```lua
   resume.pdf
3. Build the project:
   ```bash
   mvn clean install
4. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="ai.resume.ResumeAnalyzer"

---


   
   
