package com.interview.Service;

import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface DefinedHrService {
    ResponseEntity<String> definedHr(Map<String,Object> map);
}
