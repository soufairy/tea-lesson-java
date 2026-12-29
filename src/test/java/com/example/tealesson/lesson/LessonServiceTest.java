package com.example.tealesson.lesson;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/** 業務の決まりだけのテスト。データベースもサーバーもいらないので、すぐ終わる。 */
class LessonServiceTest {

    @Test
    void 一斉募集の間は残席を見せない() {
        LessonResponse response = LessonService.toResponse(row(6, 2, false));
        assertThat(response.status()).isEqualTo(LessonStatus.OPEN);
        assertThat(response.seatsLeft()).isNull();
    }

    @Test
    void 満席になったら満席と出す() {
        LessonResponse response = LessonService.toResponse(row(6, 6, true));
        assertThat(response.status()).isEqualTo(LessonStatus.FULL);
        assertThat(response.seatsLeft()).isNull();
    }

    @Test
    void 満席のあと空きが出たら追加募集で残席を見せる() {
        LessonResponse response = LessonService.toResponse(row(6, 5, true));
        assertThat(response.status()).isEqualTo(LessonStatus.EXTRA);
        assertThat(response.seatsLeft()).isEqualTo(1);
    }

    private static LessonRow row(int capacity, int booked, boolean extra) {
        LessonRow row = new LessonRow();
        row.setCapacity(capacity);
        row.setBooked(booked);
        row.setExtra(extra);
        return row;
    }
}
