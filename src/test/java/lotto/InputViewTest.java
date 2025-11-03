package lotto;


import static org.assertj.core.api.Assertions.assertThat;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import lotto.view.InputView;
import org.junit.jupiter.api.Test;

class InputViewTest {
    @Test
    void 잘못된_금액_입력시_에러메시지_출력된다() throws IOException {
        String input = "1500\n1000\n";
        BufferedReader br = new BufferedReader(new StringReader(input));
        InputView inputView = new InputView(br);

        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outStream));

        int amount = inputView.readLottoAmount();

        System.setOut(originalOut);
        String consoleOutput = outStream.toString();

        assertThat(amount).isEqualTo(1);
        assertThat(consoleOutput).contains("[ERROR]");
        assertThat(consoleOutput).contains("구입금액을 입력해 주세요.");
    }

    @Test
    void 정상_입력시_로또_수량을_반환한다() throws IOException {
        String input = "8000\n";
        BufferedReader br = new BufferedReader(new StringReader(input));
        InputView inputView = new InputView(br);

        int amount = inputView.readLottoAmount();

        assertThat(amount).isEqualTo(8);
    }

}