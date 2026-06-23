package ua.edu.ukma;

public interface AuditLogger {
    void logSuccess(String fromId, String toId, double amount);
    void logFailure(String fromId, String toId, String reason);
}