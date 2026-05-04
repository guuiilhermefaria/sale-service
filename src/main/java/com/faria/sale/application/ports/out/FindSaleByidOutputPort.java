package com.faria.sale.application.ports.out;

import com.faria.sale.application.core.domain.Sale;

import java.util.Optional;

public interface FindSaleByidOutputPort {

    Optional<Sale> find(final Integer id);
}
