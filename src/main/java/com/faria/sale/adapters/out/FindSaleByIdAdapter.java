package com.faria.sale.adapters.out;

import com.faria.sale.adapters.out.repository.SaleRepository;
import com.faria.sale.adapters.out.repository.mapper.SaleEntityMapper;
import com.faria.sale.application.core.domain.Sale;
import com.faria.sale.application.ports.out.FindSaleByidOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class FindSaleByIdAdapter implements FindSaleByidOutputPort {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private SaleEntityMapper saleEntityMapper;

    @Override
    public Optional<Sale> find(Integer id) {
        var saleEntity = saleRepository.findById(id);
        return saleEntity.map(saleEntityMapper::toSale);
    }
}
