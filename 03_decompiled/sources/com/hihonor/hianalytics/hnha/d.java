package com.hihonor.hianalytics.hnha;

import android.content.Context;
import org.json.JSONException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements Runnable {
    public d(Context context) {
    }

    @Override // java.lang.Runnable
    public void run() {
        j2.c("ABTest/ReadCacheDataTask", "read cache task running");
        try {
            b.b().c((String) s1.a(com.hihonor.hianalytics.util.p.a("abtest", "exp_data", ""), r1.c().b()).second);
        } catch (JSONException unused) {
            j2.g("ABTest/ReadCacheDataTask", "experiment data error");
        }
        b.b().a(true);
        b.b().b(false);
    }
}
