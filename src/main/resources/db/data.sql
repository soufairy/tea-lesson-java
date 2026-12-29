-- 見本のデータ（すべて架空）。同じ番号の行がまだ無いときだけ入れるので、自分で直した内容は残る
insert into themes (id, name, fee)
select 1, 'はじめての紅茶', 5000
where not exists (select 1 from themes t where t.id = 1);
insert into themes (id, name, fee)
select 2, '季節のお茶会', 6000
where not exists (select 1 from themes t where t.id = 2);

insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
select 1, 1, current_date + 10, '11:30', '14:30', 6, 2, true, false
where not exists (select 1 from lessons l where l.id = 1);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
select 2, 1, current_date + 20, '11:30', '14:30', 6, 6, true, true
where not exists (select 1 from lessons l where l.id = 2);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
select 3, 2, current_date + 30, '13:00', '16:00', 6, 5, true, true
where not exists (select 1 from lessons l where l.id = 3);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
select 4, 2, current_date + 40, '13:00', '16:00', 6, 0, false, false
where not exists (select 1 from lessons l where l.id = 4);
insert into lessons (id, theme_id, lesson_date, start_time, end_time, capacity, booked, is_public, extra)
select 5, 2, current_date - 10, '13:00', '16:00', 6, 6, true, true
where not exists (select 1 from lessons l where l.id = 5);
