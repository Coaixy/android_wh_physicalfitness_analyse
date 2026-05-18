package com.byazt.ha;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ix;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.mi;
import com.byazt.iv.st;
import com.byazt.iv.uh;
import com.byazt.iv.ut;
import com.byazt.tmb.an;
import com.byazt.tmb.i;
import com.byazt.tmb.iy;
import com.byazt.tmb.j;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 736, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l implements com.byazt.vma.st {
    public iy eb;
    public zw ix;
    public Context k;
    public String l;
    public boolean lg;
    public boolean m;
    public String sl;
    public com.byazt.vma.st st;
    public com.byazt.jx.ix t;
    public com.byazt.sv.l v;
    public boolean re = false;
    public boolean mi = false;
    public Function<SparseArray<Object>, Object> dm = com.byazt.hv.dm.iy().j();

    public l(com.byazt.vma.st stVar, zw zwVar, String str, iy iyVar, Context context) {
        this.st = stVar;
        this.ix = zwVar;
        this.l = str;
        this.k = context;
        this.eb = iyVar;
    }

    public void ix(boolean z) {
        this.mi = z;
    }

    public void l(boolean z) {
        this.lg = z;
    }

    private boolean ix() {
        String l = i.l(this.ix, this.sl);
        zw zwVar = this.ix;
        Context context = this.k;
        String str = this.l;
        com.byazt.yfb.st stVar = new com.byazt.yfb.st(zwVar, context, str, uh.l(str));
        stVar.l(true);
        stVar.st(l);
        stVar.st(this.t);
        return stVar.st((Map<String, Object>) new HashMap());
    }

    private String l(String str) {
        zw zwVar;
        j dk;
        if (TextUtils.isEmpty(str) || (zwVar = this.ix) == null || !an.st(zwVar) || (dk = this.ix.dk()) == null) {
            return str;
        }
        try {
            String l = dk.l();
            String k = dk.k();
            Map<String, String> st = com.byazt.iv.zw.st(str);
            st.put("live_short_touch_params", l);
            st.put("extra_pangle_scheme_params", k);
            String st2 = com.byazt.iv.zw.st(str, st);
            com.byazt.hv.ix.st().put("is_reward_deep_link_to_live", true);
            return st2;
        } catch (Exception unused) {
            return str;
        }
    }

    public void st(com.byazt.jx.ix ixVar) {
        this.t = ixVar;
    }

    public void st(boolean z) {
        this.re = z;
    }

    public void st(com.byazt.sv.l lVar) {
        this.v = lVar;
    }

    public void st(String str) {
        this.sl = str;
    }

    private iy st() {
        iy iyVar = this.eb;
        return iyVar == null ? new iy() : iyVar;
    }

    public String ix(String str) {
        Uri parse;
        return (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || TextUtils.isEmpty(parse.getScheme())) ? "" : parse.getScheme().toLowerCase(Locale.US);
    }

    public Boolean st(Map<String, Object> map, String str, JSONObject jSONObject) {
        String l = l(str);
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        iy.st((String) null);
        Uri parse = Uri.parse(l);
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.setData(parse);
        if (this.re) {
            com.byazt.zc.k.ix(this.ix, this.l, "lp_open_dpl", ix(l));
        }
        boolean gi = uh.gi();
        try {
            jSONObject.putOpt("is_lp", Boolean.valueOf(this.re));
            jSONObject.putOpt("can_qry_pkg", Boolean.valueOf(gi));
        } catch (Exception unused) {
        }
        if (gi) {
            boolean st = uh.st(intent);
            boolean xv = jf.ix().xv();
            try {
                jSONObject.putOpt("installed", Boolean.valueOf(st));
                jSONObject.putOpt("ignore", Boolean.valueOf(xv));
            } catch (Exception unused2) {
            }
            if (!st && !xv) {
                st(map, true, (Throwable) null);
                st(1);
                return null;
            }
            return st(map, intent, true, jSONObject);
        }
        try {
            jSONObject.putOpt("installed_douyin", Boolean.valueOf(com.byazt.ie.st.st(l)));
            String gi2 = uh.gi(this.ix);
            if (gi2 != null && gi2.length() > 0) {
                jSONObject.putOpt("installed_other", Boolean.valueOf(uh.ix(gi2)));
            }
            jSONObject.putOpt("pkg", gi2);
        } catch (Throwable unused3) {
        }
        return st(map, intent, false, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(final Intent intent, final boolean z) {
        String str;
        String concat;
        zw zwVar = this.ix;
        if (zwVar == null || this.k == null || intent == null) {
            return;
        }
        if (zwVar.iv() != null) {
            str = this.ix.iv().l();
        } else {
            str = "";
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            concat = "是否立即打开应用";
        } else {
            concat = "是否立即打开".concat(String.valueOf(str2));
        }
        String str3 = concat;
        com.byazt.iv.mi.st(this.k, this.ix.yj(), str2, str3, "立即打开", "退出", new mi.st() { // from class: com.byazt.ha.l.3
            @Override // com.byazt.iv.mi.st
            public void onDialogBtnNo() {
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogBtnYes() {
                HashMap hashMap = new HashMap();
                hashMap.put("source", "DeepLinkConverter");
                com.byazt.zc.k.dm(l.this.ix, l.this.l, "open_url_app", hashMap);
                com.byazt.hd.ix.st(l.this.k, intent, new ix.st() { // from class: com.byazt.ha.l.3.1
                    @Override // com.byazt.hd.ix.st
                    public void st() {
                        com.byazt.zc.dm.st().st(l.this.ix, l.this.l, false, z);
                        com.byazt.zc.k.st(l.this.ix, l.this.l, "deeplink_success_realtime", (Throwable) null);
                    }

                    @Override // com.byazt.hd.ix.st
                    public void st(Throwable th) {
                        com.byazt.zc.k.st(l.this.ix, l.this.l, "deeplink_fail_realtime", th);
                    }
                }, TextUtils.equals("main", UMModuleRegister.INNER));
            }

            @Override // com.byazt.iv.mi.st
            public void onDialogCancel() {
            }
        });
    }

    private Boolean st(JSONObject jSONObject) {
        Boolean valueOf;
        try {
            jSONObject.putOpt("tag", this.sl);
        } catch (JSONException unused) {
        }
        if (TextUtils.isEmpty(this.sl) || !i.st(this.ix, this.sl)) {
            return null;
        }
        int ix = i.ix(this.ix, this.sl);
        if (ix != 1) {
            valueOf = st(new HashMap(), i.l(this.ix, this.sl), jSONObject);
        } else {
            valueOf = Boolean.valueOf(ix());
        }
        try {
            jSONObject.putOpt("convert_type", Integer.valueOf(ix));
            jSONObject.putOpt("dpl_result", valueOf);
        } catch (JSONException unused2) {
        }
        return valueOf;
    }

    private Boolean st(final Map<String, Object> map, Intent intent, final boolean z, JSONObject jSONObject) {
        uh.l(intent);
        final boolean ix = com.byazt.cg.st.ix(map);
        st(intent, ix);
        HashMap hashMap = new HashMap();
        hashMap.put("source", "DeepLinkConverter");
        if (this.mi) {
            boolean st = st(this.l, "open_fallback_url", this.ix, map);
            if (!st) {
                com.byazt.zc.k.dm(this.ix, this.l, "open_url_app", hashMap);
            }
            try {
                jSONObject.putOpt("intercept", Boolean.valueOf(st));
            } catch (JSONException unused) {
            }
        } else {
            com.byazt.zc.k.dm(this.ix, this.l, "open_url_app", hashMap);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        com.byazt.hd.ix.st(this.k, intent, new ix.st() { // from class: com.byazt.ha.l.1
            @Override // com.byazt.hd.ix.st
            public void st() {
                atomicBoolean.set(true);
                if (l.this.re) {
                    com.byazt.zc.k.st(l.this.ix, l.this.l, "lp_openurl", (Throwable) null);
                    com.byazt.zc.k.st(l.this.ix, l.this.l, "lp_deeplink_success_realtime", (Throwable) null);
                } else {
                    com.byazt.zc.k.st(l.this.ix, l.this.l, "deeplink_success_realtime", (Throwable) null);
                }
                com.byazt.zc.dm.st().st(l.this.ix, l.this.l, l.this.re, ix);
                l.this.st(0);
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
                atomicBoolean.set(false);
                l.this.st((Map<String, Object>) map, z, th);
                l.this.st(3);
            }
        }, TextUtils.equals("main", UMModuleRegister.INNER));
        return Boolean.valueOf(atomicBoolean.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i) {
        zw zwVar = this.ix;
        if (zwVar == null || zwVar.fj() != 1) {
            return;
        }
        com.byazt.zc.k.st(this.ix, this.l, 1, 1, i, z.dm());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(java.util.Map<java.lang.String, java.lang.Object> r5, boolean r6, java.lang.Throwable r7) {
        /*
            r4 = this;
            boolean r0 = r4.mi
            if (r0 == 0) goto Lf
            if (r6 != 0) goto Lf
            com.byazt.tmb.zw r6 = r4.ix
            java.lang.String r0 = r4.l
            java.lang.String r1 = "open_fallback_download"
            com.byazt.zc.k.l(r6, r0, r1)
        Lf:
            if (r7 == 0) goto L20
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r0 = "throwable"
            java.lang.String r1 = r7.getMessage()
            r6.put(r0, r1)
            goto L21
        L20:
            r6 = 0
        L21:
            boolean r0 = r4.mi
            java.lang.String r1 = "open_fallback_url"
            if (r0 == 0) goto L41
            com.byazt.tmb.zw r0 = r4.ix
            java.lang.String r2 = r4.l
            java.lang.String r3 = "lp_openurl_failed"
            com.byazt.zc.k.l(r0, r2, r3)
            boolean r0 = r4.m
            if (r0 != 0) goto L48
            java.lang.String r0 = r4.l
            com.byazt.tmb.zw r2 = r4.ix
            boolean r5 = r4.st(r0, r1, r2, r5)
            if (r5 != 0) goto L48
            r5 = 1
            r4.m = r5
        L41:
            com.byazt.tmb.zw r5 = r4.ix
            java.lang.String r0 = r4.l
            com.byazt.zc.k.dm(r5, r0, r1, r6)
        L48:
            boolean r5 = r4.lg
            if (r5 == 0) goto L4d
            return
        L4d:
            boolean r5 = r4.mi
            if (r5 == 0) goto L58
            boolean r5 = r4.re
            if (r5 == 0) goto L58
            java.lang.String r5 = "lp_deeplink_fail_realtime"
            goto L5a
        L58:
            java.lang.String r5 = "deeplink_fail_realtime"
        L5a:
            com.byazt.tmb.zw r6 = r4.ix
            java.lang.String r0 = r4.l
            com.byazt.zc.k.st(r6, r0, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ha.l.st(java.util.Map, boolean, java.lang.Throwable):void");
    }

    private boolean st(String str, String str2, zw zwVar, Map<String, Object> map) {
        if (this.dm == null) {
            return false;
        }
        Object apply = this.dm.apply(com.byazt.kz.k.st().st(2).st(Boolean.class).st(0, new ut().st("tagIntercept", str).st("label", str2).st("hashCode", Integer.valueOf(st.k(map))).st("meta", zwVar.cb().toString())).ix());
        return apply != null && ((Boolean) apply).booleanValue();
    }

    public void st(final Intent intent, final boolean z) {
        final com.byazt.iv.st k;
        final long currentTimeMillis = System.currentTimeMillis();
        zw zwVar = this.ix;
        if (zwVar == null || intent == null || this.k == null) {
            return;
        }
        iy ps = zwVar.ps();
        if (ps != null && ps.l() == 2 && !ps.st() && com.byazt.hv.ix.st().get("dpl_reject_by_dialog", false)) {
            com.byazt.hv.ut.st(this.ix, this.l, z);
        } else if (this.ix.zo() && (k = com.byazt.hv.dm.iy().k()) != null) {
            k.st(new st.l() { // from class: com.byazt.ha.l.2
                @Override // com.byazt.iv.st.l, com.byazt.iv.st.InterfaceC0195st
                public void st() {
                    if (System.currentTimeMillis() - currentTimeMillis <= 3000) {
                        l.this.ix(intent, z);
                    }
                    com.byazt.iv.st stVar = k;
                    if (stVar != null) {
                        stVar.l();
                    }
                }
            });
        }
    }

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        Object valueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            Boolean st = st(jSONObject);
            try {
                if (st != null && st.booleanValue()) {
                    try {
                        jSONObject.putOpt("dpa_sub", Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                    jSONObject.putOpt("uchain", Boolean.TRUE);
                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                    jSONObject.putOpt("req_id", this.ix.kr());
                    valueOf = Boolean.valueOf(this.ix.ix());
                } else {
                    iy st2 = st();
                    if (st2 == null) {
                        st2 = this.ix.ps();
                    }
                    if (st2 != null && !TextUtils.isEmpty(st2.ix())) {
                        String ix = st2.ix();
                        Boolean st3 = st(map, ix, jSONObject);
                        try {
                            jSONObject.putOpt("dpl_result", st3);
                            jSONObject.putOpt("url", ix);
                        } catch (Exception unused2) {
                        }
                        if (st2.eb() == 2 && this.v != null && !this.mi && (st3 == null || !st3.booleanValue())) {
                            this.v.l(false);
                            this.v.st(this.ix, com.byazt.cg.st.st(map));
                            jSONObject.putOpt("uchain", Boolean.TRUE);
                            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                            jSONObject.putOpt("req_id", this.ix.kr());
                            valueOf = Boolean.valueOf(this.ix.ix());
                        } else {
                            if (st3 != null && !this.mi) {
                                return st3.booleanValue();
                            }
                            if (this.mi && (st3 == null || !st3.booleanValue())) {
                                try {
                                    jSONObject.putOpt("uchain", Boolean.TRUE);
                                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                                    jSONObject.putOpt("req_id", this.ix.kr());
                                    jSONObject.putOpt("web_meta", Boolean.valueOf(this.ix.ix()));
                                } catch (Exception unused3) {
                                }
                                ax.st().st("open_detail_page", "native", 0, jSONObject);
                                com.byazt.vma.st stVar = this.st;
                                return stVar != null && stVar.st(map);
                            }
                            try {
                                jSONObject.putOpt("uchain", Boolean.TRUE);
                                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                                jSONObject.putOpt("req_id", this.ix.kr());
                                jSONObject.putOpt("web_meta", Boolean.valueOf(this.ix.ix()));
                            } catch (Exception unused4) {
                            }
                            ax.st().st("open_detail_page", "native", 0, jSONObject);
                            return false;
                        }
                    }
                    try {
                        jSONObject.putOpt("dpl_null", Boolean.TRUE);
                    } catch (Exception unused5) {
                    }
                    com.byazt.vma.st stVar2 = this.st;
                    r9 = stVar2 != null && stVar2.st(map);
                    jSONObject.putOpt("uchain", Boolean.TRUE);
                    jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                    jSONObject.putOpt("req_id", this.ix.kr());
                    valueOf = Boolean.valueOf(this.ix.ix());
                }
                jSONObject.putOpt("web_meta", valueOf);
            } catch (Exception unused6) {
            }
            ax.st().st("open_detail_page", "native", 0, jSONObject);
            return r9;
        } finally {
            try {
                jSONObject.putOpt("uchain", Boolean.TRUE);
                jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.ix.tj()));
                jSONObject.putOpt("req_id", this.ix.kr());
                jSONObject.putOpt("web_meta", Boolean.valueOf(this.ix.ix()));
            } catch (Exception unused7) {
            }
            ax.st().st("open_detail_page", "native", 0, jSONObject);
        }
    }
}
