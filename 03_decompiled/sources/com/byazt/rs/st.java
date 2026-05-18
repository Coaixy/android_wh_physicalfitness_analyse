package com.byazt.rs;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 708, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final Map<String, InterfaceC0265st> st = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.byazt.rs.st$st, reason: collision with other inner class name */
    public interface InterfaceC0265st {
    }

    private static InterfaceC0265st ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.remove(str);
    }

    public static void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ix(str);
    }

    public static void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ix(str);
    }
}
