package lotto.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculateRate {
    public Rank countRank(int matched, boolean bonusMatch) {
        if (matched == 6) {
            return Rank.FIRST;
        }
        if (matched == 5 && bonusMatch) {
            return Rank.SECOND;
        }
        if (matched == 5) {
            return Rank.THIRD;
        }
        if (matched == 4) {
            return Rank.FOURTH;
        }
        if (matched == 3) {
            return Rank.FIFTH;
        }
        return Rank.MISS;
    }

    public long countPrize(Rank rank) {
        return rank.prize();
    }

    public BigDecimal countRate(long totalPrize, int paid) {
        if (paid == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal rate = new BigDecimal(totalPrize)
                .divide(new BigDecimal(paid), 6, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
        return rate.setScale(1, RoundingMode.HALF_UP);
    }
}
