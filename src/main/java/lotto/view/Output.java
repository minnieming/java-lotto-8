package lotto.view;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lotto.model.CalculateRate;
import lotto.model.Lotto;
import lotto.model.Rank;
import lotto.model.Result;

public class Output {
    public void outputLottoTicket(List<Lotto> tickets) {
        System.out.println();
        System.out.println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            System.out.println(t.getNumbers());
        }
    }

    public void outputWinningResult(Result result, int paid) {
        CalculateRate rateCalc = new CalculateRate();
        BigDecimal rate = rateCalc.countRate(result.getTotalPrize(), paid);

        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<Rank, Integer> cnt = result.getCounts();
        printLine(Rank.FIFTH, cnt.get(Rank.FIFTH));
        printLine(Rank.FOURTH, cnt.get(Rank.FOURTH));
        printLine(Rank.THIRD, cnt.get(Rank.THIRD));
        printLine(Rank.SECOND, cnt.get(Rank.SECOND));
        printLine(Rank.FIRST, cnt.get(Rank.FIRST));

        System.out.println("총 수익률은 " + rate + "%입니다.");
    }

    private void printLine(Rank rank, int count) {
        String label = rank.label();
        if (label.isEmpty()) {
            return;
        }
        System.out.println(formatLine(label, rank.prize(), count));
    }

    private String formatLine(String label, long prize, int count) {
        return label + " (" + formatMoney(prize) + "원) - " + count + "개";
    }

    private String formatMoney(long money) {
        return String.format("%,d", money);
    }
}
