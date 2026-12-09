/*
* File: TravelRepository.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft II-N
* Date: 2026-12-09
* Github: https://github.com/BenedekSzasz
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class TravelRepository implements Repository<Travel>{
    
    String url = "http://localhost:8000/api/destinations";

    public TravelRepository() {
        Config config = new Config();
        
    }
    @Override
    public List<Travel> findAll() {
        ResClient client = new ResClient();
        String json = client.get(url);
        // System.out.println(json);
        TravelResponse response = ResConvert.toObject(json, TravelResponse.class);
        if (response.success) {
            return response.data;
        }
        return new ArrayList<>();
    }
}
