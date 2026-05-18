package com.byazt.yd;

import android.text.TextUtils;
import com.byazt.fq.dm;
import com.byazt.hv.c;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.uh;
import com.byazt.iv.vr;
import com.byazt.tmb.dm;
import com.byazt.tmb.ds;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 744, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends com.byazt.yd.st {
    public volatile com.byazt.yk.l dm = null;
    public com.byazt.yk.l lg = vr.st(ix("tt_materialMeta"));
    public ix mi;

    @com.byazt.od.st(st = {0, 1, 744, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public class ix extends lg {
        public ds ix;

        public ix(ds dsVar) {
            super("WriteCacheTask");
            this.ix = dsVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            st();
        }

        public void st(ds dsVar) {
            this.ix = dsVar;
        }

        private void st() {
            try {
                int st = dm.st(this.ix);
                if (st <= 0) {
                    return;
                }
                String str = k.this.lg.get("net_ad_already_shown", "");
                if (!TextUtils.isEmpty(str) && str.equals(this.ix.st().kr())) {
                    com.byazt.uk.st.st("lqmt", "该缓存已show-则不再save： rit: " + st + "   reqId: " + this.ix.st().kr());
                    return;
                }
                JSONObject l = this.ix.ix().l();
                if (l != null) {
                    k.this.lg.put("materialMeta".concat(String.valueOf(st)), l.toString());
                }
                k.this.lg.put("net_ad_save_success".concat(String.valueOf(st)), this.ix.st().kr());
                com.byazt.uk.st.st("lqmt", "缓存成功： rit: " + st + "   reqId: " + this.ix.st().kr());
            } catch (Throwable unused) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 744, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public boolean st = true;
        public long ix = 0;
        public long l = 0;
        public long k = 0;
    }

    private com.byazt.yk.l eb() {
        if (this.dm == null) {
            this.dm = vr.st(ix("tt_splash"));
        }
        return this.dm;
    }

    private boolean k(final String str) {
        final st l = l(str);
        if (l.st) {
            ax.st().mi(new com.byazt.lvb.st() { // from class: com.byazt.yd.k.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    st stVar = l;
                    long j = stVar.k - stVar.ix;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("available_type", 0);
                    jSONObject.putOpt("creative_timeout_duration", Long.valueOf(j / 3600));
                    return com.byazt.ir.ix.ix().st(4).l(str).ix(jSONObject.toString());
                }
            });
        }
        eb ebVar = this.re;
        long j = ebVar == null ? 0L : ebVar.st;
        if (j <= 0 || l.ix * 1000 >= j) {
            return l.st;
        }
        return true;
    }

    private st l(String str) {
        st stVar = new st();
        if (TextUtils.isEmpty(str)) {
            return stVar;
        }
        com.byazt.yk.l eb = eb();
        long j = eb.get("expiration" + str, 0L);
        long j2 = eb.get("update" + str, 0L);
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        stVar.st = currentTimeMillis < j2 || currentTimeMillis >= j;
        stVar.ix = j2;
        stVar.l = j;
        stVar.k = currentTimeMillis;
        return stVar;
    }

    private com.byazt.tmb.st re(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = this.lg.get("materialMeta" + str, (String) null);
        if (!TextUtils.isEmpty(str2)) {
            try {
                c.st st2 = c.st.st(new JSONObject(str2));
                if (st2 != null) {
                    com.byazt.tmb.st stVar = st2.dm;
                    if (stVar != null) {
                        return stVar;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    @Override // com.byazt.yd.st
    public void ix() {
    }

    @Override // com.byazt.yd.st
    public void st(String str, String str2, boolean z, boolean z2, Object obj) {
    }

    private String ix(String str) {
        dm.l st2 = com.byazt.tmb.dm.st(3);
        return (st2 == null || st2.dm()) ? str + "_7421" : str;
    }

    @Override // com.byazt.yd.st
    public void st(ds dsVar, com.byazt.cy.ix ixVar, boolean z) {
        int st2;
        if (dsVar != null && (st2 = com.byazt.fq.dm.st(dsVar)) > 0) {
            st(st2, dsVar.st().sn());
            st(dsVar);
        }
    }

    private void eb(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.yk.l eb = eb();
        this.lg.remove("materialMeta" + str);
        if (eb != null) {
            eb.remove("has_ad_cache" + str);
            eb.remove("expiration" + str);
        }
        com.byazt.uk.st.st("lqmt", "清除成功： rit: " + str);
    }

    private void st(ds dsVar) {
        ix ixVar = this.mi;
        if (ixVar == null) {
            this.mi = new ix(dsVar);
        } else {
            ixVar.st(dsVar);
        }
        mi.st(this.mi, 10);
    }

    public static void k() {
        jf.ix().iz();
    }

    private void st(int i, long j) {
        com.byazt.yk.l eb = eb();
        eb.put("expiration" + i, j);
        eb.put("update" + i, System.currentTimeMillis() / 1000);
        eb.put("has_ad_cache" + i, true);
    }

    @Override // com.byazt.yd.st
    public void l() {
        try {
            vr.st(ix("tt_materialMeta")).clear();
            vr.st(ix("tt_splash")).clear();
        } catch (Throwable unused) {
        }
    }

    private boolean st(com.byazt.xo.mi miVar, String str) {
        if (st(str)) {
            return true;
        }
        if (miVar != null) {
            miVar.k(0);
            miVar.ix(1);
            miVar.st("no cache");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: all -> 0x004f, TryCatch #1 {all -> 0x004f, blocks: (B:28:0x0022, B:30:0x0028, B:32:0x0032, B:15:0x0041, B:16:0x0044, B:24:0x0051), top: B:27:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #1 {all -> 0x004f, blocks: (B:28:0x0022, B:30:0x0028, B:32:0x0032, B:15:0x0041, B:16:0x0044, B:24:0x0051), top: B:27:0x0022 }] */
    @Override // com.byazt.yd.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.xo.mi r3, java.lang.String r4, com.byazt.yd.st.InterfaceC0316st r5, com.byazt.yd.eb r6) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L64
            if (r5 != 0) goto L9
            goto L64
        L9:
            r2.re = r6
            boolean r3 = r2.st(r3, r4)
            if (r3 != 0) goto L15
            r5.st()
            return
        L15:
            r3 = 0
            com.byazt.tmb.st r6 = r2.re(r4)     // Catch: java.lang.Throwable -> L54
            com.byazt.xo.re r0 = new com.byazt.xo.re     // Catch: java.lang.Throwable -> L54
            r1 = 1
            r0.<init>(r6, r1)     // Catch: java.lang.Throwable -> L54
            if (r6 == 0) goto L3e
            java.util.List r1 = r6.ix()     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L3e
            java.util.List r1 = r6.ix()     // Catch: java.lang.Throwable -> L4f
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4f
            if (r1 != 0) goto L3e
            java.util.List r6 = r6.ix()     // Catch: java.lang.Throwable -> L4f
            r1 = 0
            java.lang.Object r6 = r6.get(r1)     // Catch: java.lang.Throwable -> L4f
            com.byazt.tmb.zw r6 = (com.byazt.tmb.zw) r6     // Catch: java.lang.Throwable -> L4f
            goto L3f
        L3e:
            r6 = r3
        L3f:
            if (r6 == 0) goto L44
            r0.st(r6)     // Catch: java.lang.Throwable -> L4f
        L44:
            com.byazt.qd.ix r1 = com.byazt.qd.ix.st()     // Catch: java.lang.Throwable -> L4f
            int r6 = r1.l(r6)     // Catch: java.lang.Throwable -> L4f
            r1 = 3
            if (r6 == r1) goto L51
        L4f:
            r3 = r0
            goto L54
        L51:
            r0.st(r3)     // Catch: java.lang.Throwable -> L4f
        L54:
            r5.st(r3)
            com.byazt.eb.eb r3 = com.byazt.eb.eb.st()
            boolean r3 = r3.m()
            if (r3 != 0) goto L64
            r2.eb(r4)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yd.k.st(com.byazt.xo.mi, java.lang.String, com.byazt.yd.st$st, com.byazt.yd.eb):void");
    }

    public boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.byazt.yk.l eb = eb();
        StringBuilder sb = new StringBuilder("has_ad_cache");
        sb.append(str);
        return eb.get(sb.toString(), false) && !k(str);
    }

    @Override // com.byazt.yd.st
    public void st(com.byazt.zk.k<com.byazt.xo.lg, com.byazt.xo.mi> kVar, zw zwVar, com.byazt.cy.ix ixVar, boolean z) {
        if (zwVar == null) {
            return;
        }
        if (z) {
            this.lg.put("net_ad_already_shown", zwVar.kr());
        }
        if (this.eb.get()) {
            return;
        }
        String str = this.lg.get("net_ad_save_success" + uh.sl(zwVar), "");
        if (TextUtils.isEmpty(str) || !str.equals(zwVar.kr())) {
            return;
        }
        this.eb.set(true);
        com.byazt.uk.st.st("lqmt", "计划清除缓存 reqId:  " + str);
        eb(ixVar != null ? ixVar.k() : null);
        if (kVar != null) {
            kVar.st();
        }
    }

    @Override // com.byazt.yd.st
    public void st(String str, zw zwVar) {
        eb(str);
    }
}
