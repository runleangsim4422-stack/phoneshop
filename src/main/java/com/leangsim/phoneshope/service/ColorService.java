package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.entity.Color;
import org.springframework.data.domain.Page;

import java.util.Map;

public interface ColorService {
    Color create(Color color);
    Color getById(Long id);

}