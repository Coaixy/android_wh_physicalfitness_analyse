package com.kwad.components.core.t;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u {
    @NonNull
    public static Map<String, String> a(@NonNull Uri uri) {
        HashMap hashMap = new HashMap();
        Set<String> b = b(uri);
        if (!com.kwad.sdk.crash.utils.c.b(b)) {
            for (String str : b) {
                if (!TextUtils.isEmpty(str)) {
                    String a2 = a(uri, str);
                    if (!TextUtils.isEmpty(a2)) {
                        hashMap.put(str, a2);
                    }
                }
            }
        }
        return hashMap;
    }

    private static Set<String> b(Uri uri) {
        try {
            return uri.getQueryParameterNames();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("SafetyUriUtil", "getQueryParameterNamesFromUri", th);
            th.printStackTrace();
            return null;
        }
    }

    private static String a(Uri uri, String str) {
        return a(uri, str, null);
    }

    public static String a(Uri uri, String str, String str2) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            return TextUtils.isEmpty(queryParameter) ? str2 : queryParameter;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("SafetyUriUtil", "getQueryParameterFromUri", th);
            th.printStackTrace();
            return str2;
        }
    }
}
