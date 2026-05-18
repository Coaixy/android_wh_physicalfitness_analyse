package com.kwad.sdk.core.config;

import android.text.TextUtils;
import java.net.URI;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static final String[] aMi = {"gifshow.com", "kuaishou.com", "static.yximgs.com"};

    public static boolean cN(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String host = new URI(str).getHost();
            if (ee(host)) {
                return true;
            }
            return ef(host);
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean ee(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : aMi) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean ef(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = e.Jq().iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
