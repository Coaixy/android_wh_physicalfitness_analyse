package com.opos.cmn.biz.requeststatistic;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.opos.cmn.biz.requeststatistic.a;
import com.opos.cmn.biz.requeststatistic.cache.c;
import com.opos.cmn.biz.requeststatistic.cache.d;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RequestStatisticManager {
    private static RequestStatisticManager c;

    /* renamed from: a, reason: collision with root package name */
    private Context f7332a;
    private InitParams b;

    private RequestStatisticManager() {
    }

    private static String b(Context context) {
        String str = Build.MODEL;
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static RequestStatisticManager getInstance() {
        RequestStatisticManager requestStatisticManager;
        RequestStatisticManager requestStatisticManager2 = c;
        if (requestStatisticManager2 != null) {
            return requestStatisticManager2;
        }
        synchronized (RequestStatisticManager.class) {
            try {
                if (c == null) {
                    c = new RequestStatisticManager();
                }
                requestStatisticManager = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return requestStatisticManager;
    }

    public void init(Context context, InitParams initParams) {
        this.f7332a = context.getApplicationContext();
        d.c().a(context);
        this.b = initParams;
    }

    public void report(final StatisticEvent statisticEvent) {
        if (!a()) {
            throw new IllegalStateException("had not init yet ");
        }
        if (statisticEvent == null) {
            throw new IllegalArgumentException("event can not be null");
        }
        if (com.opos.cmn.an.f.a.a(this.f7332a)) {
            com.opos.cmn.an.j.b.a().execute(new Runnable() { // from class: com.opos.cmn.biz.requeststatistic.RequestStatisticManager.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject a2 = RequestStatisticManager.this.a(statisticEvent);
                        String jSONObject = a2.toString();
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(a2);
                        String jSONArray2 = jSONArray.toString();
                        final c cVar = new c(jSONObject, System.currentTimeMillis());
                        d.c().a(cVar);
                        a.a(RequestStatisticManager.this.f7332a, jSONArray2, new a.b(this) { // from class: com.opos.cmn.biz.requeststatistic.RequestStatisticManager.1.1
                            @Override // com.opos.cmn.biz.requeststatistic.a.b
                            public void onFail() {
                                com.opos.cmn.an.f.a.b("RequestStatisticManager", "report request fail");
                            }

                            @Override // com.opos.cmn.biz.requeststatistic.a.b
                            public void onSuccess() {
                                d.c().b(cVar);
                                d.c().a();
                            }
                        });
                    } catch (JSONException e) {
                        com.opos.cmn.an.f.a.c("RequestStatisticManager", "request parse json fail", e);
                    }
                }
            });
        } else {
            com.opos.cmn.an.f.a.b("RequestStatisticManager", "log buried point switch is closed, cannot upload log buried point");
        }
    }

    public void reportCacheIfNeed() {
        if (!a()) {
            com.opos.cmn.an.f.a.c("RequestStatisticManager", "reportCacheIfNeed, but had not init yet");
        } else if (com.opos.cmn.an.f.a.a(this.f7332a)) {
            d.c().a();
        } else {
            com.opos.cmn.an.f.a.a("RequestStatisticManager", "log buried point switch is closed, cannot upload log buried point");
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003e -> B:2:0x0045). Please report as a decompilation issue!!! */
    private static String a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        String subtypeName;
        if (context != null) {
            try {
                connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("RequestStatisticManager", "net access fail", e);
            }
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && !TextUtils.isEmpty(activeNetworkInfo.getTypeName())) {
                if ("WIFI".equalsIgnoreCase(activeNetworkInfo.getTypeName())) {
                    subtypeName = activeNetworkInfo.getTypeName();
                } else if (!TextUtils.isEmpty(activeNetworkInfo.getSubtypeName())) {
                    subtypeName = activeNetworkInfo.getSubtypeName();
                }
                return subtypeName;
            }
        }
        subtypeName = "";
        return subtypeName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(StatisticEvent statisticEvent) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("chn", statisticEvent.channel);
        jSONObject2.put("imei", "");
        jSONObject2.put("pkg", this.f7332a.getPackageName());
        jSONObject2.put("svc", TextUtils.isEmpty(statisticEvent.sdkVersion) ? 2003000 : statisticEvent.sdkVersion);
        jSONObject2.put("evtId", statisticEvent.eventId);
        jSONObject2.put("model", b(this.f7332a));
        jSONObject2.put("net", a(this.f7332a));
        if (b.b(this.f7332a)) {
            jSONObject2.put("gaId", com.opos.cmn.g.a.b.f(this.f7332a));
        }
        jSONObject2.put("bd", com.opos.cmn.biz.a.b.a(this.f7332a));
        jSONObject2.put("rn", com.opos.cmn.biz.a.d.a(this.f7332a));
        jSONObject2.put("duId", "");
        jSONObject2.put("ouId", com.opos.cmn.g.a.b.a(this.f7332a));
        jSONObject2.put("guId", "");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT, statisticEvent.currentTime);
        jSONObject3.put("url", statisticEvent.url);
        jSONObject3.put("ret", statisticEvent.ret);
        jSONObject3.put("rt", statisticEvent.resolveTime);
        jSONObject3.put("mt", statisticEvent.maxResolveTime);
        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, statisticEvent.ext);
        jSONObject.put("h", jSONObject2);
        jSONObject.put("b", jSONObject3);
        return jSONObject;
    }

    private boolean a() {
        return (this.f7332a == null || this.b == null) ? false : true;
    }
}
