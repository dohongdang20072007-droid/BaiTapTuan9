import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {
    // Khởi tạo Logger của Logback
    private static final Logger logger = LoggerFactory.getLogger(MathUtilsTest.class);

    @Test
    void testLoggingAndMath() {
        logger.info("Đang chạy bài test với JUnit 5 và Logback...");
        int result = 5 + 5;

        // Thay vì System.out.println, ta dùng logger
        logger.debug("Kết quả phép cộng là: {}", result);

        assertEquals(10, result, "Phép cộng phải ra 10");
    }
}