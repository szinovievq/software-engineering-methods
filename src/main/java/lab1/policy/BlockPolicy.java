package lab1.policy;

import lab1.model.CreditCard;

public interface BlockPolicy {

    boolean isViolated(CreditCard card);

}
