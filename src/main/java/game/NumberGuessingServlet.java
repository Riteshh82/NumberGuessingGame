package game;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.Random;

@WebServlet("/guess")
public class NumberGuessingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Retrieve or initialize random number
        Integer numberToGuess = (Integer) session.getAttribute("numberToGuess");
        if (numberToGuess == null) {
            numberToGuess = new Random().nextInt(100) + 1;
            session.setAttribute("numberToGuess", numberToGuess);
            session.setAttribute("attempts", 0);
        }

        int attempts = (int) session.getAttribute("attempts");

        String guessParam = request.getParameter("guess");
        int guess;

        try {
            guess = Integer.parseInt(guessParam);
        } catch (NumberFormatException e) {
            response.getWriter().write("Enter a valid number!");
            return;
        }

        attempts++;
        session.setAttribute("attempts", attempts);

        if (guess < numberToGuess) {
            response.getWriter().write("Too low! Attempts: " + attempts);
        } else if (guess > numberToGuess) {
            response.getWriter().write("Too high! Attempts: " + attempts);
        } else {
            response.getWriter().write("Correct! You guessed it in " + attempts + " attempts!");
            session.removeAttribute("numberToGuess");
            session.removeAttribute("attempts");
        }
    }
}
