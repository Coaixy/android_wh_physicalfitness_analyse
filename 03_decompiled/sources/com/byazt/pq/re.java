package com.byazt.pq;

import android.content.Context;
import android.os.Message;
import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.uh;
import com.byazt.iv.ut;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 975, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public Map<String, Object> gi;

    public re(Context context, zw zwVar, String str) {
        super(context, zwVar, str);
    }

    private void g() {
        com.byazt.tmb.eb iv = this.l.iv();
        if (iv != null) {
            this.gi.put("download_url", iv.ix());
        }
        this.gi.put("download_status_listener", this.x);
        this.gi.put("event_tag", this.k);
        this.gi.put("dialog_to_landing_page_convert", new com.byazt.vma.st() { // from class: com.byazt.pq.re.1
            @Override // com.byazt.vma.st
            public boolean st(Map<String, Object> map) {
                re reVar = re.this;
                Context context = reVar.getContext();
                re reVar2 = re.this;
                return reVar.st(context, reVar2.l, reVar2.k);
            }
        });
        this.gi.put("download_popup_manager", dm());
        this.gi.put("download_manager_hash_code", Integer.valueOf(hashCode()));
    }

    @Override // com.byazt.pq.st
    public boolean e() {
        return false;
    }

    @Override // com.byazt.sv.l
    public void eb() {
        if (this.ix == null) {
            return;
        }
        this.dm.set(false);
        Function<SparseArray<Object>, Object> function = this.g;
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(8).st(Void.class).st(0, new ut().st("force", Boolean.TRUE).st("hashCode", Integer.valueOf(q()))).ix());
        }
        iy();
    }

    @Override // com.byazt.pq.st
    public void f() {
        com.byazt.uo.l.st(this.k, this.l, (JSONObject) null, q());
        com.byazt.uo.l.st(this.l, q(), false);
        this.gi = new HashMap();
    }

    @Override // com.byazt.sv.l
    public void ix(boolean z) {
        this.gi.put("is_open_market_intercept_for_dsp", Boolean.valueOf(z));
    }

    @Override // com.byazt.pq.st
    public synchronized void iy() {
        g();
        this.dm.set(true);
        if (this.g != null) {
            this.g.apply(com.byazt.kz.k.st().st(5).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q())).st("downloadStatusChangeListener", com.byazt.th.k.st(this.x))).ix());
        }
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public boolean k() {
        Function<SparseArray<Object>, Object> function = this.g;
        return function != null && com.byazt.uo.l.st(function, q()) == 2;
    }

    @Override // com.byazt.pq.st
    public boolean l(JSONObject jSONObject, boolean z) {
        return false;
    }

    @Override // com.byazt.sv.l
    public boolean mi() {
        return this.p;
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public Map<String, Object> re() {
        return this.gi;
    }

    @Override // com.byazt.pq.st
    public synchronized void sl() {
        try {
            if (this.ix == null) {
                return;
            }
            if (this.g != null && z.k >= 6400 && !z.dm()) {
                com.byazt.uo.l.st((com.byazt.vy.k) null, q());
            }
            AtomicBoolean atomicBoolean = this.dm;
            if (atomicBoolean != null && atomicBoolean.get()) {
                this.dm.set(false);
                if (this.g != null) {
                    this.g.apply(com.byazt.kz.k.st().st(4).st(Void.class).st(0, new ut().st("hashCode", Integer.valueOf(q()))).ix());
                }
            }
            m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.pq.st, com.byazt.hd.ab.st
    public void st(Message message) {
    }

    @Override // com.byazt.pq.st
    public boolean v() {
        return false;
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public void l(boolean z) {
        this.i = z;
        this.gi.put("is_click_button", Boolean.valueOf(z));
    }

    @Override // com.byazt.pq.st
    public void re(boolean z) {
        this.gi.put("convert_from_landing_page", Boolean.valueOf(z));
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public void st(zw zwVar, boolean z) {
        if (getContext() == null) {
            return;
        }
        st(uh.i(zwVar), z);
    }

    @Override // com.byazt.sv.l
    public void k(boolean z) {
        this.p = z;
        this.gi.put("has_show_dl_factors", Boolean.valueOf(z));
    }

    @Override // com.byazt.pq.st, com.byazt.sv.l
    public void st(int i) {
        this.gi.put("need_check_compliance", Integer.valueOf(i));
    }

    @Override // com.byazt.sv.l
    public void st(JSONObject jSONObject, boolean z) {
        uh.z();
        HashMap hashMap = new HashMap();
        hashMap.put("material_meta", this.l);
        hashMap.put("context", jf.getContext());
        hashMap.put("is_market_covert", Boolean.valueOf(k()));
        com.byazt.tmb.eb iv = this.l.iv();
        if (iv != null) {
            hashMap.put("download_url", iv.ix());
        }
        Map<String, Object> map = this.gi;
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put("download_status_listener", this.x);
        hashMap.put("event_tag", this.k);
        hashMap.put("source", Integer.valueOf(uh.l(this.k)));
        hashMap.put("dialog_to_landing_page_convert", new com.byazt.vma.st() { // from class: com.byazt.pq.re.2
            @Override // com.byazt.vma.st
            public boolean st(Map<String, Object> map2) {
                re reVar = re.this;
                Context context = reVar.getContext();
                re reVar2 = re.this;
                return reVar.st(context, reVar2.l, reVar2.k);
            }
        });
        hashMap.put("download_popup_manager", dm());
        hashMap.putAll(com.byazt.prg.st.st().st(this.l.hashCode() + this.l.kr()));
        hashMap.put("convert_from_downloader", Boolean.TRUE);
        hashMap.put("download_manager_hash_code", Integer.valueOf(q()));
        hashMap.put("is_feed_register_direct_download", Boolean.valueOf(z));
        HashMap hashMap2 = new HashMap();
        hashMap.put("download_manager_hash_code", Integer.valueOf(q()));
        com.byazt.cg.st.st(this.l, hashMap2, "clickEvent", hashMap, this.k, new HashMap());
    }
}
