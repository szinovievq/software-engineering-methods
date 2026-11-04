package lab1.service;

import lab1.model.Administrator;
import lab1.model.CreditCard;
import lab1.policy.BlockPolicy;

import java.util.List;

public class CreditControlService {

    private final List<BlockPolicy> policies;
    private final CardService cardService;

    public CreditControlService(List<BlockPolicy> policies, CardService cardService) {
        this.policies = policies;
        this.cardService = cardService;
    }

    public boolean inspect(Administrator administrator, CreditCard card) {

        for (BlockPolicy policy : policies) {
            if (policy.isViolated(card)) {
                cardService.block(card);
                return true;
            }
        }

        return false;
    }
}
