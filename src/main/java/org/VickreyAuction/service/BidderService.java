package org.VickreyAuction.service;

import org.VickreyAuction.models.Article;
import org.VickreyAuction.models.Bidder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BidderService {
    private final Scanner scanner = new Scanner(System.in);

    public List<Bidder> addListBidder(){

        List<Bidder> listBidder = new ArrayList<>();

        System.out.println("Combien d'enchérisseurs sont present ?");
        int nbbidder = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < nbbidder; i++) {
            System.out.println("Quel est le nom du " + (i + 1) + " enchérisseur  ?");
            String name = scanner.nextLine();
            listBidder.add(new Bidder(name));
        }

        return listBidder;
    }

    public String addListBids(Bidder bidder, Article article){
        List<Integer> listePrice = new ArrayList<>();
        String ctn;
        int i = 1;

        System.out.println(bidder.getName() + " voulez vous ajouter un prix ? (oui/non)");
        ctn = scanner.nextLine();

        if (ctn.equalsIgnoreCase("oui")){
            do {
                System.out.println( bidder.getName() + " quel et votre " + i + " prix ?");
                int prix = scanner.nextInt();
                scanner.nextLine();

                if ( prix >article.getPrice() ) {
                    listePrice.add(prix);
                    System.out.println("voulez vous ajouter un autre prix ? (oui/non)");
                    ctn = scanner.nextLine();
                    i++;
                }
                else {
                    System.out.println("Donne un prix supperieur au prix Reserver");
                    ctn = "oui";
                }

            }while (ctn.equalsIgnoreCase("oui"));
        } else {
            System.out.println("aucun prix n'a etait ajouter");
        }

        bidder.setListprix(listePrice);
        return "Vos prix on etait enregistrer";
    }

    public int checkBestBids(List<Integer> listprix ){
        int bestBids = 0;
        for (int i = 0; i < listprix.size(); i++) {
            if (listprix.get(i) > bestBids) bestBids = listprix.get(i);
        }
        return bestBids;
    }

    public Bidder checkWinner(List<Bidder> listBidder, int reservePrice){
        Bidder winner = null;
        int bestPrice = 0;

        for (Bidder bidder : listBidder) {
            int bidderBest = checkBestBids(bidder.getListprix());

            if (bidderBest > bestPrice && bidderBest >= reservePrice) {
                bestPrice = bidderBest;
                winner = bidder;
            }
        }

        return winner;
    }

    public int calculateWinningPrice(List<Bidder> listBidder, Bidder winner, int reservePrice) {
        int secondPrice = reservePrice;

        for (Bidder bidder : listBidder) {
            if (bidder != winner) {
                int bidderBest = checkBestBids(bidder.getListprix());
                if (bidderBest >= reservePrice && bidderBest > secondPrice) {
                    secondPrice = bidderBest;
                }
            }
        }

        return secondPrice;
    }

}
