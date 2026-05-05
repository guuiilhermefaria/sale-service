package com.faria.sale.application.ports.in;

import com.faria.sale.application.core.domain.Sale;

public interface CancelSaleInputPort {

    void cancel(Sale sale);
}
