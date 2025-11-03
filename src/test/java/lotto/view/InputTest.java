package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputTest {
    private static final InputStream ORIGINAL_IN = System.in;

    private void setIn(String raw) {
        // 기존 Scanner 정리 후 입력 교체
        Console.close();
        System.setIn(new ByteArrayInputStream(raw.getBytes(StandardCharsets.UTF_8)));
    }

    @AfterEach
    void tearDown() {
        // 매 테스트 종료 시 Scanner/Stream 원복
        Console.close();
        System.setIn(ORIGINAL_IN);
    }

    @Test
    @DisplayName("한 줄 입력을 readLine()으로 정상적으로 읽는다")
    void 콘솔입력_정상작동() {
        setIn("8000\n");

        String result = Console.readLine();

        assertThat(result).isEqualTo("8000");
    }

    @Test
    @DisplayName("여러 줄 입력을 순서대로 읽는다")
    void 여러줄_입력_순서대로() {
        setIn(String.join("\n",
                "8000",
                "1,2,3,4,5,6",
                "7",
                "" // 마지막 개행 확보
        ));

        String price = Console.readLine();
        String winning = Console.readLine();
        String bonus = Console.readLine();

        assertThat(price).isEqualTo("8000");
        assertThat(winning).isEqualTo("1,2,3,4,5,6");
        assertThat(bonus).isEqualTo("7");
    }

    @Test
    @DisplayName("빈 줄 입력은 빈 문자열로 읽힌다(예외 없음)")
    void 빈줄_입력_예외없음() {
        setIn("\n");

        String result = Console.readLine();

        assertThat(result).isEmpty();
    }
}