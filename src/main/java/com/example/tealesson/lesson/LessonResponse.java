package com.example.tealesson.lesson;

import java.time.LocalDate;

/** 画面へ返す内容。申込数（booked）は、わざと入れていない。seatsLeft は追加募集のときだけ入る。 */
public record LessonResponse(
        long id,
        String themeName,
        LocalDate lessonDate,
        String startTime,
        String endTime,
        int fee,
        int capacity,
        LessonStatus status,
        Integer seatsLeft) {
}
