package org.VickreyAuction;

import org.VickreyAuction.models.Article;
import org.VickreyAuction.models.Bidder;
import org.VickreyAuction.service.ArticleService;
import org.VickreyAuction.service.BidderService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArticleService articleService = new ArticleService();
        BidderService bidderService = new BidderService();

        Article article = articleService.addArticle();
        List<Bidder> listBidder = bidderService.addListBidder();

        for (Bidder bidder : listBidder) {
            bidderService.addListBids(bidder, article);
        }

        Bidder bidder = bidderService.checkWinner(listBidder, article.getPrice());

        int adjudationPrice = bidderService.calculateWinningPrice(listBidder, bidder, article.getPrice());

        System.out.println("le gagnant de l'article : " + article.getName() + " et " + bidder.getName() + " avec une enchere de " + adjudationPrice + "€");

    }

}