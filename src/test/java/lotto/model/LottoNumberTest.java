package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoNumberTest {

    LottoNumber lottoNumber = new LottoNumber();

    // randomLottoNumber()
    @Test
    @DisplayName("무작위로 6개의 로또 번호를 뽑는 기능: 개수=6, 범위=1~45, 중복X")
    void 무작위_6개_로또번호() {
        LottoNumber lottoNumber = new LottoNumber();

        // when
        List<Integer> result = lottoNumber.randomLottoNumber();

        // then
        assertThat(result).hasSize(6);
        assertThat(result).allMatch(num -> num >= 1 && num <= 45);

        Set<Integer> distinct = new HashSet<>(result);
        assertThat(distinct).hasSize(6); // 중복 없음
    }

    // 숫자 유효성 검증은 Lotto 생성자가 담당한다.
    @Test
    @DisplayName("중복되는 숫자가 포함되면 Lotto 생성자에서 예외")
    void 중복_숫자() {
        List<Integer> error = List.of(1, 2, 3, 3, 5, 6);
        assertThatThrownBy(() -> new Lotto(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("중복");
    }

    @Test
    @DisplayName("1~45 외 숫자가 포함되면 Lotto 생성자에서 예외")
    void 범위_이외의_숫자() {
        List<Integer> error1 = List.of(0, 1, 2, 3, 4, 5);
        List<Integer> error2 = List.of(1, 2, 3, 4, 5, 46);

        assertThatThrownBy(() -> new Lotto(error1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1부터 45");

        assertThatThrownBy(() -> new Lotto(error2))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("로또 번호에 음수가 있으면 Lotto 생성자에서 예외")
    void 로또_번호_음수가_있는_경우() {
        List<Integer> error = List.of(1, 2, -3, 4, 5, 6);
        assertThatThrownBy(() -> new Lotto(error))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("1부터 45");
    }

    @Test
    @DisplayName("로또 번호가 6개보다 적거나 많으면 Lotto 생성자에서 예외")
    void 로또_번호_개수_오류() {
        List<Integer> tooFew = List.of(1, 2, 3, 4, 5);
        List<Integer> tooMany = List.of(1, 2, 3, 4, 5, 6, 7);

        assertThatThrownBy(() -> new Lotto(tooFew))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6개");

        assertThatThrownBy(() -> new Lotto(tooMany))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessageContaining("6개");
    }

    // randomBonusNumber()
    @Test
    @DisplayName("보너스 번호를 뽑는 기능: 1~45 범위")
    void 보너스_번호_뽑기() {
        LottoNumber lottoNumber = new LottoNumber();
        int result = lottoNumber.randomBonusNumber();
        assertThat(result).isBetween(1, 45);
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 일치하는지 여부는 매칭 로직으로 검증(예외는 Input에서 처리)")
    void 로또번호_보너스번호_중복_행동검증() {
        CalculateWinning cw = new CalculateWinning();
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);

        int bonusDup = 5;
        int bonusNotDup = 45;

        assertThat(cw.matchBonusNumber(winning, bonusDup)).isTrue();
        assertThat(cw.matchBonusNumber(winning, bonusNotDup)).isFalse();
    }

    // buyLottoTicket
    @Test
    @DisplayName("buyLottoTicket: 1,000원 단위 금액을 장수로 정확히 환산")
    void buyLottoTicket_정상_계산() {
        assertThat(lottoNumber.buyLottoTicket(1_000)).isEqualTo(1);
        assertThat(lottoNumber.buyLottoTicket(8_000)).isEqualTo(8);
        assertThat(lottoNumber.buyLottoTicket(14_000)).isEqualTo(14);
    }

    @ParameterizedTest(name = "잘못된 금액: {0}")
    @ValueSource(ints = {0, -1_000, 999, 1_001, 1_500})
    @DisplayName("buyLottoTicket: 1,000원 단위/양수 위반 시 예외")
    void buyLottoTicket_예외(int price) {
        assertThatThrownBy(() -> lottoNumber.buyLottoTicket(price))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    // ascNumber
    @Test
    @DisplayName("ascNumber: 오름차순으로 정렬된 새 리스트를 반환")
    void ascNumber_오름차순() {
        List<Integer> given = List.of(45, 1, 33, 5, 20, 10);
        List<Integer> sorted = lottoNumber.ascNumber(given);

        assertThat(sorted).containsExactly(1, 5, 10, 20, 33, 45);
    }

    @Test
    @DisplayName("ascNumber: 원본 리스트는 변경하지 않음(방어적 복사)")
    void ascNumber_원본_불변() {
        List<Integer> original = new ArrayList<>(List.of(7, 3, 12, 1, 9, 5));
        List<Integer> copy = new ArrayList<>(original);

        List<Integer> sorted = lottoNumber.ascNumber(original);

        // 원본은 그대로
        assertThat(original).containsExactlyElementsOf(copy);

        // 반환 리스트는 정렬되어 있고, 원본과 다른 인스턴스
        assertThat(sorted).containsExactly(1, 3, 5, 7, 9, 12);
        assertThat(sorted).isNotSameAs(original);
    }


    // randomLottoNumber / andomBonusNumber (샘플링 검증)
    @Test
    @DisplayName("randomLottoNumber: 여러 번 샘플링해도 개수=6 / 범위 / 중복 조건 만족")
    void randomLottoNumber_포맷_여러번() {
        for (int i = 0; i < 100; i++) {
            List<Integer> nums = lottoNumber.randomLottoNumber();
            assertThat(nums).hasSize(6);
            assertThat(nums).allMatch(n -> n >= 1 && n <= 45);

            Set<Integer> distinct = new HashSet<>(nums);
            assertThat(distinct).hasSize(6);
        }
    }

    @Test
    @DisplayName("randomBonusNumber: 여러 번 뽑아도 1~45 범위")
    void randomBonusNumber_여러번() {
        for (int i = 0; i < 100; i++) {
            int b = lottoNumber.randomBonusNumber();
            assertThat(b).isBetween(1, 45);
        }
    }
}