package com.hub.services;

import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class OtpService {
    private final SecureRandom rnd = new SecureRandom();
    private final Map<String, OtpEntry> store = new ConcurrentHashMap<>();
    private int expirySeconds = 300;

    public void setExpirySeconds(int expirySeconds) { this.expirySeconds = expirySeconds; }

    public String generate(String email) {
        String code = String.format("%06d", rnd.nextInt(1_000_000));
        store.put(email, new OtpEntry(code, System.currentTimeMillis() + expirySeconds * 1000L));
        return code;
    }

    public boolean verify(String email, String code) {
        OtpEntry e = store.get(email);
        if (e == null) return false;
        boolean ok = e.code.equals(code) && System.currentTimeMillis() <= e.expiry;
        if (ok) store.remove(email);
        return ok;
    }

    private static class OtpEntry {
        final String code; final long expiry;
        OtpEntry(String c, long e){ this.code=c; this.expiry=e; }
    }
}
