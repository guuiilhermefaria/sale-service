package com.faria.sale.adapters.in.controlller.mapper;

import com.faria.sale.adapters.in.controlller.request.SaleRequest;
import com.faria.sale.application.core.domain.Sale;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SaleRequestMapper {

    Sale toSale(SaleRequest saleRequest);
}
