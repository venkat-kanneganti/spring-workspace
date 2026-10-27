package com.spring.dao;

import com.spring.model.Card;
import com.spring.model.HitCard;
import com.spring.model.Session;

import java.util.List;

public interface CardDao {
     List<Card> getAllCards();
     Card shuffleCards();
     String  cardsHittingByBothPlayers();
     String playerHit();
     String DealerHit();
     String CheckGameStatus();
     void Restart();
     List<Session> getAllSessions();
     void SaveSessionReport(Session session);




}
