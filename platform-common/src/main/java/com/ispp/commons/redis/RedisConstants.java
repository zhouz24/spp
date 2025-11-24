package com.ispp.commons.redis;

public class RedisConstants {
    public static final String CACHE_KEY_PREFIX = "spp:";
    public static final String CACHE_USER_KEY = CACHE_KEY_PREFIX + "user:";
    public static final long EXPIRE_TIME_30MIN = 30 * 60;
}
