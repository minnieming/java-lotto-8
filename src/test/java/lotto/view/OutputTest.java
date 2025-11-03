package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputTest {
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @AfterEach
    void restoreSystemOut() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("System.out.println()이 정상적으로 캡처된다")
    void 콘솔출력_캡처() {
        // given
        System.setOut(new PrintStream(outContent));

        // when
        System.out.println("로또 테스트 출력");

        // then
        String result = outContent.toString();
        assertThat(result).contains("로또 테스트 출력");
    }

    @Test
    @DisplayName("여러 줄 출력이 줄바꿈 문자로 구분되어 캡처된다")
    void 여러줄_출력_캡처() {
        // given
        System.setOut(new PrintStream(outContent));

        // when
        System.out.println("첫 줄");
        System.out.println("둘째 줄");

        // then
        String result = outContent.toString();
        assertThat(result).contains("첫 줄");
        assertThat(result).contains("둘째 줄");
        assertThat(result.split(System.lineSeparator()).length).isGreaterThanOrEqualTo(2);
    }

    @Test
    @DisplayName("빈 출력 상태에서도 예외 없이 캡처 가능")
    void 빈출력_정상() {
        // given
        System.setOut(new PrintStream(outContent));

        // when
        // 출력 없음

        // then
        assertThat(outContent.toString()).isEmpty();
    }
}