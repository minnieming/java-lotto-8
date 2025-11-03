package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class CalculateRateTest {
    private final CalculateRate cr = new CalculateRate();

    static Stream<Object[]> rankCases() {
        return Stream.of(
                new Object[]{6, false, Rank.FIRST},
                new Object[]{5, true, Rank.SECOND},
                new Object[]{5, false, Rank.THIRD},
                new Object[]{4, false, Rank.FOURTH},
                new Object[]{3, false, Rank.FIFTH},
                new Object[]{2, false, Rank.MISS},
                new Object[]{0, false, Rank.MISS}
        );
    }

    @ParameterizedTest(name = "matched={0}, bonus={1} => {2}")
    @MethodSource("rankCases")
    @DisplayName("등수 계산 로직")
    void countRank(int matched, boolean bonus, Rank expected) {
        assertThat(cr.countRank(matched, bonus)).isEqualTo(expected);
    }

    @Test
    @DisplayName("상금 매핑 확인")
    void countPrize() {
        assertThat(cr.countPrize(Rank.FIRST)).isEqualTo(2_000_000_000L);
        assertThat(cr.countPrize(Rank.SECOND)).isEqualTo(30_000_000L);
        assertThat(cr.countPrize(Rank.MISS)).isZero();
    }

    @Test
    @DisplayName("수익률: 소수점 첫째 자리 반올림")
    void countRate_반올림() {
        BigDecimal r1 = cr.countRate(5000, 8000);     // 62.5%
        BigDecimal r2 = cr.countRate(1000000, 8000); // 12500.0%
        assertThat(r1).isEqualByComparingTo("62.5");
        assertThat(r2).isEqualByComparingTo("12500.0");
    }

    @Test
    @DisplayName("수익률: 지불금 0이면 0%")
    void countRate_0() {
        assertThat(cr.countRate(100, 0)).isEqualByComparingTo("0");
    }
}
