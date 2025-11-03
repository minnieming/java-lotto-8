package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoNumber {

    public List<Integer> randomLottoNumber() {
        return new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }

    public int randomBonusNumber() {
        return Randoms.pickNumberInRange(1, 45);
    }

    public int buyLottoTicket(int price) {
        if (price <= 0 || price % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessages.PRICE_POSITIVE);
        }
        return price / 1000;
    }

    public List<Integer> ascNumber(List<Integer> numbers) {
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return copy;
    }
}
