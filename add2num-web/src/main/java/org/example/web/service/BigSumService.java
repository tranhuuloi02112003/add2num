package org.example.web.service;

import lombok.RequiredArgsConstructor;
import org.example.add2num.MyBigNumber;
import org.example.add2num.Step;
import org.example.web.dto.BigSumResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BigSumService {

    private final MyBigNumber myBigNumber;

    public BigSumResponse sum(String firstNumber, String secondNumber) {
        List<Step> steps = new ArrayList<>();
        String result = myBigNumber.sum(firstNumber, secondNumber, steps::add);
        List<String> lines = buildLines(steps);
        return new BigSumResponse(result, lines);
    }

    private List<String> buildLines(List<Step> steps) {
        List<String> lines = new ArrayList<>();

        for (Step s : steps) {
            if (s.carryIn() > 0) {
                lines.add(String.format(
                        "Bước %d: Lấy %d cộng với %d được %d. Cộng tiếp với nhớ %d được %d.",
                        s.step(), s.digit1(), s.digit2(), (s.digit1() + s.digit2()), s.carryIn(), s.sum()
                ));
            } else {
                lines.add(String.format(
                        "Bước %d: Lấy %d cộng với %d được %d.",
                        s.step(), s.digit1(), s.digit2(), s.sum()
                ));
            }

            if (s.step() == 1) {
                lines.add(String.format("\tLưu %d vào kết quả%s.",
                        s.resultDigit(), s.carryOut() > 0 ? " và nhớ " + s.carryOut() : ""));
            } else {
                lines.add(String.format("\tLưu %d vào kết quả được kết quả mới là \"%s\".",
                        s.resultDigit(), s.partial()));
                if (s.carryOut() > 0) {
                    lines.add(String.format("\tGhi nhớ %d.", s.carryOut()));
                }
            }
        }

        return lines;
    }
}
