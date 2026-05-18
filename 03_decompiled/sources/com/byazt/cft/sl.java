package com.byazt.cft;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.cft.m;
import com.byazt.ys.ax;
import com.byazt.ys.e;
import com.byazt.ys.q;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 37, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class sl extends m implements com.byazt.per.k {
    public com.byazt.vp.st e;
    public final com.byazt.per.ix g;
    public com.byazt.ihi.st ix;
    public final com.byazt.per.l q;
    public com.byazt.ihi.ix st;

    @com.byazt.od.st(st = {0, 1, 37, 1132})
    public class st implements com.byazt.per.ix {
        public volatile boolean ix;
        public final Handler k;
        public volatile boolean l;

        private st() {
            this.ix = false;
            this.l = false;
            this.k = new Handler(Looper.getMainLooper());
        }

        private void dm() {
            this.k.postDelayed(new Runnable() { // from class: com.byazt.cft.sl.st.2
                @Override // java.lang.Runnable
                public void run() {
                    if (st.this.l || st.this.ix) {
                        st.this.mi();
                        return;
                    }
                    sl.this.st(new com.byazt.ucq.st() { // from class: com.byazt.cft.sl.st.2.1
                        @Override // com.byazt.ucq.st
                        public float ix() {
                            if (sl.this.re != null) {
                                return r0.dw();
                            }
                            return 0.0f;
                        }

                        @Override // com.byazt.ucq.st
                        @Nullable
                        public Map<String, Object> k() {
                            return new HashMap();
                        }

                        @Override // com.byazt.ucq.st
                        @Nullable
                        public String l() {
                            com.byazt.wf.ix ixVar = sl.this.re;
                            return ixVar != null ? ixVar.c() : "";
                        }

                        @Override // com.byazt.ucq.st
                        public boolean st() {
                            return true;
                        }
                    });
                    st.this.mi();
                }
            }, com.byazt.jyd.ix.st().re());
        }

        @Override // com.byazt.rnh.st
        public void eb() {
            sl.this.eb();
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0141  */
        @Override // com.byazt.rnh.st
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void g_() {
            /*
                Method dump skipped, instructions count: 387
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.cft.sl.st.g_():void");
        }

        @Override // com.byazt.rnh.st
        public void h_() {
            String str;
            String str2;
            long j;
            String str3;
            if (e.st()) {
                com.byazt.esl.l lVar = sl.this.k;
                if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                    if (!e.l()) {
                        String st = q.st();
                        sl slVar = sl.this;
                        com.byazt.vmi.re.st(slVar.k, slVar.re, 5, 1, 0, st);
                        return;
                    } else if (e.dm()) {
                        str3 = q.st();
                        if (!sl.this.c() && sl.this.ix != null) {
                            sl.this.ix.j_();
                        }
                        str = str3;
                    }
                }
                str3 = null;
                if (!sl.this.c()) {
                    sl.this.ix.j_();
                }
                str = str3;
            } else {
                if (sl.this.ix != null) {
                    sl.this.ix.j_();
                }
                str = null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (q.st(sl.this.k)) {
                String ix = q.ix();
                j = System.currentTimeMillis() - currentTimeMillis;
                str2 = ix;
            } else {
                str2 = null;
                j = -1;
            }
            com.byazt.wq.st.eb(sl.this.eb);
            sl slVar2 = sl.this;
            com.byazt.esl.l lVar2 = slVar2.k;
            com.byazt.vmi.re.ix(lVar2, slVar2.re, 0, str2, j, str, lVar2.mp());
        }

        @Override // com.byazt.rnh.st
        public void k() {
            if (!e.st()) {
                sl.this.dw();
                if (sl.this.e.st()) {
                    sl.this.e.eb();
                }
                if (sl.this.ix != null) {
                    sl.this.ix.k();
                    return;
                }
                return;
            }
            com.byazt.esl.l lVar = sl.this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.l()) {
                    String st = q.st();
                    sl slVar = sl.this;
                    com.byazt.vmi.re.st(slVar.k, slVar.re, 1, 1, 0, st);
                    return;
                }
                sl slVar2 = sl.this;
                com.byazt.vmi.re.st(slVar2.k, slVar2.re, 1, 0, 0, (String) null);
            }
            if (sl.this.c()) {
                return;
            }
            sl.this.dw();
            if (sl.this.e.st()) {
                sl.this.e.eb();
            }
            if (sl.this.ix != null) {
                sl.this.ix.k();
            }
        }

        @Override // com.byazt.rnh.st
        public void l() {
            mi();
            this.l = true;
            if (!e.st()) {
                sl.this.dw();
                if (sl.this.ix != null) {
                    sl.this.ix.l();
                    return;
                }
                return;
            }
            com.byazt.esl.l lVar = sl.this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.l()) {
                    String st = q.st();
                    sl slVar = sl.this;
                    com.byazt.vmi.re.st(slVar.k, slVar.re, 2, 1, 0, st);
                    return;
                }
                sl slVar2 = sl.this;
                com.byazt.vmi.re.st(slVar2.k, slVar2.re, 2, 0, 0, (String) null);
            }
            if (sl.this.c()) {
                return;
            }
            sl.this.dw();
            if (sl.this.ix != null) {
                sl.this.ix.l();
            }
        }

        public void mi() {
            this.k.removeCallbacksAndMessages(null);
        }

        @Override // com.byazt.rnh.st
        public void re() {
            mi();
            this.ix = true;
            if (!e.st()) {
                sl.this.dw();
                if (sl.this.e.st()) {
                    sl.this.e.ix();
                }
                if (sl.this.ix != null) {
                    sl.this.ix.re();
                    return;
                }
                return;
            }
            com.byazt.esl.l lVar = sl.this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.l()) {
                    String st = q.st();
                    sl slVar = sl.this;
                    com.byazt.vmi.re.st(slVar.k, slVar.re, 3, 1, 0, st);
                    return;
                }
                sl slVar2 = sl.this;
                com.byazt.vmi.re.st(slVar2.k, slVar2.re, 3, 0, 0, (String) null);
            }
            if (sl.this.c()) {
                return;
            }
            sl.this.dw();
            if (sl.this.e.st()) {
                sl.this.e.ix();
            }
            if (sl.this.ix != null) {
                sl.this.ix.re();
            }
        }

        @Override // com.byazt.rnh.st
        public void st(@NonNull com.byazt.ucq.st stVar) {
        }

        @Override // com.byazt.rnh.st
        public void st(@NonNull com.byazt.rc.st stVar) {
            String str;
            long j;
            long currentTimeMillis = System.currentTimeMillis();
            if (q.st(sl.this.k)) {
                str = q.ix();
                j = System.currentTimeMillis() - currentTimeMillis;
            } else {
                str = null;
                j = -1;
            }
            String str2 = str;
            long j2 = j;
            sl slVar = sl.this;
            com.byazt.vmi.re.st(slVar.k, slVar.re, stVar, 1, 0, str2, j2);
            sl.this.l(stVar);
        }
    }

    public sl(Context context) {
        super(context);
        this.q = new com.byazt.per.l() { // from class: com.byazt.cft.sl.4
            public final st ix;

            {
                this.ix = new st();
            }

            @Override // com.byazt.okc.st
            public void eb() {
            }

            @Override // com.byazt.okc.st
            public void ix() {
                this.ix.h_();
            }

            @Override // com.byazt.okc.st
            public void k() {
            }

            @Override // com.byazt.okc.st
            public void l() {
                this.ix.l();
            }

            @Override // com.byazt.okc.st
            public void st() {
                this.ix.g_();
            }

            @Override // com.byazt.okc.st
            public void st(@NonNull com.byazt.rc.st stVar) {
                this.ix.st(stVar);
            }
        };
        this.g = new st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.sl.3
            @Override // java.lang.Runnable
            public void run() {
                if (sl.this.ix != null) {
                    sl.this.ix.st(stVar);
                }
            }
        });
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void dm() {
        com.byazt.ihi.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.ix();
        }
    }

    @Override // com.byazt.ihi.st
    public void eb() {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, (com.byazt.rc.st) null, 2, 0, str, j);
        com.byazt.ihi.st stVar = this.ix;
        if (stVar != null) {
            stVar.eb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108  */
    @Override // com.byazt.ihi.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i_() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cft.sl.i_():void");
    }

    @Override // com.byazt.ihi.st
    public void j_() {
        String str;
        String str2;
        long j;
        String str3;
        com.byazt.ihi.st stVar;
        com.byazt.wq.st.eb(this.re.q());
        if (e.st()) {
            com.byazt.esl.l lVar = this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.ix()) {
                    com.byazt.vmi.re.st(this.k, this.re, 5, 1, 0, q.st());
                    return;
                } else if (e.eb()) {
                    str3 = q.st();
                    if (!c() && (stVar = this.ix) != null) {
                        stVar.j_();
                    }
                    str = str3;
                }
            }
            str3 = null;
            if (!c()) {
                stVar.j_();
            }
            str = str3;
        } else {
            com.byazt.ihi.st stVar2 = this.ix;
            if (stVar2 != null) {
                stVar2.j_();
            }
            str = null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            String ix = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
            str2 = ix;
        } else {
            str2 = null;
            j = -1;
        }
        com.byazt.esl.l lVar2 = this.k;
        com.byazt.vmi.re.ix(lVar2, this.re, 0, str2, j, str, lVar2.mp());
    }

    @Override // com.byazt.ihi.st
    public void k() {
        if (!e.st()) {
            dw();
            if (this.e.st()) {
                com.byazt.orw.ix.ix("GROMORE_SS_REWARD_VERIFY", "onVideoComplete回调，M客户端调用M服务端激励回调.....");
                this.e.eb();
            }
            com.byazt.ihi.st stVar = this.ix;
            if (stVar != null) {
                stVar.k();
                return;
            }
            return;
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            if (!e.ix()) {
                com.byazt.vmi.re.st(this.k, this.re, 1, 1, 0, q.st());
                return;
            }
            com.byazt.vmi.re.st(this.k, this.re, 1, 0, 0, (String) null);
        }
        if (c()) {
            return;
        }
        dw();
        if (this.e.st()) {
            this.e.eb();
        }
        com.byazt.ihi.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.k();
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        com.byazt.ihi.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    @Override // com.byazt.ihi.st
    public void re() {
        if (!e.st()) {
            dw();
            if (this.e.st()) {
                this.e.ix();
            }
            com.byazt.ihi.st stVar = this.ix;
            if (stVar != null) {
                stVar.re();
                return;
            }
            return;
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            if (!e.ix()) {
                com.byazt.vmi.re.st(this.k, this.re, 3, 1, 0, q.st());
                return;
            }
            com.byazt.vmi.re.st(this.k, this.re, 3, 0, 0, (String) null);
        }
        if (c()) {
            return;
        }
        dw();
        if (this.e.st()) {
            this.e.ix();
        }
        com.byazt.ihi.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.re();
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
        com.byazt.ihi.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar);
        }
    }

    @Override // com.byazt.ihi.st
    public void l() {
        if (!e.st()) {
            dw();
            com.byazt.ihi.st stVar = this.ix;
            if (stVar != null) {
                stVar.l();
                return;
            }
            return;
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
            if (!e.ix()) {
                com.byazt.vmi.re.st(this.k, this.re, 2, 1, 0, q.st());
                return;
            }
            com.byazt.vmi.re.st(this.k, this.re, 2, 0, 0, (String) null);
        }
        if (c()) {
            return;
        }
        dw();
        com.byazt.ihi.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.l();
        }
    }

    private void ix(com.byazt.ucq.st stVar) {
        if (this.e.st()) {
            this.e.st(stVar, this.k);
            return;
        }
        com.byazt.ihi.st stVar2 = this.ix;
        if (stVar2 != null) {
            stVar2.st(st(this.re, stVar, this.k, (Map<String, Object>) null));
            st((com.byazt.ucq.st) null, 0);
        }
    }

    public void st(com.byazt.wf.ix ixVar, @NonNull com.byazt.ihi.ix ixVar2) {
        st(ixVar);
        this.e = new com.byazt.vp.st(this.eb);
        this.st = ixVar2;
        this.lg = this;
        lg();
    }

    @MainThread
    public void st(Activity activity, Object obj, String str) {
        st(activity, obj, str, new m.st() { // from class: com.byazt.cft.sl.1
            @Override // com.byazt.cft.m.st
            public void st() {
                sl.this.l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            }
        });
        if (this.ix == null) {
            com.byazt.orw.ix.st("TTMediationSDK", "注意：未设置GMRewardedAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        st(this.k);
    }

    @MainThread
    public void st(Activity activity) {
        st(activity, (Object) null, (String) null);
    }

    @Override // com.byazt.cft.m
    public void st(com.byazt.esl.l lVar, Activity activity, Object obj, String str) {
        if (lVar != null) {
            if (lVar.tp() != 6) {
                if (lVar.tp() == 7) {
                    this.lg = this.g;
                } else if (lVar.tp() == 8) {
                    this.lg = this.q;
                }
            }
            this.lg = this;
        }
        super.st(lVar, activity, obj, str);
    }

    public void st(com.byazt.ihi.st stVar) {
        this.ix = stVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.ucq.st stVar, int i) {
        String str;
        long j;
        int i2;
        int i3;
        String str2;
        Map<String, Object> k;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        String str3 = str;
        long j2 = j;
        if (stVar != null && (k = stVar.k()) != null) {
            Integer num = (Integer) k.get("reason");
            int intValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) k.get("errorCode");
            i3 = num2 != null ? num2.intValue() : 0;
            str2 = (String) k.get(MediationConstant.KEY_ERROR_MSG);
            i2 = intValue;
        } else {
            i2 = 0;
            i3 = 0;
            str2 = "";
        }
        com.byazt.vmi.re.st(this.k, this.re, i, str3, j2, i2, i3, str2);
    }

    public static com.byazt.ucq.st st(final com.byazt.wf.ix ixVar, final com.byazt.ucq.st stVar, final com.byazt.esl.l lVar, final Map<String, Object> map) {
        if (stVar == null) {
            return null;
        }
        return new com.byazt.ucq.st() { // from class: com.byazt.cft.sl.2
            @Override // com.byazt.ucq.st
            public float ix() {
                return com.byazt.ucq.st.this.ix();
            }

            @Override // com.byazt.ucq.st
            public Map<String, Object> k() {
                Map<String, Object> k = com.byazt.ucq.st.this.k();
                HashMap hashMap = (k == null || k.size() <= 0) ? new HashMap() : new HashMap(k);
                Map map2 = map;
                if (map2 != null && !map2.isEmpty()) {
                    hashMap.putAll(map);
                }
                com.byazt.rc.l st2 = ax.st(ixVar, lVar, true);
                hashMap.put(MediationConstant.KEY_ADN_NAME, st2 != null ? st2.sl() : "");
                hashMap.put("ecpm", st2 != null ? st2.t() : "");
                return hashMap;
            }

            @Override // com.byazt.ucq.st
            public String l() {
                return com.byazt.ucq.st.this.l();
            }

            @Override // com.byazt.ucq.st
            public boolean st() {
                return com.byazt.ucq.st.this.st();
            }
        };
    }

    @Override // com.byazt.cft.m, com.byazt.cft.ix
    public void st() {
        if (this.k == null) {
            com.byazt.jkx.st st2 = com.byazt.jkx.st.st();
            List<com.byazt.esl.l> g = this.l.g();
            String str = this.eb;
            com.byazt.wf.ix ixVar = this.re;
            st2.st(g, str, ixVar, ixVar.eb(), this.k);
        }
        super.st();
        this.e.l();
        this.st = null;
        this.ix = null;
    }

    @Override // com.byazt.ihi.st
    public void st(@NonNull com.byazt.rc.st stVar) {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, stVar, 1, 0, str, j);
        l(stVar);
    }

    @Override // com.byazt.ihi.st
    public void st(@NonNull com.byazt.ucq.st stVar) {
        if (e.st()) {
            com.byazt.esl.l lVar = this.k;
            if (lVar != null && MediationConstant.ADN_PANGLE.equals(lVar.px())) {
                if (!e.ix()) {
                    com.byazt.vmi.re.st(this.k, this.re, 4, 1, 0, q.st());
                    return;
                }
                com.byazt.vmi.re.st(this.k, this.re, 4, 0, 0, e.re() ? q.st() : null);
            }
            if (c()) {
                return;
            }
            ix(stVar);
            return;
        }
        ix(stVar);
    }
}
