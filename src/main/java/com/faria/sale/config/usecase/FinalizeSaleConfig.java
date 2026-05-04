package com.faria.sale.config.usecase;

import com.faria.sale.adapters.out.SaveSaleAdapter;
import com.faria.sale.application.core.usecase.FinalizeSaleUseCase;
import com.faria.sale.application.core.usecase.FindSaleByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FinalizeSaleConfig {

    @Bean
    public FinalizeSaleUseCase finalizeSaleUseCase(FindSaleByIdUseCase findSaleByIdInputPort,
                                                   SaveSaleAdapter saveSaleAdapter) {
        return new FinalizeSaleUseCase(findSaleByIdInputPort, saveSaleAdapter);
    }
}
