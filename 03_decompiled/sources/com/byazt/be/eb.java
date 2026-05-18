package com.byazt.be;

import android.text.TextUtils;
import com.byazt.be.mi;
import com.byazt.iv.uh;
import com.byazt.tmb.dm;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1429, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public final mi lg;
    public static final eb st = new eb(7);
    public static final eb ix = new eb(8);
    public static final eb l = new eb(3);
    public static final eb k = new eb(1);
    public static final eb eb = new eb(5);
    public static final eb re = new eb(9);
    public static final eb mi = new eb(6);
    public static final eb dm = new eb(0);

    private eb(int i) {
        this.lg = new mi(i);
    }

    public static eb st(int i) {
        if (i == 1) {
            return k;
        }
        if (i == 3) {
            return l;
        }
        switch (i) {
            case 5:
                return eb;
            case 6:
                return mi;
            case 7:
                return st;
            case 8:
                return ix;
            case 9:
                return re;
            default:
                return dm;
        }
    }

    public void ix(String str) {
        this.lg.ix(str);
    }

    public void l(String str) {
        this.lg.l(str);
    }

    public static void ix(int i) {
        st(i).lg.st(i);
    }

    public void st(com.byazt.cy.ix ixVar, zw zwVar, boolean z) {
        if (ixVar == null || zwVar == null) {
            return;
        }
        ixVar.k();
        if (dm.st(uh.v(zwVar)).st("forbid_save_cache", new dm.ix.st().st(ixVar).st(zwVar).st())) {
            return;
        }
        if ((zwVar.xr() != null ? zwVar.xr().optInt("save_type") : 0) == 1) {
            return;
        }
        String k2 = ixVar.k();
        String ix2 = com.byazt.hd.st.ix(zwVar.cb().toString());
        long currentTimeMillis = ((((System.currentTimeMillis() / 1000) / 60) / 60) / 3) + uh.f(zwVar);
        long sn = zwVar.sn();
        int sw = zwVar.sw();
        if (zwVar.wp() > 0) {
            sn = Math.min(sn, zwVar.wp());
        }
        this.lg.st(k2, new mi.ix(ix2, zwVar.ci(), sn * 1000, zwVar.nr()), z, currentTimeMillis, sw);
    }

    public zw st(String str, boolean z, long j) {
        mi.ix st2 = this.lg.st(str, z, j);
        if (st2 == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(com.byazt.hd.st.l(st2.l));
            if (dm.st(this.lg.st.ix()).st("forbid_read_cache", new dm.ix.st().st(jSONObject).st())) {
                this.lg.st(str, st2.eb);
                return null;
            }
            zw st3 = com.byazt.hv.st.st(jSONObject);
            st3.dm(true);
            st3.zw(101);
            st3.mi(st2.st);
            st3.dw(st2.eb);
            st3.bg().ix(2);
            return st3;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<zw> st(String str, boolean z, long j, int i, double d) {
        System.currentTimeMillis();
        List<mi.ix> st2 = this.lg.st(str, z, j, i, d);
        if (st2 != null && !st2.isEmpty()) {
            st2.size();
            System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            for (mi.ix ixVar : st2) {
                try {
                    JSONObject jSONObject = new JSONObject(com.byazt.hd.st.l(ixVar.l));
                    if (dm.st(this.lg.st.ix()).st("forbid_read_cache", new dm.ix.st().st(jSONObject).st())) {
                        this.lg.st(str, ixVar.eb);
                    } else {
                        zw st3 = com.byazt.hv.st.st(jSONObject);
                        st3.dm(true);
                        st3.zw(101);
                        st3.mi(ixVar.st);
                        st3.dw(ixVar.eb);
                        st3.bg().ix(2);
                        arrayList.add(st3);
                    }
                } catch (Exception unused) {
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public void st(String str) {
        this.lg.st(str);
    }

    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.lg.st(str, str2);
    }

    public void st(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.lg.st(str, str2, z);
    }

    public void st() {
        this.lg.st();
    }

    public static boolean st(zw zwVar) {
        if (zwVar == null) {
            return false;
        }
        return (zwVar.xr() != null ? zwVar.xr().optInt("save_type") : 0) != 1;
    }
}
