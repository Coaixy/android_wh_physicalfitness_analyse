package com.byazt.ra;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.hv.AdSdkInitializerHolder;
import com.byazt.hv.ab;
import com.byazt.hv.jf;
import com.byazt.hv.z;
import com.byazt.iv.vr;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 101, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements Function<SparseArray<Object>, Object> {
    public Bundle eb;
    public com.byazt.ls.l ix;
    public k k;
    public final com.byazt.hv.l l;
    public com.byazt.dx.st st;

    public sl(Bundle bundle, com.byazt.hv.l lVar) {
        this.l = lVar;
        this.eb = bundle;
        re.st();
        Bundle bundle2 = this.eb;
        if (bundle2 != null) {
            re.st = bundle2.getLong("call_init_time");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Context context, com.byazt.dx.st stVar, com.byazt.ls.l lVar, long j) {
        re.k = SystemClock.elapsedRealtime();
        k kVar = new k();
        this.k = kVar;
        kVar.st(context, stVar, lVar, j, this.l);
    }

    private void st(final Context context, final PluginValueSet pluginValueSet) {
        com.byazt.ls.l lVar = new com.byazt.ls.l(this.st.l());
        this.ix = lVar;
        lVar.st(new com.byazt.ls.ix() { // from class: com.byazt.ra.sl.1
            /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
            @Override // com.byazt.ls.ix
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void st(boolean r7) {
                /*
                    r6 = this;
                    r0 = 0
                    com.bykv.vk.openvk.api.proto.PluginValueSet r2 = r2     // Catch: java.lang.Exception -> L1a
                    long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L1a
                    r5 = 1
                    long r2 = r2.longValue(r5, r3)     // Catch: java.lang.Exception -> L1a
                    int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                    if (r0 == 0) goto L1b
                    long r0 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L19
                    long r0 = r0 - r2
                    com.byazt.ra.re.re = r0     // Catch: java.lang.Exception -> L19
                    goto L1b
                L19:
                    r0 = r2
                L1a:
                    r2 = r0
                L1b:
                    if (r7 == 0) goto L2b
                    long r0 = android.os.SystemClock.elapsedRealtime()
                    com.byazt.ra.re.l = r0
                    com.byazt.ra.sl$1$1 r7 = new com.byazt.ra.sl$1$1
                    r7.<init>()
                    com.byazt.tcp.eb.st(r7)
                L2b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.byazt.ra.sl.AnonymousClass1.st(boolean):void");
            }
        });
        if (this.l != null) {
            com.byazt.og.ix.st(com.byazt.cm.ix.ix()).st(pluginValueSet);
            re.ix = SystemClock.elapsedRealtime();
            this.l.st(context, pluginValueSet, this.ix);
        } else {
            this.ix.st(0, com.byazt.kz.eb.st().st(false).st(80000).st("init error Initializer is null").ix());
        }
    }

    public boolean st() {
        com.byazt.dx.st stVar = this.st;
        if (stVar != null && stVar.st()) {
            com.byazt.hv.l lVar = this.l;
            return lVar != null && this.k != null && lVar.st() && this.k.st();
        }
        com.byazt.hv.l lVar2 = this.l;
        if (lVar2 != null) {
            return lVar2.st();
        }
        return false;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        switch (ix.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(st());
            case -999001:
                com.byazt.dx.st st = com.byazt.dx.st.st(ix);
                this.st = st;
                if (st.k()) {
                    com.byazt.orw.ix.st();
                    com.byazt.kf.st.st();
                }
                if (this.st.sl() && !AdSdkInitializerHolder.ix()) {
                    vr.st();
                }
                st(ix);
                Context context = (Context) ix.objectValue(-998000, Context.class);
                jf.st(context);
                boolean oc = jf.ix().oc();
                if (!this.st.st() && !oc) {
                    re.ix = SystemClock.elapsedRealtime();
                    this.l.apply(sparseArray);
                    break;
                } else {
                    com.byazt.dg.st.st().ix();
                    com.byazt.hv.dm.iy().re(oc);
                    com.byazt.hv.dm.iy().mi(true);
                    st(context, ix);
                    break;
                }
            case -999000:
                if (this.l != null) {
                    com.byazt.orw.ix.ix("TMe", "getManager mediation");
                    ab ix2 = this.l.ix();
                    if (ix2 != null) {
                        return new v(ix2);
                    }
                }
                break;
        }
        return com.byazt.n.st.ix.apply(sparseArray);
    }

    private void st(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                z.l = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }
}
