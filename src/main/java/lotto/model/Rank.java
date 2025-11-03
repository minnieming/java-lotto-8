package lotto.model;

public enum Rank {
    FIRST(6, false, 2_000_000_000L, "6개 일치"),
    SECOND(5, true, 30_000_000L, "5개 일치, 보너스 볼 일치"),
    THIRD(5, false, 1_500_000L, "5개 일치"),
    FOURTH(4, false, 50_000L, "4개 일치"),
    FIFTH(3, false, 5_000L, "3개 일치"),
    MISS(0, false, 0L, "");

    private final int matchCount;
    private final boolean bonusRequired;
    private final long prize;
    private final String label;

    Rank(int matchCount, boolean bonusRequired, long prize, String label) {
        this.matchCount = matchCount;
        this.bonusRequired = bonusRequired;
        this.prize = prize;
        this.label = label;
    }

    public int matchCount() { return matchCount; }
    public boolean bonusRequired() { return bonusRequired; }
    public long prize() { return prize; }
    public String label() { return label; }
}
