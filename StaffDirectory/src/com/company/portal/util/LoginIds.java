package com.company.portal.util;

import java.util.Locale;

/** Login ids are not case sensitive: always compare and store the lower-case form. */
public final class LoginIds {

    private LoginIds() {
    }

    public static String normalise(String loginId) {
        return loginId == null ? "" : loginId.trim().toLowerCase(Locale.ROOT);
    }
}
