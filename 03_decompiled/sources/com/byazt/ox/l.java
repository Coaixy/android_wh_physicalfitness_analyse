package com.byazt.ox;

import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.iv.sl;
import com.byazt.iv.st;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 768, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st.ix {
    public static volatile l ix;
    public float t;
    public final ConcurrentHashMap<Integer, k> l = new ConcurrentHashMap<>();
    public final Map<String, Float> k = new ConcurrentHashMap();
    public k eb = null;
    public JSONArray mi = new JSONArray();
    public final String dm = "realtime_feature";
    public long lg = 0;
    public long m = 0;
    public long v = 0;
    public long sl = 0;
    public long st = 0;
    public Handler re = lg.st();

    private l() {
        com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k != null) {
            k.st(this);
        }
    }

    public static l eb() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    private Handler t() {
        return this.re;
    }

    public void dm() {
        long lg = lg();
        if (lg != this.st) {
            st.st(st.eb);
            this.st = lg;
        }
    }

    public long k() {
        if (this.sl == 0) {
            this.sl = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - q.eb);
        }
        return this.sl;
    }

    public long l() {
        if (this.v == 0) {
            this.v = System.currentTimeMillis() - (SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime());
        }
        return this.v;
    }

    public long lg() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (this.st == 0) {
            this.st = timeInMillis;
        }
        return timeInMillis;
    }

    public long m() {
        return this.lg;
    }

    public JSONArray mi() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.l.keySet().isEmpty()) {
            this.mi = new JSONArray();
        } else {
            JSONArray jSONArray = new JSONArray();
            try {
                try {
                    for (Integer num : this.l.keySet()) {
                        int intValue = num.intValue();
                        k kVar = this.l.get(num);
                        if (kVar != null && kVar.st().length() > 0) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("slot_type", intValue);
                            jSONObject.put("event_cnts", kVar.st());
                            jSONArray.put(jSONObject);
                        }
                    }
                    if (this.eb != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("slot_type", -1);
                        jSONObject2.put("event_cnts", this.eb.st());
                        jSONArray.put(jSONObject2);
                    }
                } catch (JSONException e) {
                    ax.l(e.getMessage());
                }
            } catch (Throwable th) {
                ax.l(th.getMessage());
            }
            this.mi = jSONArray;
        }
        if (jf.ix().uj()) {
            double currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            JSONObject jSONObject3 = new JSONObject();
            ax.st("FeatureCalc", "calc result is " + this.mi.toString());
            try {
                jSONObject3.put("cost", currentTimeMillis2);
                jSONObject3.put("feature_cnt", this.mi.length());
            } catch (JSONException e2) {
                ax.l(e2.getMessage());
            }
            com.byazt.vl.ax.st().m(jSONObject3);
        }
        return this.mi;
    }

    public void re() {
        l();
        k();
        st.st(st.st, 0L, 0L);
        st.st(st.k);
    }

    public float sl() {
        if (this.t == 0.0f) {
            this.t = sl.sl();
        }
        return this.t;
    }

    public long v() {
        return this.m;
    }

    @Override // com.byazt.iv.st.ix
    public void ix() {
        if (!com.byazt.hv.dm.iy().wy() && jf.ix().ps()) {
            t().post(new Runnable() { // from class: com.byazt.ox.l.4
                @Override // java.lang.Runnable
                public void run() {
                    st.st(st.l, st.re(), 0L);
                    if (l.this.eb != null) {
                        l.this.eb.ix();
                    }
                    Iterator it = l.this.l.values().iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).ix();
                    }
                    l.this.m = System.currentTimeMillis();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, @NonNull String str2, String str3, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !jf.ix().ps()) {
            return;
        }
        if (i > 0 && i <= 10) {
            k kVar = this.l.get(Integer.valueOf(i));
            if (kVar == null) {
                kVar = new k(str2);
                this.l.put(Integer.valueOf(i), kVar);
            }
            kVar.st(str, str3);
            return;
        }
        if (this.eb == null) {
            this.eb = new k(str2);
        }
        this.eb.st(str, str3);
    }

    public void st(@NonNull final String str, @NonNull final String str2, final String str3, final JSONObject jSONObject, final String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !jf.ix().ps()) {
            return;
        }
        str.hashCode();
        switch (str) {
            case "feed_over":
            case "show":
            case "skip":
            case "click":
            case "feed_continue":
            case "feed_break":
            case "feed_pause":
            case "play_start":
                t().post(new Runnable() { // from class: com.byazt.ox.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String str5 = str3;
                            int i = 0;
                            if (jSONObject != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    str5 = jSONObject.optString("req_id");
                                }
                                i = jSONObject.optInt("ad_slot_type", 0);
                            } else if (str4 != null) {
                                JSONObject jSONObject2 = new JSONObject(str4);
                                if (TextUtils.isEmpty(str5)) {
                                    str5 = jSONObject2.optString("req_id");
                                }
                                i = jSONObject2.optInt("ad_slot_type", 0);
                            }
                            l.this.st(str, str2, str5, i);
                        } catch (Exception e) {
                            ax.st(e);
                        }
                    }
                });
                break;
        }
    }

    public void st(@NonNull final String str, final zw zwVar) {
        if (!TextUtils.isEmpty(str) && jf.ix().ps() && "videoPercent30".equals(str)) {
            t().post(new Runnable() { // from class: com.byazt.ox.l.2
                @Override // java.lang.Runnable
                public void run() {
                    zw zwVar2 = zwVar;
                    if (zwVar2 != null) {
                        String yj = zwVar2.yj();
                        if (TextUtils.isEmpty(yj)) {
                            return;
                        }
                        l.this.st(str, yj, zwVar.kr(), uh.v(zwVar));
                    }
                }
            });
        }
    }

    public void st(@NonNull final String str, final zw zwVar, final String str2) {
        if (TextUtils.isEmpty(str) || !jf.ix().ps()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            t().post(new Runnable() { // from class: com.byazt.ox.l.3
                @Override // java.lang.Runnable
                public void run() {
                    zw zwVar2 = zwVar;
                    if (zwVar2 != null) {
                        String yj = zwVar2.yj();
                        if (TextUtils.isEmpty(yj)) {
                            return;
                        }
                        int v = uh.v(zwVar);
                        l.this.st(str, yj, zwVar.kr() + str2, v);
                    }
                }
            });
        }
    }

    @Override // com.byazt.iv.st.ix
    public void st() {
        if (!com.byazt.hv.dm.iy().wy() && jf.ix().ps()) {
            t().post(new Runnable() { // from class: com.byazt.ox.l.5
                @Override // java.lang.Runnable
                public void run() {
                    l.this.t = sl.sl();
                    st.st(st.ix, 0L, st.mi());
                    st.st(st.re);
                    l.this.lg = System.currentTimeMillis();
                }
            });
        }
    }

    public void st(zw zwVar, float f) {
        if (zwVar != null) {
            this.k.put(uh.st(zwVar, ""), Float.valueOf(f));
        }
    }

    public float st(String str) {
        Float f;
        if (TextUtils.isEmpty(str) || (f = this.k.get(str)) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }
}
