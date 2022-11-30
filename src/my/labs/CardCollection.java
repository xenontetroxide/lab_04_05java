package my.labs;

class CardCollection {
    CardList cards;
    User author;
    Theme theme;
    User sharedWith;
    private boolean archived;

    CardCollection (CardList cards, User author, Theme theme, User sharedWith, boolean archived)
    {
        this.cards = cards;
        this.author = author;
        this.theme = theme;
        this.sharedWith = sharedWith;
        this.archived = archived;
    }

    void printCollection() {
        System.out.println("Коллекция:");
        System.out.println("\tАвтор:");
        author.printUser();
        System.out.println("\tИмеет доступ:");
        sharedWith.printUser();
        System.out.println("\tКарточки:");
        cards.printCardList();
    }

    void modifyCollection(User shared_with, Theme theme, boolean archived) {
        this.theme = theme;
        this.sharedWith = shared_with;
        this.archived = archived;
    }

    void deleteCollection() {
        // created for the compatibility purposes only
    }

    protected boolean isArchived() {
        return archived;
    }

    void setArchived(boolean archived) {
        this.archived = archived;
    }
};

