package com.hihonor.hianalytics.hnha;

import androidx.annotation.NonNull;
import com.hihonor.hianalytics.module.config.HiAnalyticsAutoConfig;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f3 {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, e3> f5080a = new ConcurrentHashMap<>();

    public void a(String str, int i, String str2, long j, @NonNull JSONObject jSONObject) {
        e3 putIfAbsent;
        try {
            if (!com.hihonor.hianalytics.util.g.d(str2)) {
                j2.a("SessionHandler", "handleEventSession eventId=" + str2);
                return;
            }
            HiAnalyticsAutoConfig d = h.d(str);
            if (d != null && d.isAutoSessionOpen()) {
                ConcurrentHashMap<String, e3> concurrentHashMap = f5080a;
                e3 e3Var = concurrentHashMap.get(str);
                ((e3Var != null || (putIfAbsent = concurrentHashMap.putIfAbsent(str, (e3Var = new e3(str, d)))) == null) ? e3Var : putIfAbsent).a(i, str2, j, jSONObject);
                return;
            }
            j2.a("SessionHandler", "handleEventSession tag=" + str + ",illegal autoConfig=" + d);
        } catch (Throwable th) {
            j2.g("SessionHandler", "handleEventSession failE=" + SystemUtils.getDesensitizedException(th));
        }
    }
}
