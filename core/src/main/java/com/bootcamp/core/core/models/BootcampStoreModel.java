package com.bootcamp.core.core.models;

import com.bootcamp.core.core.dto.MagentoProduct;
import com.bootcamp.core.core.services.MagentoProductService;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.List;

@Model(
    adaptables = Resource.class,
    defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class BootcampStoreModel {

    @OSGiService
    private MagentoProductService magentoProductService;

    private List<MagentoProduct> products;

    @PostConstruct
    protected void init() {
        if (magentoProductService != null) {
            products = magentoProductService.getProducts();
        } else {
            products = Collections.emptyList();
        }
    }

    public List<MagentoProduct> getProducts() {
        return products;
    }

    public boolean isHasProducts() {
        return products != null && !products.isEmpty();
    }
}