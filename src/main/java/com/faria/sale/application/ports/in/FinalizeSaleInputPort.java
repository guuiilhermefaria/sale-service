package com.faria.sale.application.ports.in;

import com.faria.sale.application.core.domain.Sale;

public interface FinalizeSaleInputPort {

    void finalize(Sale sale);
}
