package com.yfanads.android.db.inf;

import android.content.Context;
import android.text.TextUtils;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.db.f;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f12535a;
    public final String[] b;

    public b(String str, long j, String str2) {
        this.f12535a = j;
        Context context = YFAdsManager.getInstance().getContext();
        if (context == null) {
            YFLog.error("Frequency constructor context is null");
            return;
        }
        String a2 = f.a(context, str2, str);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        this.b = a2.split("&");
    }
}
