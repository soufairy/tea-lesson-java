package com.example.tealesson.lesson;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** 窓口（API）。依頼を受けて、返事をするだけ。決まりは LessonService に書く。 */
@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    /** レッスンの一覧。themeId と availableOnly は、付けても付けなくてもよい。 */
    @GetMapping
    public List<LessonResponse> list(
            @RequestParam(name = "themeId", required = false) Long themeId,
            @RequestParam(name = "availableOnly", defaultValue = "false") boolean availableOnly) {
        return lessonService.findUpcoming(themeId, availableOnly);
    }

    /** レッスン1件。見つからないときは 404。 */
    @GetMapping("/{id}")
    public LessonResponse get(@PathVariable("id") long id) {
        return lessonService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "レッスンが見つかりません"));
    }
}
