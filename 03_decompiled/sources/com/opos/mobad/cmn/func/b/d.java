package com.opos.mobad.cmn.func.b;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d {
    public static final boolean a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return a(context, str, str2, str3, str4, str5, str6, null, str7);
    }

    public static final boolean a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str8)) {
            hashMap.put("clk_score", str8);
        }
        return com.opos.cmn.g.c.a.a(context, str, str2, str3, str4, str5, str6, "14", str7, hashMap);
    }
}
