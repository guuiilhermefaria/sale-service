package com.faria.sale.adapters.in.consumer;

import com.faria.sale.adapters.out.message.SaleMessage;
import com.faria.sale.application.core.domain.enums.SaleEvent;
import com.faria.sale.application.core.usecase.FinalizeSaleUseCase;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReceiveSaleToFinalizeConsumer {

    @Autowired
    private FinalizeSaleUseCase finalizeSaleUseCase;

    @KafkaListener(topics = "tp-saga-sale", groupId = "sale-finalize")
    public void receive(SaleMessage saleMessage) {
        if(SaleEvent.VALIDATED_PAYMENT.equals(saleMessage.getEvent())){
            log.info("Finalizando a venda...");
            finalizeSaleUseCase.finalize(saleMessage.getSale());
            log.info("Venda finalizada com sucesso!");
        }
    }
}
