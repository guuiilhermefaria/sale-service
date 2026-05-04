package com.faria.sale.application.ports.out;

import com.faria.sale.application.core.domain.Sale;

public interface SaveSaleOutputPort {
    Sale save(Sale sale);
}
