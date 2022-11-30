package my.labs;

import java.util.Scanner;

public class AppRun {
    public static void main(String[] args) {
        Card a = new Card("Question 1", "Answer 1", 1);
        Card b = new Card("Question 2", "Answer 2", 1);
        a.readCard();
        a.printCard();
        b.printCard();

        Theme th = new Theme("New theme");
        User u = new User("New User");
        th.printTheme();
        u.printUser();
        CardList clist = new CardList();
        clist.addCard(a);
        clist.addCard(b);
        clist.printCardList();

        //CardCollection col = new CardCollection(clist, u, th, u, 0);
        //col.print_collection();
        //clist.delete_card(2);
        //col.print_collection();

        // Возврат целочисленного значения из метода
        for (Card c : clist.cards) {
            HelperInt boxValue = new HelperInt();
            c.updateBox(boxValue);
            c.printCard();
            System.out.println("Current box value is " + boxValue.value);
        }

        // работа с простым одномерным массивом на 10 карточек
        final int CARDS = 10;
        Card cards[] = new Card[CARDS];
        for (int i = 0; i < CARDS; i++) {
            cards[i] = new Card("", "", 1);
            cards[i].modifyCard("Question " + cards[i].getId(), "Answer " + cards[i].getId());
            cards[i].printCard();
        }

        // работа с двумерным массивом
        CardList clist2 = new CardList();
        final int ROWS = 2;
        Card cards2d[][] = new Card[ROWS][CARDS];
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < CARDS; j++) {
                cards2d[i][j] = new Card("", "", 1);
                cards2d[i][j].modifyCard("Question " + cards2d[i][j].getId(), "Answer " + cards2d[i][j].getId());
            }
        }
        clist2.addCards(cards2d, ROWS, CARDS);
        clist2.printCardList();

        // пример работы с исключительными ситуациями.
        try {
            a.setBox(-1);
        }
        catch (IllegalArgumentException exc){
            exc.printStackTrace();
        }
        catch (ValueException exc){
            System.err.println(exc);
        }
    }
}