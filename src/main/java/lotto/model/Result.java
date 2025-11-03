package lotto.model;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;

public class Result {
    private final Map<Rank, Integer> counts = new EnumMap<>(Rank.class);
    private long totalPrize = 0;
    private BigDecimal rate = BigDecimal.ZERO;

    public Result() {
        for (Rank r : Rank.values()) {
            counts.put(r, 0);
        }
    }

    public void accumulate(Rank rank) {
        if (rank == null || rank == Rank.MISS) {
            return;
        }
        counts.put(rank, counts.get(rank) + 1);
    }

    public void finalizePrize(Function<Rank, Long> prizeFn) {
        long sum = 0;
        for (Map.Entry<Rank, Integer> e : counts.entrySet()) {
            sum += prizeFn.apply(e.getKey()) * e.getValue();
        }
        totalPrize = sum;
    }

    public void finalizeRate(java.util.function.BiFunction<Long, Integer, BigDecimal> rateFn, int paid) {
        rate = rateFn.apply(totalPrize, paid);
    }

    public Map<Rank, Integer> getCounts() { return counts; }
    public long getTotalPrize() { return totalPrize; }

    public BigDecimal getRate() { return rate; }
}
