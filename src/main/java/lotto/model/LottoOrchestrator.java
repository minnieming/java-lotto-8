package lotto.model;


import java.util.ArrayList;
import java.util.List;
import lotto.view.Input;
import lotto.view.Output;

public class LottoOrchestrator {
    private final LottoNumber lottoNumber = new LottoNumber();
    private final CalculateWinning calculateWinning = new CalculateWinning();
    private final CalculateRate calculateRate = new CalculateRate();

    /** I/O 없음: 금액으로 장수 계산 후 티켓 생성만 수행 */
    public List<Lotto> generateTicketsByPrice(int price) {
        int ticketCount = lottoNumber.buyLottoTicket(price);
        List<Lotto> tickets = new ArrayList<>(ticketCount);
        for (int i = 0; i < ticketCount; i++) {
            // 번호 생성 → 정렬 → Lotto 객체화
            List<Integer> numbers = lottoNumber.ascNumber(lottoNumber.randomLottoNumber());
            tickets.add(new Lotto(numbers));
        }
        return tickets;
    }

    /** I/O 없음: 발행된 티켓과 당첨정보로 통계/수익률 계산 */
    public Result evaluate(List<Lotto> tickets, List<Integer> winning, int bonus, int price) {
        Result result = new Result();
        for (Lotto ticket : tickets) {
            int match = calculateWinning.matchLottoNumber(ticket.getNumbers(), winning);
            boolean bonusMatch = calculateWinning.matchBonusNumber(ticket.getNumbers(), bonus);
            Rank rank = calculateRate.countRank(match, bonusMatch);
            result.accumulate(rank);
        }
        result.finalizePrize(calculateRate::countPrize);
        result.finalizeRate(calculateRate::countRate, price);
        return result;
    }
}
