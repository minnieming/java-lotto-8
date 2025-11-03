package lotto.model;

public class ErrorMessages {
    private ErrorMessages() {}
    public static final String RANGE = "[ERROR] 번호는 1부터 45 사이여야 합니다.";
    public static final String DUPLICATE = "[ERROR] 번호는 중복될 수 없습니다.";
    public static final String SIZE6 = "[ERROR] 당첨 번호는 정확히 6개여야 합니다.";
    public static final String BONUS_DUP = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    public static final String PRICE_UNIT = "[ERROR] 구입 금액은 1,000원 단위여야 합니다.";
    public static final String POSITIVE = "[ERROR] 양의 정수만 입력할 수 있습니다.";
    public static final String NAN = "[ERROR] 숫자를 입력해 주세요.";
    public static final String PRICE_POSITIVE = "[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.";
}
