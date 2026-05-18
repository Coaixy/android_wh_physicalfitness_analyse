package com.byazt.xt;

import com.byazt.hd.ax;
import com.byazt.qp.ix;
import com.byazt.ul.dm;
import com.byazt.ul.eb;
import com.byazt.ul.k;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 798, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public StringBuffer st = new StringBuffer();
    public StringBuffer ix = new StringBuffer();
    public AtomicLong l = new AtomicLong(0);
    public AtomicLong k = new AtomicLong(0);
    public AtomicLong eb = new AtomicLong(0);
    public AtomicLong re = new AtomicLong(0);
    public AtomicLong mi = new AtomicLong(0);
    public AtomicLong dm = new AtomicLong(0);
    public AtomicLong lg = new AtomicLong(0);
    public AtomicLong m = new AtomicLong(0);
    public AtomicLong v = new AtomicLong(0);
    public AtomicLong sl = new AtomicLong(0);
    public AtomicLong t = new AtomicLong(0);
    public AtomicLong ax = new AtomicLong(0);
    public AtomicLong ek = new AtomicLong(0);
    public AtomicLong e = new AtomicLong(0);
    public AtomicLong iy = new AtomicLong(0);
    public AtomicLong f = new AtomicLong(0);
    public AtomicLong q = new AtomicLong(0);
    public AtomicLong g = new AtomicLong(0);
    public AtomicLong jf = new AtomicLong(0);
    public AtomicLong i = new AtomicLong(0);
    public AtomicLong p = new AtomicLong(0);
    public AtomicLong x = new AtomicLong(0);
    public AtomicLong c = new AtomicLong(0);

    public AtomicLong ax() {
        return this.mi;
    }

    public StringBuffer c() {
        return this.st;
    }

    public AtomicLong dm() {
        return this.re;
    }

    public StringBuffer dw() {
        return this.ix;
    }

    public AtomicLong e() {
        return this.lg;
    }

    public AtomicLong eb() {
        return this.ax;
    }

    public AtomicLong ek() {
        return this.dm;
    }

    public AtomicLong f() {
        return this.t;
    }

    public AtomicLong g() {
        return this.e;
    }

    public AtomicLong i() {
        return this.f;
    }

    public AtomicLong ix() {
        return this.x;
    }

    public AtomicLong iy() {
        return this.v;
    }

    public AtomicLong jf() {
        return this.iy;
    }

    public AtomicLong k() {
        return this.i;
    }

    public AtomicLong l() {
        return this.p;
    }

    public AtomicLong lg() {
        return this.k;
    }

    public AtomicLong m() {
        return this.sl;
    }

    public AtomicLong mi() {
        return this.m;
    }

    public AtomicLong p() {
        return this.q;
    }

    public AtomicLong q() {
        return this.ek;
    }

    public synchronized void re() {
        t().set(0L);
        jf().set(0L);
        i().set(0L);
        g().set(0L);
        x().set(0L);
        p().set(0L);
        q().set(0L);
        f().set(0L);
        e().set(0L);
        sl().set(0L);
        ax().set(0L);
        iy().set(0L);
        ek().set(0L);
        m().set(0L);
        dm().set(0L);
        lg().set(0L);
        mi().set(0L);
        v().set(0L);
        k().set(0L);
        l().set(0L);
        ix().set(0L);
        st().set(0L);
        try {
            if (this.st.length() != 0) {
                this.st.setLength(0);
            }
        } catch (Exception unused) {
        }
        try {
            if (this.ix.length() != 0) {
                this.ix.setLength(0);
            }
        } catch (Exception unused2) {
        }
    }

    public AtomicLong sl() {
        return this.l;
    }

    public AtomicLong st() {
        return this.c;
    }

    public AtomicLong t() {
        return this.eb;
    }

    public AtomicLong v() {
        return this.jf;
    }

    public AtomicLong x() {
        return this.g;
    }

    public synchronized void st(long j) {
        this.l.getAndAdd(j);
        this.k.incrementAndGet();
    }

    public JSONObject st(long j, eb ebVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            long j2 = lg().get();
            long j3 = 1;
            jSONObject.put("create_save_cost_ts_avg", (sl().get() * 1.0f) / (j2 == 0 ? 1L : j2));
            jSONObject.put("save_success_count", j2);
            long j4 = dm().get();
            jSONObject.put("save_upload_cost_ts_avg", (t().get() * 1.0f) / (j4 == 0 ? 1L : j4));
            jSONObject.put("will_send_count", j4);
            jSONObject.put("sdk_event_index", j);
            jSONObject.put("sdk_send_success_count", this.ax.get());
            jSONObject.put("all_delete_count", ax().get());
            jSONObject.put("success_delete_count", ek().get());
            jSONObject.put("invalid_delete_count", e().get());
            jSONObject.put("will_save_count", iy().get());
            jSONObject.put("did_send_count", m().get());
            jSONObject.put("send_success_valid_count", f().get());
            long j5 = mi().get();
            jSONObject.put("send_success_invalid_count", q().get());
            jSONObject.put("send_fail_count", j5);
            jSONObject.put("before_save_count", v().get());
            jSONObject.put("success_tm", k().get());
            jSONObject.put("queue_timeout_tm", l().get());
            jSONObject.put("after_upload_tm", ix().get());
            jSONObject.put("quit_tm", st().get());
            long j6 = jf().get();
            long j7 = i().get();
            jSONObject.put("success_request_cost_ts_avg", (p().get() * 1.0f) / (j6 == 0 ? 1L : j6));
            float f = x().get() * 1.0f;
            if (j7 != 0) {
                j3 = j7;
            }
            jSONObject.put("fail_request_cost_ts_avg", f / j3);
            jSONObject.put("request_count", g().get());
            jSONObject.put("request_success_count", j6);
            jSONObject.put("request_fail_count", j7);
            jSONObject.put("is_multi_process", ebVar.v());
            jSONObject.put("app_start_time", ix.l);
            jSONObject.put("app_first_time", ix.k);
            jSONObject.put("fail_code_list", this.st.toString());
            jSONObject.put("delete_msg", this.ix.toString());
            k k = ebVar.k();
            if (k != null) {
                jSONObject.put("is_debug", k.st());
                dm sl = k.sl();
                if (sl != null) {
                    jSONObject.put("is_plugin", sl.dm());
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return jSONObject;
    }
}
