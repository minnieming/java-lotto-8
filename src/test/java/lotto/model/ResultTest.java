package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ResultTest {

    private static final Function<Rank, Long> prizeFn = Rank::prize;

    private static final BiFunction<Long, Integer, BigDecimal> rateFn = (totalPrize, paid) -> {
        if (paid == 0) return BigDecimal.ZERO;
        return new BigDecimal(totalPrize)
                .divide(new BigDecimal(paid), 6, java.math.RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"))
                .setScale(1, java.math.RoundingMode.HALF_UP);
    };

    @Test
    @DisplayName("초기 상태는 모든 Rank의 카운트가 0이다")
    void 초기_상태_검증() {
        Result result = new Result();
        Map<Rank, Integer> counts = result.getCounts();

        for (Rank rank : Rank.values()) {
            assertThat(counts.get(rank))
                    .as(rank.name() + " 초기 카운트는 0이어야 함")
                    .isNotNull()
                    .isZero();
        }

        assertThat(result.getTotalPrize()).isZero();
        assertThat(result.getRate()).isEqualByComparingTo(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("accumulate()는 MISS와 null을 제외하고 Rank를 누적한다")
    void accumulate_동작_검증() {
        Result result = new Result();

        result.accumulate(Rank.FIFTH);
        result.accumulate(Rank.FIFTH);
        result.accumulate(Rank.THIRD);
        result.accumulate(Rank.MISS);
        result.accumulate(null);

        Map<Rank, Integer> counts = result.getCounts();

        assertThat(counts.get(Rank.FIFTH)).isEqualTo(2);
        assertThat(counts.get(Rank.THIRD)).isEqualTo(1);
        assertThat(counts.get(Rank.MISS)).isZero();
    }

    @Test
    @DisplayName("finalizePrize()는 각 Rank의 상금 * 개수 합으로 totalPrize를 계산한다")
    void finalizePrize_검증() {
        Result result = new Result();

        result.accumulate(Rank.FIRST);
        result.accumulate(Rank.THIRD);
        result.accumulate(Rank.THIRD);
        result.accumulate(Rank.FIFTH);

        result.finalizePrize(prizeFn);

        long expected = Rank.FIRST.prize()
                + Rank.THIRD.prize() * 2
                + Rank.FIFTH.prize();

        assertThat(result.getTotalPrize()).isEqualTo(expected);
    }

    @Test
    @DisplayName("finalizeRate()는 totalPrize와 paid 금액을 기반으로 수익률을 계산한다")
    void finalizeRate_검증() {
        Result result = new Result();

        // 4등 1장, 5등 2장
        result.accumulate(Rank.FOURTH);
        result.accumulate(Rank.FIFTH);
        result.accumulate(Rank.FIFTH);

        result.finalizePrize(prizeFn);

        int paid = 5000;
        result.finalizeRate(rateFn, paid);

        BigDecimal expectedRate = rateFn.apply(result.getTotalPrize(), paid);
        assertThat(result.getRate()).isEqualByComparingTo(expectedRate);
    }

    @Test
    @DisplayName("통합 테스트: 누적 → 총상금 → 수익률 흐름 전체")
    void 통합_흐름_테스트() {
        Result result = new Result();

        result.accumulate(Rank.SECOND);
        result.accumulate(Rank.FOURTH);
        result.accumulate(Rank.FIFTH);
        result.accumulate(Rank.MISS);

        result.finalizePrize(prizeFn);

        int paid = 10000;
        result.finalizeRate(rateFn, paid);

        long expectedPrize = Rank.SECOND.prize()
                + Rank.FOURTH.prize()
                + Rank.FIFTH.prize();

        BigDecimal expectedRate = rateFn.apply(expectedPrize, paid);

        assertThat(result.getTotalPrize()).isEqualTo(expectedPrize);
        assertThat(result.getRate()).isEqualByComparingTo(expectedRate);
    }

}
