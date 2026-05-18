package com.kwad.sdk.core.network;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q {
    private static volatile q aTl;
    private final Map<String, String> aRS = new ConcurrentHashMap();

    private q() {
    }

    public static q Md() {
        if (aTl == null) {
            synchronized (q.class) {
                try {
                    if (aTl == null) {
                        aTl = new q();
                    }
                } finally {
                }
            }
        }
        return aTl;
    }

    public final void W(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.aRS.put(str, str2);
    }

    public final String eJ(String str) {
        return this.aRS.get(str);
    }
}
