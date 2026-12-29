-- 練習用の表。起動するたびに作り直す（本番のDBには絶対につながないこと）
drop table if exists lessons;
drop table if exists themes;

-- テーマ
create table themes (
	id bigint primary key
,	name varchar(60) not null
,	fee integer not null check (fee >= 0)
);

-- 日程
create table lessons (
	id bigint primary key
,	theme_id bigint not null references themes (id)
,	lesson_date date not null
,	start_time varchar(5) not null
,	end_time varchar(5) not null
,	capacity integer not null check (capacity > 0)
,	booked integer not null default 0 check (booked >= 0)
,	is_public boolean not null default true
,	extra boolean not null default false
);
