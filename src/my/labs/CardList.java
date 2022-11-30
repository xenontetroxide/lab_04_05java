package my.labs;

import java.util.LinkedList;

class CardList {
    protected LinkedList<Card> cards;
    private int index;

    public Card card(int index) {
        return cards.get(index);
    }
  /* Card next() {
    return card.
  }*/

    CardList() {
        cards = new LinkedList<Card>();
    }

    void printCardList() {
        System.out.println("Список карточек:");
        for (Card v: cards) {
            v.printCard();
        }
    }

    void addCard(Card card)  {
        cards.addLast(card);
    }

    boolean deleteCard(int cardCode) {
        for (Card v:cards)
            if (v.getId() == cardCode) {
                cards.remove(v);
                return true;
            }
        return false;
    }

    protected LinkedList<Card> getCards() {
        return cards;
    }

    protected int getIndex() {
        return index;
    }

    private void setIndex(int index) {
        this.index = index;
    }

    // передача 2D массива
    public void addCards(Card[][] a2d, int rows, int cols ) {
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) {
                this.addCard(a2d[i][j]);
            }
    }
}
