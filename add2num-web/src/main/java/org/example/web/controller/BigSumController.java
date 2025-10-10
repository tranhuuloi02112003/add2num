package org.example.web.controller;

import lombok.RequiredArgsConstructor;
import org.example.web.dto.BigSumResponse;
import org.example.web.dto.FormRequest;
import org.example.web.service.BigSumService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class BigSumController {

    private final BigSumService bigSumService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("form", new FormRequest());
        return "index";
    }

    @PostMapping("/sum")
    public String sum(@ModelAttribute("form") FormRequest request, Model model) {
        BigSumResponse rs = bigSumService.sum(request.getFirstNumber(), request.getSecondNumber());
        model.addAttribute("result", rs.result());
        model.addAttribute("lines", rs.lines());
        return "index";
    }
}
