package lotto.view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import lotto.util.Parser;
import lotto.util.Validator;

public class InputView {
    private final BufferedReader br;

    public InputView() {
        this(new BufferedReader(new InputStreamReader(System.in)));
    }

    public InputView(BufferedReader br) {
        this.br = br;
    }

    public int readLottoAmount() throws IOException {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = br.readLine();
                int amount = Parser.parseInt(input);
                Validator.validateAmount(amount);
                return amount / 1000;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
