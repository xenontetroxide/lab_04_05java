package my.labs;

import java.util.Scanner;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import static java.time.LocalTime.now;

class Card {
    String question;
    String answer;
    int box;
    private int id;
    private Date lastChecked;
    private Date lastBoxUpdated;

    static int maxCardId = 0;
    static int daysBeforeBoxUpdate = 10;

    public Card(String question, String answer, int box)  {
        this.id = getNewId();
        this.question = question;
        this.answer = answer;
        this.box = box;
        lastChecked = new Date();
        lastBoxUpdated = new Date();
    }

    private static int getNewId() {
        maxCardId++;
        return maxCardId;
    }

    public void readCard() {
        Scanner scan = new Scanner(System.in);
        try {
            System.out.println("Введите код карточки: ");
            id = Integer.parseInt(scan.nextLine());
        }
        catch (Exception exc) {
            System.out.println("Ошибка чтения значения");
        }

        System.out.println("Введите вопрос: ");
        question = scan.nextLine();
        System.out.println("Введите ответ: ");
        answer = scan.nextLine();

        try {
            System.out.println("Введите номер коробки: ");
            int b = Integer.parseInt(scan.nextLine());
            setBox(b);
        }
        catch (ValueException exc) {
            System.err.println(exc);
        }
    }

    public void printCard() {
        System.out.println("Карточка:\n\tID: " + id + "\n\tвопрос: " + question + "\n\tответ: " + answer);
    };

    void modifyCard(String question, String answer)
    {
        this.question = question;
        this.answer = answer;
    }

    void deleteCard(){
        // created for the compatibility purposes only
    }

    protected int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public void updateBox(HelperInt newBox) {
        Date now = new Date();
        long lastAccess = now.getTime() - lastChecked.getTime();
        TimeUnit time = TimeUnit.DAYS;
        long lastUpdate = now.getTime() - lastBoxUpdated.getTime();
        int lastAccessDays = (int) time.convert(lastAccess, TimeUnit.MILLISECONDS);
        int lastUpdateDays = (int) time.convert(lastUpdate, TimeUnit.MILLISECONDS);
        if ((lastAccessDays > daysBeforeBoxUpdate) && (lastUpdateDays > daysBeforeBoxUpdate)) {
            lastBoxUpdated = new Date();
            if (box > 0) box--;
        }
        newBox.value = box;
    }

    public void setBox(int box) throws ValueException {
        if (box > 0)
            this.box = box;
        else
            //throw new IllegalArgumentException("Ошибочное значение для корзины: " + box);
            throw new ValueException(box, "Ошибочное значение для корзины");
    }
}
