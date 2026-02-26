package com.thawanlc.desafio_vosource.entity.enums;

import com.thawanlc.desafio_vosource.entity.User;

public enum Role {
    OPERADOR, GERENTE, CLIENTE;

    public static boolean isAdmin(User user) {
        
        switch (user.getRole()) {
            case GERENTE:
                return true;
            case OPERADOR:
                return false;
            case CLIENTE:
                return false;
            default:
                return false;
        }

    }
}
