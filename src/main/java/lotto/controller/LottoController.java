package lotto.controller;

import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoOrchestrator;
import lotto.model.Result;
import lotto.view.Input;
import lotto.view.Output;

public class LottoController {

    private final Input input = new Input();
    private final Output output = new Output();
    private final LottoOrchestrator orchestrator = new LottoOrchestrator();

    public void runController() {
        // 1) 금액 입력
        int price = input.inputPrice();

        // 2) 금액으로 로또 발행 → 즉시 출력
        List<Lotto> tickets = orchestrator.generateTicketsByPrice(price);
        output.outputLottoTicket(tickets);

        // 3) 당첨번호/보너스 입력
        List<Integer> winningNumbers = input.inputLottoNumber();
        int bonusNumber = input.inputBonusNumber(winningNumbers);

        // 4) 결과 계산 → 출력
        Result result = orchestrator.evaluate(tickets, winningNumbers, bonusNumber, price);
        output.outputWinningResult(result, price);
    }
}
