package com.leangsim.phoneshope.service.util;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

public interface PageUtil {
    int DEFAULT_PAGE_LIMIT = 10;
    int DEFAULT_PAGE_NUMBER = 1;
    String PAGE_LIMIT = "limit";
    String PAGE_NUMBER = "page";
    static Pageable getPageable(int pageNumber, int pageSize){

        if(pageNumber < DEFAULT_PAGE_NUMBER){
            pageNumber = DEFAULT_PAGE_NUMBER;
        }
        if(pageSize < 1){
            pageSize = DEFAULT_PAGE_LIMIT;
        }
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize);
        return pageable;
    }
}
