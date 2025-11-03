package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.model.ErrorMessages;

public class Input {
    public int inputPrice() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String line = Console.readLine().trim();
                int price = parsePositiveInt(line);
                validateUnit(price);
                return price;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public List<Integer> inputLottoNumber() {
        while (true) {
            try {
                System.out.println("\n당첨 번호를 입력해 주세요.");
                String line = Console.readLine().trim();
                List<Integer> numbers = parseNumbers(line);
                validateSixUniqueInRange(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int inputBonusNumber(List<Integer> winning) {
        while (true) {
            try {
                System.out.println("\n보너스 번호를 입력해 주세요.");
                String line = Console.readLine().trim();
                int num = parsePositiveInt(line);
                validateRange(num);
                validateNotContained(num, winning);
                return num;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 세분화 한 메서드
    private int parsePositiveInt(String line) {
        try {
            int n = Integer.parseInt(line);
            if (n <= 0) {
                throw new IllegalArgumentException(ErrorMessages.POSITIVE);
            }
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.NAN);
        }
    }

    private void validateUnit(int price) {
        if (price % 1000 != 0) {
            throw new IllegalArgumentException(ErrorMessages.PRICE_UNIT);
        }
    }

    private List<Integer> parseNumbers(String line) {
        String[] parts = line.split(",");
        List<Integer> nums = new ArrayList<>();
        for (String p : parts) {
            nums.add(parsePositiveInt(p.trim()));
        }
        return nums;
    }

    private void validateSixUniqueInRange(List<Integer> nums) {
        if (nums.size() != 6) {
            throw new IllegalArgumentException(ErrorMessages.SIZE6);
        }
        Set<Integer> set = new HashSet<>(nums);
        if (set.size() != 6) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE);
        }
        for (int n : nums) {
            validateRange(n);
        }
    }

    private void validateRange(int n) {
        if (n < 1 || n > 45) {
            throw new IllegalArgumentException(ErrorMessages.RANGE);
        }
    }

    private void validateNotContained(int bonus, List<Integer> winning) {
        if (winning.contains(bonus)) {
            throw new IllegalArgumentException(ErrorMessages.BONUS_DUP);
        }
    }
}
