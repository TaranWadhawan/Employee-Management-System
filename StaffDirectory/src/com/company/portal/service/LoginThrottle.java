package com.company.portal.service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Service;

/**
 * Slows down password guessing: 5 wrong attempts lock that login id for 5 minutes.
 * ConcurrentHashMap because many request threads use it at once.
 */
@Service
public class LoginThrottle {

    private static final int MAX_FAILURES = 5;
    private static final long LOCK_MILLIS = 5 * 60 * 1000L;
    private static final int MAX_ENTRIES = 10000;

    private static final class Attempts {
        final int count;
        final long last;

        Attempts(int count, long last) {
            this.count = count;
            this.last = last;
        }
    }

    private final ConcurrentMap<String, Attempts> failures = new ConcurrentHashMap<String, Attempts>();

    public boolean isLocked(String loginId) {
        Attempts a = failures.get(loginId);
        if (a == null) {
            return false;
        }
        if (System.currentTimeMillis() - a.last > LOCK_MILLIS) {
            failures.remove(loginId, a);
            return false;
        }
        return a.count >= MAX_FAILURES;
    }

    public synchronized void failed(String loginId) {
        if (failures.size() >= MAX_ENTRIES) {
            failures.clear();
        }
        Attempts a = failures.get(loginId);
        failures.put(loginId, new Attempts(a == null ? 1 : a.count + 1, System.currentTimeMillis()));
    }

    public void succeeded(String loginId) {
        failures.remove(loginId);
    }
}
