-- 練習用の表。まだ無いときだけ作る（本番のDBには絶対につながないこと）

-- テーマ
create table if not exists themes (
	id bigint primary key
,	name varchar(60) not null
,	fee integer not null check (fee >= 0)
);

-- 日程
create table if not exists lessons (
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
