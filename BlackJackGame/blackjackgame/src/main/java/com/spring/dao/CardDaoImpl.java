package com.spring.dao;

import com.spring.model.Card;
import com.spring.model.HitCard;
import com.spring.model.Scores;
import com.spring.model.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;


@Component
public class CardDaoImpl implements CardDao{
    private String get_Allcards = "select CardName,CardValue from Card";
    private String gameData = "INSERT INTO Session (PlayerTotal, DealerTotal, GameResult) VALUES (?, ?, ?)";
    private String get_gameData = "SELECT GameNo, PlayerTotal, DealerTotal, GameResult FROM Session";
    @Autowired
    private  JdbcTemplate jdbcTemplate;
    //@Autowired
    //private RowMapper<Card> rowMapper;
    private Random random = new Random();


    @Override
    public List<Card> getAllCards() { return  jdbcTemplate.query(get_Allcards, new CardRowMapper.cardMapper());}

    public Card shuffleCards(){
        List<Card> cards = getAllCards();
        int r = random.nextInt(cards.size());
         //Card SelectedCard = cards.get(r);
         //String cName = SelectedCard.getCardName();
         //int cValue = SelectedCard.getCardValue();
        return cards.get(r);
                //SelectedCard;
    }
    @Override
    public String playerHit() {
        Card drawn = shuffleCards();
        Scores.PlayerScore = Scores.PlayerScore + drawn.getCardValue();
    return drawn.getCardName();

    }

    @Override
    public String DealerHit() {
        Card drawn = shuffleCards();
        Scores.DealerScore = Scores.DealerScore + drawn.getCardValue();
        return drawn.getCardName();
    }



    public String cardsHittingByBothPlayers() {
        String playerCard = playerHit();
        String DealerCard = DealerHit();
        return  "player played" +playerCard+ "dealer played" +DealerCard;
    }

    @Override
    public String CheckGameStatus() {
        if(Scores.PlayerScore > 21 && Scores.DealerScore<=21) {
            return "DealerWins,PlayerLoses";
        }
        else if(Scores.DealerScore > 21 && Scores.PlayerScore <=21){
            return "PlayerWins,DealerLoses";
        }
        else if(Scores.PlayerScore == Scores.DealerScore){
            return "GameIsTie";
        }
        else if (Scores.PlayerScore <=21) {
            if(Scores.PlayerScore > Scores.DealerScore){
                return "PlayerWins, DealerLoses";
            }
            else {
                return "DealerWins, PlayerLoses";
            }

        }
        return "OOPS!! SomeThing Went Wrong";
    }

    @Override
    public void Restart() {
        Scores.PlayerScore=0;
        Scores.DealerScore=0;
        Scores.PlayerHitCount=0;
        Scores.DealerHitCount=0;

    }

    @Override
    public void SaveSessionReport(Session session) {
         jdbcTemplate.update(gameData, session.getPlayerTotal(),session.getDealerTotal(),session.getGameResult());
    }

    @Override
    public List<Session> getAllSessions() {
        return jdbcTemplate.query(get_gameData, new CardRowMapper.sessionMapper());
    }





}
