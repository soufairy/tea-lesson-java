-- 今日からの、公開しているレッスン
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
	l.is_public		=	true
and	l.lesson_date	>=	/*today*/'2027-01-01'
/*IF themeId != null*/
and	l.theme_id		=	/*themeId*/1
/*END*/
/*IF availableOnly*/
and	l.booked		<	l.capacity
/*END*/
order by
	l.lesson_date
,	l.id
