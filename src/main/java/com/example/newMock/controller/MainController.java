package com.example.newMock.controller;

import com.example.newMock.model.RequestDTO;
import com.example.newMock.model.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class MainController {

    private final Logger log = LoggerFactory.getLogger(MainController.class);

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseDTO postBalances(@RequestBody RequestDTO requestDTO) {
        log.info("Получен запрос: {}", requestDTO);

        String clientId = requestDTO.getClientId();
        String firstDigit = clientId.substring(0, 1);

        String currency;
        BigDecimal maxLimit;

        switch (firstDigit) {
            case "8":
                currency = "US";
                maxLimit = new BigDecimal("2000.00");
                break;
            case "9":
                currency = "EU";
                maxLimit = new BigDecimal("1000.00");
                break;
            default:
                currency = "RUB";
                maxLimit = new BigDecimal("10000.00");
        }

        BigDecimal randomBalance = generateRandomBalance(maxLimit);

        ResponseDTO response = new ResponseDTO();
        response.setRqUID(requestDTO.getRqUID());
        response.setClientId(clientId);
        response.setAccount(requestDTO.getAccount());
        response.setCurrency(currency);
        response.setBalance(randomBalance);
        response.setMaxLimit(maxLimit);

        log.info("Формируем ответ: {}", response);
        return response;
    }

    private BigDecimal generateRandomBalance(BigDecimal maxLimit) {
        double max = maxLimit.doubleValue();
        double random = ThreadLocalRandom.current().nextDouble(0, max);
        return BigDecimal.valueOf(random);
    }
}
