package ua.edu.ukma;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class TaxTest {
    private final Tax tax = new Tax();

    @Test
    void test01() {
        double result = tax.calculate(500);
        assertThat(result).isGreaterThanOrEqualTo(0);
    }

    @Test
    void test02() {
        assertThat(tax.calculate(50)).isEqualTo(0.0);
        assertThat(tax.calculate(100)).isEqualTo(0.0);
        assertThat(tax.calculate(500)).isEqualTo(5.0);
        assertThat(tax.calculate(1000)).isEqualTo(10.0);
        assertThat(tax.calculate(2000)).isEqualTo(40.0);
    }
}