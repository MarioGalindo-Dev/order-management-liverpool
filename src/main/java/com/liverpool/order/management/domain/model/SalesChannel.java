package com.liverpool.order.management.domain.model;

import java.util.Locale;

public enum SalesChannel {
    PHYSICAL,
    ONLINE;
    public static SalesChannel from (String value){
        return SalesChannel.valueOf(value.toUpperCase(Locale.ROOT));
    }
}
