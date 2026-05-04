package com.faria.sale.application.core.usecase;

import com.faria.sale.application.core.domain.Sale;
import com.faria.sale.application.ports.in.FindSaleByIdInputPort;
import com.faria.sale.application.ports.out.FindSaleByidOutputPort;

public class FindSaleByIdUseCase implements FindSaleByIdInputPort {

    private final FindSaleByidOutputPort findSaleByidOutputPort;

    public FindSaleByIdUseCase(FindSaleByidOutputPort findSaleByidOutputPort) {
        this.findSaleByidOutputPort = findSaleByidOutputPort;
    }

    @Override
    public Sale find(final Integer id) {
        return findSaleByidOutputPort.find(id).orElseThrow(() -> new RuntimeException("Sale não encontrada!"));
    }
}
