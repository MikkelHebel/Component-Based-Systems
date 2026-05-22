package dk.sdu.cbse.score;

import dk.sdu.cbse.common.data.GameData;
import dk.sdu.cbse.common.data.World;
import dk.sdu.cbse.common.services.IPostEntityProcessingService;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ScoreReporter implements IPostEntityProcessingService {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();
    private static final String BASE_URL = "http://localhost:8080/score";
    private boolean initialized = false;
    private int lastReported = 0;

    @Override
    public void process(GameData gameData, World world) {
        if (!initialized) {
            initialized = true;
            int serviceScore = fetchCurrentScore();
            gameData.addScore(serviceScore);
            lastReported = serviceScore;
        }
        int current = gameData.getScore();
        int delta = current - lastReported;
        if (delta > 0) {
            lastReported = current;
            postAsync(delta);
        }
    }

    private int fetchCurrentScore() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();
            int colon = body.indexOf(':');
            int brace = body.indexOf('}', colon);
            return Integer.parseInt(body.substring(colon + 1, brace).trim());
        } catch (Exception ignored) {
            return 0;
        }
    }

    private void postAsync(int points) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/add?points=" + points))
                    .POST(HttpRequest.BodyPublishers.noBody())
                    .build();
            CLIENT.sendAsync(request, HttpResponse.BodyHandlers.discarding());
        } catch (Exception ignored) {
        }
    }
}
