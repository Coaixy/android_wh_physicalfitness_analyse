package com.byazt.nc;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.hv.x;
import com.byazt.nf.mi;
import com.byazt.tmb.ax;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public ix eb;
    public final Context ix;
    public final AtomicBoolean k = new AtomicBoolean(true);
    public String l;
    public final zw st;

    public interface ix {
        void st();

        void st(String str, boolean z);
    }

    public interface st {
        void st();
    }

    public l(zw zwVar, Context context) {
        this.st = zwVar;
        this.ix = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(ax axVar) {
        if (this.k.getAndSet(false)) {
            ix(axVar);
        }
    }

    private void ix(final ax axVar) {
        if (axVar == null) {
            return;
        }
        try {
            jf.st().st(axVar.ix(), new x.l<com.byazt.kf.ix>() { // from class: com.byazt.nc.l.3
                @Override // com.byazt.hv.x.l
                public void st(int i, String str) {
                    l.this.st();
                    l.this.l(axVar);
                }

                @Override // com.byazt.hv.x.l
                public void st(com.byazt.kf.ix ixVar) {
                    if (ixVar == null || !ixVar.lg() || TextUtils.isEmpty(ixVar.eb())) {
                        l.this.st();
                        l.this.l(axVar);
                    } else {
                        try {
                            l.this.st(new JSONObject(ixVar.eb()));
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public l st(String str) {
        this.l = str;
        return this;
    }

    private void ix(JSONObject jSONObject) {
        boolean optBoolean = jSONObject.optBoolean("is_apply_coupon");
        String optString = jSONObject.optString("error_type");
        if (optBoolean && "success".equals(optString)) {
            com.byazt.zc.k.ix(this.st, this.l, 1);
        } else if (optBoolean && "has_applied".equals(optString)) {
            com.byazt.zc.k.ix(this.st, this.l, 2);
        } else if (!optBoolean) {
            com.byazt.zc.k.ix(this.st, this.l, 3);
        }
        if (this.eb != null) {
            if (optBoolean && "success".equals(optString)) {
                this.eb.st();
            } else {
                this.eb.st(optString, optBoolean);
            }
        }
    }

    public void st(ix ixVar) {
        this.eb = ixVar;
    }

    public static boolean st(zw zwVar, boolean z) {
        ax sc = zwVar != null ? zwVar.sc() : null;
        return sc != null && sc.st(z);
    }

    public int st(final st stVar) {
        zw zwVar = this.st;
        ax sc = zwVar != null ? zwVar.sc() : null;
        st(sc);
        ix(sc);
        q.re().postDelayed(new Runnable() { // from class: com.byazt.nc.l.1
            @Override // java.lang.Runnable
            public void run() {
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st();
                }
            }
        }, 500L);
        return 1;
    }

    private void st(ax axVar) {
        if (axVar == null || TextUtils.isEmpty(axVar.k())) {
            return;
        }
        final String k = axVar.k();
        mi.st(new Runnable() { // from class: com.byazt.nc.l.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    z.ix(l.this.ix.getApplicationContext(), k, 0, 17, 0, 0);
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        com.byazt.zc.k.ix(this.st, this.l, 4);
        ix ixVar = this.eb;
        if (ixVar != null) {
            ixVar.st("net_fail", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONObject jSONObject) {
        try {
            if (jSONObject.has("is_apply_coupon")) {
                ix(jSONObject);
            }
        } catch (Throwable unused) {
            st();
        }
    }
}
