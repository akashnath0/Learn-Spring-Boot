package dev.akash.book_api_testing.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TestController {

    @GetMapping("/ping")
    public Map<String , String> ping() {
        return Map.of("msg", "pong");
    }

    @GetMapping("/ding")
    public Map<String, String> ding() {
        return Map.of("msg", "dong");
    }
}
