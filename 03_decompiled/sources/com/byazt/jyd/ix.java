package com.byazt.jyd;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ys.qj;
import com.igexin.push.config.c;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2138, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public int l = -1;
    public long k = -1;
    public int eb = -1;
    public int re = -1;
    public int mi = -1;
    public int dm = -1;
    public int lg = -1;
    public int m = -1;
    public qj ix = com.byazt.wp.st.ix();

    private ix() {
    }

    private synchronized void ix(JSONObject jSONObject) {
        try {
            int optInt = jSONObject.optInt("event_batch_size", 100);
            this.l = optInt;
            if (optInt <= 0 || optInt > 1000) {
                this.l = 100;
            }
            long optLong = jSONObject.optLong("event_routine_interval", c.l);
            this.k = optLong;
            if (optLong < 10000 || optLong > 300000) {
                this.k = c.l;
            }
            int optInt2 = jSONObject.optInt("dynamic_adapter_type", 0);
            this.eb = optInt2;
            if (optInt2 != 0 && optInt2 != 1) {
                this.eb = 0;
            }
            this.mi = jSONObject.optInt("rv_start_time", 5000);
            int optInt3 = jSONObject.optInt("wf_dynamic_adapter_type", 0);
            this.re = optInt3;
            if (optInt3 != 0 && optInt3 != 1) {
                this.re = 0;
            }
            com.byazt.hxk.k.st().st(jSONObject.optInt("pre_fetch_count", 20));
            this.dm = jSONObject.optInt("adapter_plugin_loader_gdt", -1);
            this.lg = jSONObject.optInt("can_log", -1);
            this.m = jSONObject.optInt("enable_abtest_id", 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized JSONObject lg() {
        try {
            String ix = this.ix.ix("app_common_config");
            if (TextUtils.isEmpty(ix)) {
                return null;
            }
            if (!ix.startsWith("[") && !ix.startsWith("{")) {
                ix = com.byazt.ys.st.ix(ix, com.byazt.ys.ix.st());
            }
            if (!TextUtils.isEmpty(ix)) {
                try {
                    return new JSONObject(ix);
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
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

    public int dm() {
        JSONObject lg;
        int i = this.m;
        if (i != -1) {
            return i;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return 0;
        }
        ix(lg);
        return this.m;
    }

    public int eb() {
        JSONObject lg;
        int i = this.re;
        if (i != -1) {
            return i;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return 0;
        }
        ix(lg);
        return this.re;
    }

    public int k() {
        JSONObject lg;
        int i = this.eb;
        if (i != -1) {
            return i;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return 0;
        }
        ix(lg);
        return this.eb;
    }

    public synchronized long l() {
        JSONObject lg;
        long j = this.k;
        if (j != -1) {
            return j;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return c.l;
        }
        ix(lg);
        return this.k;
    }

    public boolean mi() {
        JSONObject lg;
        int i = this.lg;
        if (i != -1) {
            return i == 1;
        }
        if (this.ix != null && (lg = lg()) != null) {
            ix(lg);
            if (this.lg == 1) {
                return true;
            }
        }
        return false;
    }

    public int re() {
        JSONObject lg;
        int i = this.mi;
        if (i != -1) {
            return i;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return 5000;
        }
        ix(lg);
        return this.mi;
    }

    public synchronized void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            ix(jSONObject);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                this.ix.st("app_common_config", jSONObject2);
            }
        }
    }

    public synchronized int ix() {
        JSONObject lg;
        int i = this.l;
        if (i != -1) {
            return i;
        }
        if (this.ix == null || (lg = lg()) == null) {
            return 100;
        }
        ix(lg);
        return this.l;
    }
}
