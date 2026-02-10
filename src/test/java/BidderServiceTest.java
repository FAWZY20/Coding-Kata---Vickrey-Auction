import org.VickreyAuction.models.Bidder;
import org.VickreyAuction.service.BidderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class BidderServiceTest {

    private BidderService bidderService;

    @BeforeEach
    void setUp() {
        bidderService = new BidderService();
    }

    @Test
    void testCheckBestBids() {
        List<Integer> offres = List.of(100, 150, 130);
        int best = bidderService.checkBestBids(offres);
        assertEquals(150, best, "La meilleure offre doit être 150");
    }

    @Test
    void testCheckWinnerAndPrice() {
        // Préparer les enchérisseurs
        Bidder a = new Bidder("A");
        a.setListprix(List.of(110, 130));
        Bidder b = new Bidder("B");
        b.setListprix(new ArrayList<>()); // aucune offre
        Bidder c = new Bidder("C");
        c.setListprix(List.of(125));
        Bidder d = new Bidder("D");
        d.setListprix(List.of(105, 115, 90));
        Bidder e = new Bidder("E");
        e.setListprix(List.of(132, 135, 140));

        List<Bidder> listBidder = List.of(a, b, c, d, e);

        int prixReserve = 100;

        Bidder winner = bidderService.checkWinner(listBidder, prixReserve);
        assertEquals("E", winner.getName(), "Le gagnant doit être E");

        int winningPrice = bidderService.calculateWinningPrice(listBidder, winner, prixReserve);
        assertEquals(130, winningPrice, "Le prix d'adjudication doit être 130");
    }

    @Test
    void testNoBidAboveReserve() {
        Bidder a = new Bidder("A");
        a.setListprix(List.of(50, 80));
        Bidder b = new Bidder("B");
        b.setListprix(List.of(70));

        List<Bidder> listBidder = List.of(a, b);
        int prixReserve = 100;

        Bidder winner = bidderService.checkWinner(listBidder, prixReserve);
        assertNull(winner, "Aucun enchérisseur ne doit être gagnant car toutes les offres < prix réserve");

        int winningPrice = bidderService.calculateWinningPrice(listBidder, winner, prixReserve);
        assertEquals(100, winningPrice, "Le prix d'adjudication doit être le prix de réserve");
    }
}
