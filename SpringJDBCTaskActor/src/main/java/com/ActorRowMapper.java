package com;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class ActorRowMapper implements RowMapper<Actor> {

	@Override
	public Actor mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		Actor actor=new Actor();
		actor.setActorId(rs.getInt("actor_id"));
		actor.setActorName(rs.getString("actor_name"));
		actor.setEmailId(rs.getString("actor_email"));
		actor.setSalary(rs.getDouble("actor_salary"));
		actor.setMovie(rs.getString("actor_movie"));
		
		return actor;
	}

}
