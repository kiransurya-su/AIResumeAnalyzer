package ai.resume;

import com.google.gson.Gson;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class OllamaClient {

    public static String analyzeResume(String resumeText) throws Exception {

        URL url = new URL("http://localhost:11434/api/chat");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        // ---- Build request using Java objects ----
        Map<String, Object> request = new HashMap<>();
        request.put("model", "llama3");
        request.put("stream", false);

        List<Map<String, String>> messages = new ArrayList<>();

        messages.add(Map.of(
                "role", "system",
                "content", "You are an AI resume reviewer."
        ));

        messages.add(Map.of(
                "role", "user",
                "content",
                "Analyze the following resume and provide:\n" +
                        "1. Skills\n2. Strengths\n3. Weaknesses\n4. Suggestions\n\n" +
                        resumeText
        ));

        request.put("messages", messages);

        // ---- Serialize safely ----
        Gson gson = new Gson();
        String json = gson.toJson(request);

        try (OutputStream os = con.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        InputStream is = (con.getResponseCode() >= 400)
                ? con.getErrorStream()
                : con.getInputStream();

        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        String line;
        StringBuilder response = new StringBuilder();

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        return response.toString();
    }
}
