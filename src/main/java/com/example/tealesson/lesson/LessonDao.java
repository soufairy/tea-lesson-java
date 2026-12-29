package com.example.tealesson.lesson;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import jp.co.future.uroborosql.SqlAgent;
import jp.co.future.uroborosql.config.SqlConfig;
import org.springframework.stereotype.Repository;

/** データの出し入れ。SQLは src/main/resources/sql の中にある。 */
@Repository
public class LessonDao {

    private final SqlConfig sqlConfig;

    public LessonDao(SqlConfig sqlConfig) {
        this.sqlConfig = sqlConfig;
    }

    public List<LessonRow> selectUpcoming(LocalDate today, Long themeId, boolean availableOnly) {
        try (SqlAgent agent = sqlConfig.agent()) {
            return agent.query("lesson/select_upcoming_lessons")
                    .param("today", today)
                    .param("themeId", themeId)
                    .param("availableOnly", availableOnly)
                    .collect(LessonRow.class);
        }
    }

    public Optional<LessonRow> selectById(long id) {
        try (SqlAgent agent = sqlConfig.agent()) {
            return agent.query("lesson/select_lesson_by_id")
                    .param("id", id)
                    .collect(LessonRow.class)
                    .stream()
                    .findFirst();
        }
    }
}
