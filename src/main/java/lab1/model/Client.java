package lab1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Client {
    private final String name;
    private final List<Account> accounts = new ArrayList<>();
    private final List<CreditCard> cards = new ArrayList<>();

    public Client(String name) {
        this.name = name;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void addCard(CreditCard card) {
        cards.add(card);
    }

    public String getName() {
        return name;
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public List<CreditCard> getCards() {
        return Collections.unmodifiableList(cards);
    }
}
