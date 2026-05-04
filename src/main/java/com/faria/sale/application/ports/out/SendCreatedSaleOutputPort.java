package com.faria.sale.application.ports.out;

import com.faria.sale.application.core.domain.Sale;
import com.faria.sale.application.core.domain.enums.SaleEvent;

public interface SendCreatedSaleOutputPort {

    void send(Sale sale, SaleEvent event);
}
