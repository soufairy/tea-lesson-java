package com.example.tealesson.lesson;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

/** 窓口からデータベースまで、本当に動かして確かめるテスト。 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class LessonApiTest {

    @Value("${local.server.port}")
    private int port;

    @Test
    void 一覧には公開中のこれからの日程だけが日付順に出る() throws Exception {
        HttpResponse<String> response = get("/api/lessons");
        assertThat(response.statusCode()).isEqualTo(200);
        assertThat(response.body()).containsSubsequence("\"id\":1,", "\"id\":2,", "\"id\":3,");
        assertThat(response.body()).doesNotContain("\"id\":4,", "\"id\":5,");
        assertThat(response.body()).contains("はじめての紅茶", "\"status\":\"EXTRA\"", "\"seatsLeft\":1");
    }

    @Test
    void 申込数は外に出さない() throws Exception {
        assertThat(get("/api/lessons").body()).doesNotContain("booked");
    }

    @Test
    void テーマと空きで絞り込める() throws Exception {
        String body = get("/api/lessons?themeId=1&availableOnly=true").body();
        assertThat(body).contains("\"id\":1,").doesNotContain("\"id\":2,", "\"id\":3,");
    }

    @Test
    void 非公開のレッスンは404() throws Exception {
        assertThat(get("/api/lessons/1").statusCode()).isEqualTo(200);
        assertThat(get("/api/lessons/4").statusCode()).isEqualTo(404);
        assertThat(get("/api/lessons/999").statusCode()).isEqualTo(404);
    }

    @Test
    void 数字でないidは400() throws Exception {
        assertThat(get("/api/lessons/abc").statusCode()).isEqualTo(400);
    }

    @Test
    void SQLを打つ画面はH2のときだけ開く() throws Exception {
        int expected = "postgres".equals(System.getenv("SPRING_PROFILES_ACTIVE")) ? 404 : 200;
        assertThat(get("/h2-console/").statusCode()).isEqualTo(expected);
    }

    private HttpResponse<String> get(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path)).build();
        try (HttpClient client = HttpClient.newHttpClient()) {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        }
    }
}
