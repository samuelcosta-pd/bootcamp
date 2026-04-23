package com.bootcamp.core.core.services.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.bootcamp.core.core.dto.MagentoProduct;
import com.bootcamp.core.core.services.MagentoProductService;

import org.osgi.service.component.annotations.Component;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.List;

@Component(service = MagentoProductService.class)
public class MagentoProductServiceImpl implements MagentoProductService {

    private static final String API_URL = "http://magento.test/rest/V1/bootcamp/products";

    @Override
    public List<MagentoProduct> getProducts() {
        HttpURLConnection connection = null;

        try {
            URL url = new URL(API_URL);
            connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            int status = connection.getResponseCode();

            if (status != 200) {
                return Collections.emptyList();
            }

            InputStream inputStream = connection.getInputStream();

            ObjectMapper mapper = new ObjectMapper();

            return mapper.readValue(
                inputStream,
                new TypeReference<List<MagentoProduct>>() {}
            );

        } catch (Exception e) {
            e.printStackTrace(); // depois melhoramos isso
            return Collections.emptyList();
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}