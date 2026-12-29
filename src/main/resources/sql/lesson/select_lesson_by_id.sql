-- 公開しているレッスン1件
select /* _SQL_ID_ */
	l.id			as	id
,	t.name			as	theme_name
,	l.lesson_date	as	lesson_date
,	l.start_time	as	start_time
,	l.end_time		as	end_time
,	t.fee			as	fee
,	l.capacity		as	capacity
,	l.booked		as	booked
,	l.extra			as	extra
from
	lessons	l
inner join
	themes	t
on
	t.id	=	l.theme_id
where
	l.is_public	=	true
and	l.id		=	/*id*/1
