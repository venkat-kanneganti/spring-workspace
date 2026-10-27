package com.spring.dao;

import com.spring.model.Card;
import com.spring.model.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class CardRowMapper{

    public static  final class cardMapper implements RowMapper<Card>{
        @Override
        public Card mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Card(rs.getString("CardName"), rs.getInt("CardValue"));
        }
    }

    public static final class sessionMapper implements RowMapper<Session>{
        @Override
       public Session mapRow(ResultSet rs, int gameNo) throws SQLException{
            return new Session(rs.getInt("gameNo"),rs.getInt("playerTotal"),rs.getInt("dealerTotal"),rs.getString("gameResult"));
        }
    }


}
