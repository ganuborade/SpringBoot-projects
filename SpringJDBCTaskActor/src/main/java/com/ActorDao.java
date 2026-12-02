package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class ActorDao {
	
	private JdbcTemplate template;

	@Autowired
	public ActorDao(JdbcTemplate template) {
		
		this.template = template;
	}
	
	public int insertActorData(Actor actor)
	{
		String sql="insert into actor_data values(?,?,?,?,?)";
		return template.update(sql,new Object[] {
				actor.getActorId(),
				actor.getActorName(),
				actor.getEmailId(),
				actor.getSalary(),
				actor.getMovie()
		});
	}
	public Actor getActorById(int actor_id) {
       
		String sql = "SELECT * FROM actor_data WHERE actor_id = ?";
       
         return template.queryForObject(sql, new ActorRowMapper(), actor_id);
    }
}
