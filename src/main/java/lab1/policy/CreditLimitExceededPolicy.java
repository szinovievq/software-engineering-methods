package lab1.policy;

import lab1.model.CreditCard;

public class CreditLimitExceededPolicy implements BlockPolicy {

    @Override
    public boolean isViolated(CreditCard card) {
        return card.getDebt().compareTo(card.getCreditLimit()) > 0;
    }
}
