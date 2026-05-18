package com.byazt.iv;

import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public com.byazt.yk.l dm;
    public com.byazt.yk.l lg;
    public com.byazt.yk.l m;
    public com.byazt.yk.l mi;
    public volatile int v = 0;
    public int sl = 0;
    public int t = 0;
    public final Map<String, Integer> ix = new HashMap();
    public final ConcurrentHashMap<String, Integer> l = new ConcurrentHashMap<>();
    public final Map<String, Long> k = new HashMap();
    public final ConcurrentHashMap<String, Long> eb = new ConcurrentHashMap<>();
    public final long re = SystemClock.elapsedRealtime();

    private ix() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l eb() {
        if (this.dm == null) {
            this.dm = vr.st("activity_adshow_count");
        }
        return this.dm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l mi() {
        if (this.m == null) {
            this.m = vr.st("activity_recorder");
        }
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l re() {
        if (this.lg == null) {
            this.lg = vr.st("activity_foreground_time");
        }
        return this.lg;
    }

    public void ix(final String str) {
        com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.ix.1
            @Override // java.lang.Runnable
            public void run() {
                ix.this.k().put(str, ix.this.k().get(str, 0) + 1);
                if (ix.this.v == 0) {
                    ix ixVar = ix.this;
                    ixVar.v = ixVar.mi().get("histRunningCount", 0) + 1;
                    ix.this.mi().put("histRunningCount", ix.this.v);
                }
            }
        });
    }

    public void k(final String str) {
        com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.ix.3
            @Override // java.lang.Runnable
            public void run() {
                ix.this.eb().put(str, ix.this.eb().get(str, 0) + 1);
            }
        });
    }

    public void l(String str) {
        Long remove;
        if (TextUtils.isEmpty(str) || (remove = this.eb.remove(str)) == null) {
            return;
        }
        long elapsedRealtime = (SystemClock.elapsedRealtime() - remove.longValue()) / 1000;
        if (elapsedRealtime >= 0) {
            Long l = this.k.get(str);
            if (l == null || l.longValue() < 0) {
                l = 0L;
            }
            this.k.put(str, Long.valueOf(l.longValue() + elapsedRealtime));
            st(str, elapsedRealtime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.byazt.yk.l k() {
        if (this.mi == null) {
            this.mi = vr.st("activity_resume_count");
        }
        return this.mi;
    }

    public void ix() {
        if (this.eb.size() == 1) {
            for (String str : this.eb.keySet()) {
                Integer num = this.l.get(str);
                this.l.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                k(str);
            }
        }
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Integer num = this.ix.get(str);
        this.ix.put(str, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
        this.eb.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        if (this.eb.size() > 1) {
            this.sl++;
        }
        ix(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            Map all = k().getAll();
            if (all == null) {
                return;
            }
            Iterator it = all.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((Integer) it.next()).intValue();
            }
            if (i != 0 && i % 75 == 0) {
                final JSONArray jSONArray = new JSONArray();
                for (String str : this.ix.keySet()) {
                    Integer num = this.ix.get(str);
                    Long l = this.k.get(str);
                    Integer num2 = this.l.get(str);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str);
                        jSONObject.put("rc", num != null ? num.intValue() : 0);
                        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_FRIST_TIME, l != null ? l.longValue() : 0L);
                        jSONObject.put("asc", num2 != null ? num2.intValue() : 0);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
                final JSONArray jSONArray2 = new JSONArray();
                Map all2 = re().getAll();
                Map all3 = eb().getAll();
                if (all2 != null && all3 != null) {
                    for (String str2 : all.keySet()) {
                        Integer num3 = (Integer) all.get(str2);
                        Long l2 = (Long) all2.get(str2);
                        Integer num4 = (Integer) all3.get(str2);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", str2);
                            jSONObject2.put("rc", num3 != null ? num3.intValue() : 0);
                            jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_FRIST_TIME, l2 != null ? l2.longValue() : 0L);
                            jSONObject2.put("asc", num4 != null ? num4.intValue() : 0);
                            jSONArray2.put(jSONObject2);
                        } catch (JSONException e2) {
                            com.byazt.hd.ax.st(e2);
                        }
                    }
                }
                final long elapsedRealtime = (SystemClock.elapsedRealtime() - this.re) / 1000;
                com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.iv.ix.4
                    @Override // com.byazt.lvb.st
                    public com.byazt.ir.st st() throws Exception {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("ara", jSONArray);
                        jSONObject3.put("hara", jSONArray2);
                        jSONObject3.put("rt", elapsedRealtime);
                        jSONObject3.put("hrc", ix.this.v);
                        jSONObject3.put("drc", ix.this.sl);
                        return com.byazt.ir.ix.ix().st("ad_activity_record").ix(jSONObject3.toString());
                    }
                }, "ad_activity_record");
            }
        } catch (Throwable unused) {
        }
    }

    public void st(final String str, final long j) {
        com.byazt.hd.lg.st().post(new Runnable() { // from class: com.byazt.iv.ix.2
            @Override // java.lang.Runnable
            public void run() {
                long j2 = ix.this.re().get(str, 0L);
                ix.this.re().put(str, (j2 >= 0 ? j2 : 0L) + j);
                ix.this.l();
                ix.this.st(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(long j) {
        int i = this.t;
        if (i == 0) {
            try {
                Map all = re().getAll();
                if (all != null) {
                    Iterator it = all.values().iterator();
                    while (it.hasNext()) {
                        this.t = (int) (this.t + ((Long) it.next()).longValue());
                    }
                }
            } catch (Throwable unused) {
                this.t = -1;
            }
        } else {
            this.t = (int) (i + j);
        }
        dw.st(this.t, this.v);
    }
}
