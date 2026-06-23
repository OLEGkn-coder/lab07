package ua.edu.ukma;
import java.util.Optional;

public class TransferService {
    private final AccountRep repository;
    private final Tax tax;
    private final AuditLogger auditLogger;

    public TransferService(AccountRep repository, Tax tax, AuditLogger auditLogger) {
        this.repository = repository;
        this.tax = tax;
        this.auditLogger = auditLogger;
    }

    public boolean transfer(String fromId, String toId, double amount) {
        Optional<Account> fromOpt = repository.findById(fromId);
        Optional<Account> toOpt = repository.findById(toId);
            if (fromOpt.isEmpty() || toOpt.isEmpty()) {
                auditLogger.logFailure(fromId, toId, "Account not found");
                return false;
            }
        Account from = fromOpt.get();
        Account to = toOpt.get();
        double Tax = tax.calculate(amount);
        double total = amount + Tax;
            if (from.getBalance() < total) {
                auditLogger.logFailure(fromId, toId, "Error");
                return false;
            }
        from.setBalance(from.getBalance() - total);
        to.setBalance(to.getBalance() + amount);
        repository.save(from);
        repository.save(to);
        auditLogger.logSuccess(fromId, toId, amount);

        return true;
    }
}