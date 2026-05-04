package com.faria.sale.config.usecase;

import com.faria.sale.application.core.usecase.FindSaleByIdUseCase;
import com.faria.sale.application.ports.out.FindSaleByidOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FindSaleByIdConfig {

    @Bean
    public FindSaleByIdUseCase findSaleByIdUseCase(FindSaleByidOutputPort findSaleByidOutputPort) {
        return new FindSaleByIdUseCase(findSaleByidOutputPort);
    }
}
