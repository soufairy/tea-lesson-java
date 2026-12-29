package com.example.tealesson.lesson;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/** 業務の決まり。今のアプリでは、画面とデータベースに分かれている部分。 */
@Service
public class LessonService {

    private final LessonDao lessonDao;
    private final Clock clock;

    public LessonService(LessonDao lessonDao, Clock clock) {
        this.lessonDao = lessonDao;
        this.clock = clock;
    }

    public List<LessonResponse> findUpcoming(Long themeId, boolean availableOnly) {
        return lessonDao.selectUpcoming(LocalDate.now(clock), themeId, availableOnly).stream()
                .map(LessonService::toResponse)
                .toList();
    }

    public Optional<LessonResponse> findById(long id) {
        return lessonDao.selectById(id).map(LessonService::toResponse);
    }

    /**
     * 募集の状態を決める。
     *
     * <p>一斉募集の間は残席を見せない（申し込みが来ていても、確定するまで減らず誤解されるため）。
     * 一度満席になった日に空きが出たら「追加募集」になり、残席を見せる。
     */
    static LessonResponse toResponse(LessonRow row) {
        int left = row.getCapacity() - row.getBooked();
        LessonStatus status = left <= 0 ? LessonStatus.FULL
                : row.isExtra() ? LessonStatus.EXTRA : LessonStatus.OPEN;
        Integer seatsLeft = status == LessonStatus.EXTRA ? left : null;
        return new LessonResponse(row.getId(), row.getThemeName(), row.getLessonDate(),
                row.getStartTime(), row.getEndTime(), row.getFee(), row.getCapacity(), status, seatsLeft);
    }
}
