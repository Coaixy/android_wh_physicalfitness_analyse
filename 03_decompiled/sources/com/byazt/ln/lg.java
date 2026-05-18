package com.byazt.ln;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hd.z;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import com.byazt.iv.mi;
import com.byazt.iv.st;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.kl.v;
import com.byazt.tmb.g;
import com.byazt.tmb.iy;
import com.byazt.tmb.zw;
import com.kuaishou.weapon.p0.bo;
import java.io.File;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 402, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static void eb() {
        if (com.byazt.hv.dm.iy().j() != null) {
            com.byazt.hv.dm.iy().j().apply(com.byazt.kz.k.st().st(20).st(Void.class).ix());
        } else {
            ax.k("TTDownload-Util", "下载SDK 初始化失败 ， bridge = null ！！！");
        }
    }

    private static void ix(final zw zwVar, final String str) {
        final com.byazt.iv.st k;
        if (st(zwVar) || (k = com.byazt.hv.dm.iy().k()) == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        k.st(new st.l() { // from class: com.byazt.ln.lg.1
            @Override // com.byazt.iv.st.l, com.byazt.iv.st.InterfaceC0195st
            public void st() {
                if (!tp.st()) {
                    com.byazt.iv.st stVar = com.byazt.iv.st.this;
                    if (stVar != null) {
                        stVar.l();
                        return;
                    }
                    return;
                }
                if (!com.byazt.hmk.ix.st(str)) {
                    lg.ix(zwVar, currentTimeMillis, com.byazt.iv.st.this, str);
                }
                com.byazt.iv.st stVar2 = com.byazt.iv.st.this;
                if (stVar2 != null) {
                    stVar2.l();
                }
            }
        });
    }

    public static String k() {
        try {
            Function<SparseArray<Object>, Object> j = com.byazt.hv.dm.iy().j();
            if (j == null) {
                return bo.e;
            }
            j.apply(com.byazt.kz.k.st().st(1).st(String.class).ix());
            return bo.e;
        } catch (Exception unused) {
            return bo.e;
        }
    }

    public static boolean l() {
        return com.byazt.ixa.eb.st().st(jf.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    private static String re() {
        File st = com.byazt.nt.ix.st(jf.getContext(), Environment.DIRECTORY_DOWNLOADS);
        if (st == null) {
            return null;
        }
        if (!st.exists()) {
            st.mkdirs();
        }
        if (st.exists()) {
            return st.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(zw zwVar, String str) {
        if (zwVar == null) {
            return;
        }
        uh.st(jf.getContext(), str);
    }

    public static void st(String str, zw zwVar) {
        boolean dm;
        try {
            if (jf.getContext() == null || TextUtils.isEmpty(str) || !(dm = g.dm(zwVar))) {
                return;
            }
            iy ps = zwVar.ps();
            if (ps != null && !TextUtils.isEmpty(ps.ix())) {
                ax.k("TTDownload-Util", "含有deepLink");
                if (g.eb(zwVar) != 0) {
                    ax.k("TTDownload-Util", "deepLink过滤 DownConfig.getDownConfigAutoOpen(materialMeta) " + g.eb(zwVar));
                    return;
                }
            }
            if (dm) {
                if (com.byazt.hmk.ix.st(str)) {
                    ax.k("TTDownload-Util", "该app已被激活 pkgName ".concat(String.valueOf(str)));
                } else if (!g.lg(zwVar)) {
                    ix(zwVar, str);
                } else {
                    st(jf.getContext(), zwVar, str);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject ix() {
        v ix = jf.ix();
        if (ix != null && ix.qm() != null) {
            return ix.qm();
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final com.byazt.iv.st stVar, final zw zwVar, String str, String str2, final String str3) {
        if (stVar != null && uh.st(str3)) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String yj = zwVar.yj();
            com.byazt.iv.mi.st(jf.getContext(), yj, str, str2, "立即打开", "退出", new mi.st() { // from class: com.byazt.ln.lg.3
                @Override // com.byazt.iv.mi.st
                public void onDialogBtnNo() {
                    com.byazt.iv.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.l();
                    }
                }

                @Override // com.byazt.iv.mi.st
                public void onDialogBtnYes() {
                    lg.l(zw.this, str3);
                    com.byazt.iv.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.l();
                    }
                }

                @Override // com.byazt.iv.mi.st
                public void onDialogCancel() {
                    com.byazt.iv.st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.l();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(zw zwVar, long j, com.byazt.iv.st stVar, String str) {
        String str2;
        String str3;
        if (zwVar == null) {
            return;
        }
        if (System.currentTimeMillis() - j >= g.m(zwVar) * 1000) {
            if (zwVar.iv() != null) {
                str2 = zwVar.iv().l();
            } else {
                str2 = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str3 = "应用安装完成，是否立即打开 ？";
            } else {
                str3 = "安装完成，是否立即打开 ？";
            }
            ix(stVar, zwVar, str2, str3, str);
            return;
        }
        l(zwVar, str);
    }

    public static String st() {
        String k = com.byazt.hmk.ix.k();
        com.byazt.cy.k f = com.byazt.hv.dm.iy().f();
        if (f == null || f.eb()) {
            return k;
        }
        try {
            return re();
        } catch (Throwable unused) {
            return k;
        }
    }

    private static void st(Context context, final zw zwVar, final String str) {
        String str2;
        String str3;
        if (context == null || zwVar == null || st(zwVar)) {
            return;
        }
        if (zwVar.iv() != null) {
            str2 = zwVar.iv().l();
        } else {
            str2 = "";
        }
        final String str4 = str2;
        if (TextUtils.isEmpty(str4)) {
            str3 = "应用安装完成，是否立即打开 ？";
        } else {
            str3 = "安装完成，是否立即打开 ？";
        }
        final String str5 = str3;
        final com.byazt.iv.st k = com.byazt.hv.dm.iy().k();
        if (k == null) {
            return;
        }
        k.st(new st.l() { // from class: com.byazt.ln.lg.2
            @Override // com.byazt.iv.st.l, com.byazt.iv.st.InterfaceC0195st
            public void st() {
                try {
                    if (!tp.st()) {
                        com.byazt.iv.st stVar = com.byazt.iv.st.this;
                        if (stVar != null) {
                            stVar.l();
                            return;
                        }
                        return;
                    }
                    if (!com.byazt.hmk.ix.st(str)) {
                        lg.ix(com.byazt.iv.st.this, zwVar, str4, str5, str);
                    }
                    com.byazt.iv.st stVar2 = com.byazt.iv.st.this;
                    if (stVar2 != null) {
                        stVar2.l();
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    private static boolean st(zw zwVar) {
        if (zwVar == null || !st(ix())) {
            return false;
        }
        int hb = zwVar.hb();
        String dq = zwVar.dq();
        com.byazt.yk.l st = com.byazt.hv.ix.st();
        if ((TextUtils.isEmpty(dq) || hb != 4) && !st.get("is_landing_page_open_market", false)) {
            return false;
        }
        st.put("is_landing_page_open_market", false);
        return true;
    }

    private static boolean st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        return jSONObject.optInt("enable_open_app_dialog") == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065 A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #0 {all -> 0x0069, blocks: (B:25:0x0003, B:27:0x0009, B:4:0x0021, B:6:0x0027, B:8:0x0033, B:10:0x003f, B:11:0x0043, B:13:0x0049, B:14:0x005f, B:16:0x0065), top: B:24:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0027 A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:25:0x0003, B:27:0x0009, B:4:0x0021, B:6:0x0027, B:8:0x0033, B:10:0x003f, B:11:0x0043, B:13:0x0049, B:14:0x005f, B:16:0x0065), top: B:24:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(boolean r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L20
            boolean r3 = l()     // Catch: java.lang.Throwable -> L69
            if (r3 != 0) goto L20
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L69
            android.content.Context r1 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> L69
            java.io.File r1 = com.byazt.nt.ix.ix(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = android.os.Environment.DIRECTORY_DOWNLOADS     // Catch: java.lang.Throwable -> L69
            r3.<init>(r1, r2)     // Catch: java.lang.Throwable -> L69
            r3.mkdirs()     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = r3.getPath()     // Catch: java.lang.Throwable -> L69
            goto L21
        L20:
            r3 = r0
        L21:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L5f
            java.lang.String r1 = com.byazt.nf.l.st()     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = "mounted"
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L43
            android.content.Context r1 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = android.os.Environment.DIRECTORY_DOWNLOADS     // Catch: java.lang.Throwable -> L69
            java.io.File r1 = com.byazt.nt.ix.st(r1, r2)     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L43
            java.lang.String r3 = r1.getPath()     // Catch: java.lang.Throwable -> L69
        L43:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L5f
            android.content.Context r3 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> L69
            java.io.File r3 = com.byazt.nt.ix.st(r3)     // Catch: java.lang.Throwable -> L69
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L69
            java.lang.String r2 = android.os.Environment.DIRECTORY_DOWNLOADS     // Catch: java.lang.Throwable -> L69
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L69
            r1.mkdirs()     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = r1.getPath()     // Catch: java.lang.Throwable -> L69
        L5f:
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L69
            if (r1 != 0) goto L69
            com.byazt.iv.t.st()     // Catch: java.lang.Throwable -> L69
            r0 = r3
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ln.lg.st(boolean):java.lang.String");
    }

    public static void st(Runnable runnable, zw zwVar) {
        if (zwVar == null || runnable == null) {
            return;
        }
        if (g.f(zwVar)) {
            com.byazt.nf.mi.st((Runnable) new com.byazt.id.lg("tt_download_toast") { // from class: com.byazt.ln.lg.4
                @Override // java.lang.Runnable
                public void run() {
                    z.st(jf.getContext(), "即将跳转到应用商店...", 1);
                }
            });
            q.re().postDelayed(runnable, 500L);
        } else {
            com.byazt.nf.mi.st(runnable);
        }
    }
}
