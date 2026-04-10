package com.example.myShop.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class AuditorAwarelmpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor(){
        // 현재 로그인 한 사용자의 인증 정보
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userId = "";
        if(authentication != null){
            userId = authentication.getName(); // 현재 로그인 한 사용자의 정보를 조회하여 사용자의 이름을 등록자와 수정자로 지정
        }
        return Optional.of(userId); // null을 방지하기 위한 Java Optinal 사용
    }
}
