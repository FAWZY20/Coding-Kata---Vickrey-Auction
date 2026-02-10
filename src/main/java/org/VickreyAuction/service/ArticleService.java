package org.VickreyAuction.service;

import org.VickreyAuction.models.Article;

import java.util.Scanner;

public class ArticleService {


    public Article addArticle(){
        Scanner scanner = new Scanner(System.in);
        String name = "";
        int prixReserve = 0;

        System.out.println("Quel et le nom de l'article ? ");
        name = scanner.nextLine();

        System.out.println("Quel et le prix de reserve ");
        prixReserve =scanner.nextInt();

        Article article = new Article(name, prixReserve);

        return article;

    }


}
