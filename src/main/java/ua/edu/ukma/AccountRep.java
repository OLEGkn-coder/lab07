package ua.edu.ukma;

import java.util.Optional;
public interface AccountRep {
    Optional<Account> findById(String id);
    void save(Account account);
}
