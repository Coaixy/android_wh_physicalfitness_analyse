package com.byazt.vs;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.vs.st;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.ArrayList;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 965, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements st {
    public final long st = 500;

    @Override // com.byazt.vs.st
    public void ix(st.InterfaceC0299st interfaceC0299st) {
        interfaceC0299st.st((String) null);
    }

    @Override // com.byazt.vs.st
    public void st(st.InterfaceC0299st interfaceC0299st) {
        com.byazt.qjd.ix st = interfaceC0299st.st();
        if (st.sl() == null && st.q().f() == 3 && !com.byazt.cm.ix.ix().mp() && st.ab() != null) {
            com.byazt.orw.ix.k("TTMediationSDK", "执行开启开屏兜底...............");
            st(interfaceC0299st, st, st.q(), st.ab());
        } else {
            interfaceC0299st.st(st);
        }
    }

    public void st(final st.InterfaceC0299st interfaceC0299st, final com.byazt.qjd.ix ixVar, com.byazt.wf.ix ixVar2, com.byazt.mjm.v vVar) {
        if (vVar != null && ixVar2 != null) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(ixVar2.q()) + "settings config.......AdUnitId = " + ixVar2.q() + "  开屏广告走了开发者自定义兜底方案   adnName:" + com.byazt.esl.st.st(vVar.st()));
        }
        com.byazt.vmi.re.ix(ixVar2, -4);
        com.byazt.orw.ix.k("TTMediationSDK", "开屏广告走了开发者自定义开屏兜底，数据为: getAdNetworkFlatFromId = " + vVar.st() + " getAppId = " + vVar.l() + " getAppKey = " + vVar.k() + " getAdNetworkSlotId = " + vVar.ix());
        if (!TextUtils.isEmpty(vVar.ix()) && (!TextUtils.isEmpty(vVar.l()) || !TextUtils.isEmpty(vVar.k()))) {
            int st = vVar.st();
            final String st2 = com.byazt.esl.st.st(st);
            final String ix = vVar.ix();
            if (TextUtils.isEmpty(st2)) {
                st(ixVar, 840027);
                ixVar.st(new com.byazt.rc.st(840027, com.byazt.rc.st.st(840027)));
                return;
            }
            if (st == 3) {
                new com.byazt.foz.st(vVar).st(vVar);
                Looper ix2 = com.byazt.orw.eb.ix();
                if (ix2 != null) {
                    new Handler(ix2).postDelayed(new Runnable() { // from class: com.byazt.vs.sl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            sl.this.st(interfaceC0299st, ixVar, st2, ix);
                        }
                    }, 500L);
                    return;
                }
                return;
            }
            if (st == 7 || st == 6 || st == 4 || st == 8) {
                new com.byazt.foz.st(vVar).st(vVar);
                st(interfaceC0299st, ixVar, st2, ix);
                return;
            } else if (st != 1 && st != 9) {
                st(ixVar, 840027);
                ixVar.st(new com.byazt.rc.st(840027, com.byazt.rc.st.st(840027)));
                return;
            } else {
                new com.byazt.foz.st(vVar).st(vVar, new com.byazt.sa.l() { // from class: com.byazt.vs.sl.2
                    @Override // com.byazt.sa.l
                    public void st() {
                        sl.this.st(interfaceC0299st, ixVar, st2, ix);
                    }

                    @Override // com.byazt.sa.l
                    public void st(@NonNull com.byazt.rc.st stVar) {
                        sl.this.st(ixVar, 840027);
                        ixVar.st(new com.byazt.rc.st(840027, com.byazt.rc.st.st(840027)));
                    }
                });
                return;
            }
        }
        st(ixVar, 840027);
        ixVar.st(new com.byazt.rc.st(840027, com.byazt.rc.st.st(840027)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.qjd.ix ixVar, int i) {
        com.byazt.vmi.re.st(ixVar.q(), (String) null, !ixVar.p(), ixVar.vr().st, i, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(st.InterfaceC0299st interfaceC0299st, com.byazt.qjd.ix ixVar, String str, String str2) {
        ixVar.st(st(ixVar.q().q(), str, str2));
        interfaceC0299st.st(ixVar);
    }

    private com.byazt.np.ix st(String str, String str2, String str3) {
        com.byazt.np.m st = com.byazt.oo.l.st(str3, str2, -4, -4);
        if (st == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(st);
        com.byazt.np.ix ixVar = new com.byazt.np.ix();
        ixVar.k(str);
        ixVar.ek(3);
        ixVar.eb(400L);
        ixVar.re(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        ixVar.mi(5000L);
        ixVar.dm(3000L);
        ixVar.st(arrayList);
        return ixVar;
    }
}
