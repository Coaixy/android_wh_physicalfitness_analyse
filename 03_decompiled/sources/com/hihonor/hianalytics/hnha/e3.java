package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.module.config.HiAnalyticsAutoConfig;
import com.hihonor.hianalytics.util.SystemUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class e3 {

    /* renamed from: a, reason: collision with root package name */
    private final String f5077a;
    private final long b;
    private String c;
    private long d;
    private long e;

    public e3(String str, @NonNull HiAnalyticsAutoConfig hiAnalyticsAutoConfig) {
        this.f5077a = str;
        this.b = hiAnalyticsAutoConfig.getAutoSessionHeartTime();
        a();
    }

    private void a() {
        try {
            String a2 = u.a(this.f5077a);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                if (jSONObject.has("sessionId")) {
                    this.c = jSONObject.optString("sessionId");
                }
                if (jSONObject.has("firstTime")) {
                    this.d = jSONObject.optLong("firstTime");
                }
                if (jSONObject.has("lastTime")) {
                    this.e = jSONObject.optLong("lastTime");
                }
            }
            j2.a("AutoSessionDealer", "readSessionData value=" + a2);
        } catch (Throwable th) {
            j2.g("AutoSessionDealer", "readSessionData failE=" + SystemUtils.getDesensitizedException(th));
        }
    }

    private void b() {
        String str;
        try {
            if (TextUtils.isEmpty(this.c)) {
                str = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sessionId", this.c);
                jSONObject.put("firstTime", this.d);
                jSONObject.put("lastTime", this.e);
                str = jSONObject.toString();
            }
            j2.a("AutoSessionDealer", "saveSessionData value=" + str + ",isSuccess=" + u.c(this.f5077a, str));
        } catch (Throwable th) {
            j2.g("AutoSessionDealer", "saveSessionData failE=" + SystemUtils.getDesensitizedException(th));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:5|(2:7|(1:9)(1:10))(9:19|(1:34)(2:23|(1:33)(1:29))|30|(1:32)|12|13|14|15|16)|11|12|13|14|15|16) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r23, java.lang.String r24, long r25, @androidx.annotation.NonNull org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.e3.a(int, java.lang.String, long, org.json.JSONObject):void");
    }
}
