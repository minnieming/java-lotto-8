package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CalculateWinning {
    public int matchLottoNumber(List<Integer> ticket, List<Integer> winning) {
        Set<Integer> winSet = new HashSet<>(winning);
        int count = 0;
        for (int n : ticket) {
            if (winSet.contains(n)) {
                count++;
            }
        }
        return count;
    }

    public boolean matchBonusNumber(List<Integer> ticket, int bonus) {
        return ticket.contains(bonus);
    }

    public int countWinningLotto(List<Lotto> tickets, List<Integer> winning) {
        int total = 0;
        for (Lotto t : tickets) {
            int matched = matchLottoNumber(t.getNumbers(), winning);
            if (matched >= 3) {
                total++;
            }
        }
        return total;
    }
}
