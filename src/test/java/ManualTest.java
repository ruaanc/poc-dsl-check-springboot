import com.example.ecommerce.utils.CpfUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ManualTest {
    @Test
    void shouldFormatCpfCorrectly() {

        String input = "12345678901";
        String expected = "123.456.789-01";

        String result = CpfUtil.formatCPF(input);

        assertEquals(expected, result);
    }
}
