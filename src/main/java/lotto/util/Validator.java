package lotto.util;

public class Validator {
    public static void validateAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금 1,000 단위 이어야 합니다.");
        }
    }
}
