package lab1.service;

import lab1.model.Account;

public class AccountService {

    public void cancel(Account account) {
        account.close();
    }
    
}
