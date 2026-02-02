package ai.resume;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ResumeAnalyzer {

    public static void main(String[] args) {
        try {
            // 🔕 Disable PDFBox unicode warnings
            Logger.getLogger("org.apache.pdfbox").setLevel(Level.SEVERE);

            String resumeText = PdfUtil.extractText("resume.pdf");
            String aiResponse = OllamaClient.analyzeResume(resumeText);

            JsonObject root = JsonParser.parseString(aiResponse).getAsJsonObject();

            if (!root.has("message")) {
                System.out.println("No AI message found!");
                System.out.println(aiResponse);
                return;
            }

            String content = root
                    .getAsJsonObject("message")
                    .get("content")
                    .getAsString();

            System.out.println("\n===== Resume Analysis =====\n");
            System.out.println(content);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
