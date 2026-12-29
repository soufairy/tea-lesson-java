-- 見本のデータ（すべて架空）
insert into themes (id, name, fee) values (1, 'はじめての紅茶', 5000);
insert into themes (id, name, fee) values (2, '季節のお茶会', 6000);

insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
values (1, 1, current_date + 10, '11:30', '14:30', 6, 2, true, false);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
values (2, 1, current_date + 20, '11:30', '14:30', 6, 6, true, true);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
values (3, 2, current_date + 30, '13:00', '16:00', 6, 5, true, true);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
values (4, 2, current_date + 40, '13:00', '16:00', 6, 0, false, false);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
values (5, 2, current_date - 10, '13:00', '16:00', 6, 6, true, true);
