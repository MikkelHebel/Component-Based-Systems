package dk.sdu.cbse.scoring;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/score")
public class ScoreController {

    private final AtomicInteger score = new AtomicInteger(0);

    @GetMapping
    public Map<String, Integer> getScore() {
        return Map.of("score", score.get());
    }

    @PostMapping("/add")
    public Map<String, Integer> addScore(@RequestParam int points) {
        return Map.of("score", score.addAndGet(points));
    }
}
