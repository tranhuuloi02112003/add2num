package org.example.add2num;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Consumer;

@Slf4j
public class MyBigNumber {
    public String sum(String firstNumber, String secondNumber) {
        return sum(firstNumber, secondNumber, null);
    }

    public String sum(String firstNumber, String secondNumber, Consumer<Step> onStep) {
        int index1 = firstNumber.length() - 1;
        int index2 = secondNumber.length() - 1;
        int carry  = 0;
        int step   = 1;

        StringBuilder resultRev = new StringBuilder();

        while (index1 >= 0 || index2 >= 0 || carry > 0) {
            int digit1 = (index1 >= 0) ? firstNumber.charAt(index1) - '0' : 0;
            int digit2 = (index2 >= 0) ? secondNumber.charAt(index2) - '0' : 0;

            int sum = digit1 + digit2 + carry;
            int resultDigit = sum % 10;
            int nextCarry   = sum / 10;

            resultRev.append(resultDigit);

            if (carry > 0) {
                log.info("Bước {}: Lấy {} cộng với {} được {}. Cộng tiếp với nhớ {} được {}.",
                        step, digit1, digit2, (digit1 + digit2), carry, sum);
            } else {
                log.info("Bước {}: Lấy {} cộng với {} được {}.", step, digit1, digit2, sum);
            }

            String currentResult = new StringBuilder(resultRev).reverse().toString();

            if (onStep != null){
                onStep.accept(new Step(step, digit1, digit2, carry, sum, resultDigit, nextCarry, currentResult));
            }

            if (step == 1) {
                log.info("\tLưu {} vào kết quả{}.",
                        resultDigit, nextCarry > 0 ? " và nhớ " + nextCarry : "");
            } else {
                log.info("\tLưu {} vào kết quả được kết quả mới là \"{}\"{}.",
                        resultDigit, currentResult, nextCarry > 0 ? " và nhớ " + nextCarry : "");
                if (nextCarry > 0) {
                    log.info("\tGhi nhớ {}.", nextCarry);
                }
            }

            carry = nextCarry;
            index1--;
            index2--;
            step++;
        }

        return new StringBuilder(resultRev).reverse().toString();
    }
}
