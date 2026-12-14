with data_runs as(
SELECT d.batting_team as team,d.batsman as player,sum(d.batsman_runs) as runs FROM "ipl data set".matches as m
inner join "ipl data set".deliveries as d
on m.id=d.match_id
where m.season=2015 and  d.batsman_runs=1
group by d.batting_team,d.batsman
),
next_table as (
select distinct on(team)
		team,player || ' - ' || runs::text AS top_player_score
    FROM data_runs
    order by team,runs desc
	
)
select * from next_table;
-- select * from data_runs
-- order by team;
-- ranks as (select team,player,runs, 
-- row_number() over(
-- partition by team
-- order by runs desc
-- ) as ranks
-- from data_runs
-- )
-- select  team,player,runs from ranks
-- where ranks=1
-- order by runs desc;


