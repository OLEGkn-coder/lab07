package ua.edu.ukma;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {
    @Mock
    private AccountRep rep;
    @Mock
    private Tax tax;
    @Mock
    private AuditLogger auditLogger;
    @InjectMocks
    private TransferService transferService;

    @Test
    void successful() {
        Account from = new Account("A", 1000);
        Account to = new Account("B", 200);
        when(rep.findById("A")).thenReturn(Optional.of(from));
        when(rep.findById("B")).thenReturn(Optional.of(to));
        when(tax.calculate(500)).thenReturn(5.0);

        boolean result = transferService.transfer("A", "B", 500);

        SoftAssertions soft = new SoftAssertions();
        soft.assertThat(result).isTrue();
        soft.assertThat(from.getBalance()).isEqualTo(495.0);
        soft.assertThat(to.getBalance()).isEqualTo(700.0);
        soft.assertAll();
        verify(rep, times(2)).save(any(Account.class));
        verify(auditLogger).logSuccess("A", "B", 500);
    }

    @Test
    void NotFound() {
        when(rep.findById("A")).thenReturn(Optional.empty());
        when(rep.findById("B")).thenReturn(Optional.of(new Account("B", 100)));

        boolean result = transferService.transfer("A", "B", 50);

        assertThat(result).isFalse();
        verify(rep, never()).save(any(Account.class));
        verify(auditLogger).logFailure("A", "B", "Account not found");
    }

    @Test
    void Error() {
        Account from = new Account("A", 50);
        Account to = new Account("B", 100);
        when(rep.findById("A")).thenReturn(Optional.of(from));
        when(rep.findById("B")).thenReturn(Optional.of(to));
        when(tax.calculate(200)).thenReturn(2.0);

        boolean result = transferService.transfer("A", "B", 200);

        assertThat(result).isFalse();
        verify(auditLogger).logFailure("A", "B", "Error");
    }

    @Test
    void AssertJ(){
        List<String> reasons = List.of("Account not found", "Error", "OK");
        assertThat(reasons)
                .hasSize(3)
                .contains("OK", "Error")
                .doesNotContain("Timeout");
    }
}