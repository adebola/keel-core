package io.factorialsystems.keel.account.internal;

import io.factorialsystems.keel.account.AccountService;
import io.factorialsystems.keel.account.command.OpenAccount;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
class AccountServiceImpl implements AccountService {

    @Override
    public UUID openAccount(OpenAccount command) {
        throw new UnsupportedOperationException("Account opening - to be implemented");
    }

    @Override
    public void assertPostingAllowed(UUID accountId) {
        throw new UnsupportedOperationException("Account state guard - to be implemented");
    }
}
