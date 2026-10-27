package com.spring.controller;

import com.spring.dao.CardDao;
import com.spring.model.Scores;
import com.spring.model.Session;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class GameController {
    @Autowired
     private CardDao cardDao;
    private boolean isGameOver = false;

    private List<String> playerHand = new ArrayList<>();
    private List<String> dealerHand = new ArrayList<>();

    @RequestMapping("/GameStart")
    public String startGame(Model model){
        cardDao.Restart();
        playerHand.clear();
        dealerHand.clear();
        isGameOver = false;
        //player gets 2 cards
        playerHand.add(cardDao.playerHit());
        playerHand.add(cardDao.playerHit());
        //Dealer gets two card
        dealerHand.add(cardDao.DealerHit());
        dealerHand.add(cardDao.DealerHit());

        if (Scores.PlayerScore > 21) {
            isGameOver = true;
            model.addAttribute("gameStatus", "Player Busted! Dealer Wins.");
        } else if (Scores.PlayerScore == 21) {
            isGameOver = true;
            model.addAttribute("gameStatus", "Blackjack! Player Wins.");
        } else {
            model.addAttribute("gameStatus", "Game started! Click 'Hit' for more cards or 'Stand' to end your turn.");
        }
        populateView(model);
        return "GameStart";
    }
    @PostMapping("/playerHit")
    public String Hit(Model model){
        if(!isGameOver && Scores.PlayerScore<=21){
            playerHand.add(cardDao.playerHit());
            if(Scores.PlayerScore > 21){
                isGameOver = true;
                model.addAttribute("gameStatus", "Player Busted! Dealer Wins.");
            }else{
                model.addAttribute("gameStatus", "Player hit. current score: "+Scores.PlayerScore);
            }
        }
        populateView(model);
        return "GameStart";
    }
    @PostMapping("/DealerHit")
    public String stand(Model model){
        if(!isGameOver){
            while(Scores.DealerScore < 17){
                dealerHand.add(cardDao.DealerHit());
            }
            isGameOver=true;
            model.addAttribute("gameStatus",cardDao.CheckGameStatus());
        }
        populateView(model);
        return "GameStart";
    }
   @PostMapping("/GameSave")
   public String SaveSessionReport(Session session,Model model){
       session.setPlayerTotal(Scores.PlayerScore);
       session.setDealerTotal(Scores.DealerScore);
       session.setGameResult(cardDao.CheckGameStatus());
       // Call your DAO method
       cardDao.SaveSessionReport(session);
       return "GameStart";
   }

    // 2. Triggered when the user clicks "View Session Report" or is redirected after saving
   // /report: Fetches the saved records from the database and forwards them to a JSP/HTML view to display the table.
    @GetMapping("/GameReport")
    public String showSessionReport(Model model) {
        // Fetch all saved session records from the database
        List<Session> sessionList = cardDao.getAllSessions();
        // Pass the list to the view under the attribute name "sessions"
        model.addAttribute("sessions", sessionList);
        // Resolves to /WEB-INF/views/sessionReport.jsp
        return "GameReport";
    }

    private void populateView(Model model) {
        model.addAttribute("playerHand", playerHand);
        model.addAttribute("playerScore", Scores.PlayerScore);
        model.addAttribute("isGameOver", isGameOver);

        if (isGameOver) {
            // Game has ended: reveal all dealer cards and the actual total score
            model.addAttribute("dealerHand", dealerHand);
            model.addAttribute("dealerScore", Scores.DealerScore);
        } else {
            // Game in progress (start, hit, etc.): hide hole card and mask total score
            List<String> visibleDealerHand = new ArrayList<>();
            if (!dealerHand.isEmpty()) {
                visibleDealerHand.add(dealerHand.get(0)); // Show only Card 1 (face-up)
                visibleDealerHand.add(" ");     // Mask Card 2 (hole card)
            }
            model.addAttribute("dealerHand", visibleDealerHand);
            model.addAttribute("dealerScore", "?");       // Mask score so the player can't guess the card value
        }
    }

}
