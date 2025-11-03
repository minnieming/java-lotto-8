package lotto.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(ErrorMessages.SIZE6);
        }
        validateRange(numbers);
        validateDuplicate(numbers);
    }

    private void validateRange(List<Integer> numbers) {
        for (int n : numbers) {
            if (n < 1 || n > 45) {
                throw new IllegalArgumentException(ErrorMessages.RANGE);
            }
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> set = new HashSet<>(numbers);
        if (set.size() != 6) {
            throw new IllegalArgumentException(ErrorMessages.DUPLICATE);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
