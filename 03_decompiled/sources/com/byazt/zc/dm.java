package com.byazt.zc;

import android.text.TextUtils;
import com.byazt.hv.ut;
import com.byazt.tmb.iy;
import com.byazt.tmb.p;
import com.byazt.tmb.zw;
import com.byazt.zc.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.constant.ba;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile dm st;

    private dm() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(zw zwVar, String str) {
        if (zwVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
        st2.put("save_jump_success_time", System.currentTimeMillis());
        JSONObject cb = zwVar.cb();
        if (cb == null) {
            return;
        }
        st2.put("save_dpl_success_materialmeta", cb.toString());
        st2.put("save_jump_success_ad_tag", str);
    }

    public static dm st() {
        if (st == null) {
            synchronized (dm.class) {
                try {
                    if (st == null) {
                        st = new dm();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(final zw zwVar, final String str, final boolean z, final boolean z2) {
        if (zwVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.vmf.st.st(1);
        final long currentTimeMillis = System.currentTimeMillis();
        new lg().st(new lg.st() { // from class: com.byazt.zc.dm.1
            public boolean mi = false;

            @Override // com.byazt.zc.lg.st
            public void st(long j) {
                st(false, ba.ag);
                if (!z) {
                    st(str, z2);
                }
                com.byazt.hv.ix.st().put("dpl_reject_by_dialog", true);
                k.st(zwVar, str, "dpl_popup", System.currentTimeMillis() - currentTimeMillis);
                if (j > p.ix()) {
                    com.byazt.vmf.st.st(2);
                } else {
                    com.byazt.vmf.st.st(3);
                }
            }

            @Override // com.byazt.zc.lg.st
            public void st(String str2) {
                st(false, str2);
            }

            @Override // com.byazt.zc.lg.st
            public void st(boolean z3) {
                this.mi = z3;
                st(z3, "stop");
                if (!this.mi && !z) {
                    st(str, z2);
                }
                com.byazt.hv.ix.st().put("dpl_reject_by_dialog", false);
            }

            private void st(String str2, boolean z3) {
                zw zwVar2 = zwVar;
                if (zwVar2 == null || this.mi) {
                    return;
                }
                boolean zo = zwVar2.zo();
                iy ps = zwVar.ps();
                if (ps == null || ps.st()) {
                    return;
                }
                int l = ps.l();
                if (zo) {
                    return;
                }
                if (l == 1 || l == 2) {
                    ut.st(zwVar, str2, z3);
                }
            }

            private void st(final boolean z3, final String str2) {
                com.byazt.id.mi.st(new com.byazt.id.lg("EventData") { // from class: com.byazt.zc.dm.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        if (z) {
                            k.l(zwVar, str, z3 ? "lp_dpl_success" : "lp_dpl_failed");
                            return;
                        }
                        String str3 = z3 ? "dpl_success" : "dpl_failed";
                        HashMap hashMap = new HashMap();
                        boolean st2 = com.byazt.hv.dm.iy().st();
                        hashMap.put("has_focus", Boolean.valueOf(com.byazt.hv.dm.iy().st(true)));
                        hashMap.put("is_background", Boolean.valueOf(st2));
                        hashMap.put("life", str2);
                        hashMap.put("total_duration", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        k.dm(zwVar, str, str3, hashMap);
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        zw zwVar2 = zwVar;
                        if (zwVar2 != null) {
                            dm.ix(zwVar2, str);
                        }
                    }
                }, 5);
            }
        });
    }
}
