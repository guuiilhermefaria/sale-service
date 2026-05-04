package com.faria.sale.application.ports.in;

import com.faria.sale.application.core.domain.Sale;

public interface CreateSaleInputPort {

    void create(Sale sale);
}
