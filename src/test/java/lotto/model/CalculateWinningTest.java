package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculateWinningTest {
    private final CalculateWinning cw = new CalculateWinning();

    @Test
    @DisplayName("일치 개수 계산")
    void matchLottoNumber() {
        List<Integer> ticket = List.of(1, 2, 3, 10, 20, 30);
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThat(cw.matchLottoNumber(ticket, winning)).isEqualTo(3);
    }

    @Test
    @DisplayName("보너스 번호 일치 여부")
    void matchBonusNumber() {
        List<Integer> ticket = List.of(10, 11, 12, 13, 14, 15);
        assertThat(cw.matchBonusNumber(ticket, 11)).isTrue();
        assertThat(cw.matchBonusNumber(ticket, 7)).isFalse();
    }

    @Test
    @DisplayName("3개 이상 일치한 티켓 개수 세기")
    void countWinningLotto() {
        List<Lotto> tickets = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 10, 20, 30)),
                new Lotto(List.of(40, 41, 42, 43, 44, 45))
        );
        List<Integer> winning = List.of(1, 2, 3, 4, 5, 6);
        assertThat(cw.countWinningLotto(tickets, winning)).isEqualTo(2);
    }
}
