package lotto.util;

public class Parser {
    public static int parseInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(("[ERROR] 정수를 입력해 주세요."));
        }
    }
}
