package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Choreographer;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    float f11444a;
    long b;
    int c;
    int d;
    int e;
    boolean g;
    long h;
    long i;
    String j;
    private Context k;
    Map<String, Double> f = new HashMap();
    private Choreographer.FrameCallback l = new Choreographer.FrameCallback() { // from class: com.umeng.pagesdk.c.1
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            boolean z = PageManger.isDebug;
            c cVar = c.this;
            if (cVar.g) {
                if (cVar.h == 0) {
                    cVar.h = System.currentTimeMillis();
                }
                long currentTimeMillis = System.currentTimeMillis();
                c cVar2 = c.this;
                if (currentTimeMillis - cVar2.h > cVar2.i) {
                    cVar2.b();
                    return;
                }
                if (cVar2.b == 0) {
                    cVar2.b = j;
                }
                float f = (j - cVar2.b) / 1000000.0f;
                if (f > cVar2.f11444a) {
                    double d = (cVar2.c * 1000) / f;
                    cVar2.c = 0;
                    cVar2.b = 0L;
                    if (PageManger.isDebug) {
                        StringBuilder sb = new StringBuilder("doFrame: ");
                        sb.append(d);
                        sb.append(", map size is ");
                        sb.append(c.this.f.size());
                        sb.append(", page is ");
                        sb.append(c.this.j);
                    }
                    Map<String, Double> map = c.this.f;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(System.currentTimeMillis());
                    map.put(sb2.toString(), Double.valueOf(d));
                    c cVar3 = c.this;
                    int i = cVar3.d + 1;
                    cVar3.d = i;
                    if (i >= cVar3.e) {
                        cVar3.c();
                        c cVar4 = c.this;
                        cVar4.d = 0;
                        Map<String, Double> map2 = cVar4.f;
                        if (map2 != null) {
                            map2.clear();
                        }
                    }
                } else {
                    cVar2.c++;
                }
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    };

    public c(Context context) {
        SharedPreferences sharedPreferences;
        this.f11444a = 1000.0f;
        this.e = 6;
        this.i = 300000L;
        this.k = context;
        if (context == null || (sharedPreferences = context.getSharedPreferences("efs_page", 0)) == null) {
            return;
        }
        this.f11444a = sharedPreferences.getFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, 1000.0f);
        this.e = sharedPreferences.getInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, 6);
        this.i = sharedPreferences.getLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, 300000L);
        if (PageManger.isDebug) {
            StringBuilder sb = new StringBuilder("init fps. diff is ");
            sb.append(this.f11444a);
            sb.append(", count diff is ");
            sb.append(this.e);
            sb.append(", dlealt time is ");
            sb.append(this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        a a2;
        Iterator<Map.Entry<String, Double>> it = this.f.entrySet().iterator();
        if (it != null) {
            JSONArray jSONArray = null;
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<String, Double> next = it.next();
                if (next != null) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (PageManger.getRefreshRate() > 0.0f && next.getValue().doubleValue() < PageManger.getRefreshRate() * 1.1d) {
                            jSONObject.put(next.getKey(), next.getValue());
                            if (next.getValue().doubleValue() < 40.0d) {
                                z = true;
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pN", this.j);
                    jSONObject2.put("pF", jSONArray);
                    if (z && (a2 = b.a(this.k).a()) != null) {
                        jSONObject2.put("te", a2.c);
                        jSONObject2.put("le", a2.f11440a);
                    }
                    EfsJSONLog efsJSONLog = new EfsJSONLog("fpsperf");
                    efsJSONLog.put("fps", jSONObject2);
                    EfsReporter reporter = PageManger.getReporter();
                    if (reporter != null) {
                        reporter.send(efsJSONLog);
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public final void a() {
        if (this.g) {
            boolean z = PageManger.isDebug;
            return;
        }
        this.g = true;
        if (PageManger.isDebug) {
            new StringBuilder("start, page is ").append(this.j);
        }
        Choreographer.getInstance().removeFrameCallback(this.l);
        Choreographer.getInstance().postFrameCallback(this.l);
    }

    public final void b() {
        if (PageManger.isDebug) {
            new StringBuilder("stop, page is ").append(this.j);
        }
        c();
        this.g = false;
        this.h = 0L;
        this.b = 0L;
        this.c = 0;
        Map<String, Double> map = this.f;
        if (map != null) {
            map.clear();
        }
        this.d = 0;
    }
}
