package com.miui.zeus.mimo.sdk.server.http;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum Error {
    CALLBACK(-2),
    UNKNOWN(-1),
    NETWORK(1),
    TIMEOUT(2),
    INVALID_RESPONSE(3),
    SERVER(4),
    NULL_RESPONSE(5),
    EXCEPTION(6),
    NO_CONTENT(101);

    private int mValue;

    Error(int i) {
        this.mValue = i;
    }

    public static Error valueOf(int i) {
        Error[] values = values();
        for (int i2 = 0; i2 < 9; i2++) {
            Error error = values[i2];
            if (i == error.mValue) {
                return error;
            }
        }
        return UNKNOWN;
    }

    public int value() {
        return this.mValue;
    }
}
