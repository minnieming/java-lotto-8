package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoTest {
    @Test
    @DisplayName("정상: 1~45 사이, 중복 없는 숫자 6개면 생성 성공")
    void 생성_성공() {
        List<Integer> nums = Arrays.asList(1, 5, 10, 20, 33, 45);
        Lotto lotto = new Lotto(nums);
        assertThat(lotto.getNumbers()).containsExactlyElementsOf(nums);
    }

    @Test
    @DisplayName("예외: 숫자 개수가 6개가 아니면 실패")
    void 개수_예외() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("6개");
    }

    @Test
    @DisplayName("예외: 숫자가 1~45 범위를 벗어나면 실패")
    void 범위_예외() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("예외: 중복 숫자가 있으면 실패")
    void 중복_예외() {
        assertThatThrownBy(() -> new Lotto(Arrays.asList(1, 1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }
}
