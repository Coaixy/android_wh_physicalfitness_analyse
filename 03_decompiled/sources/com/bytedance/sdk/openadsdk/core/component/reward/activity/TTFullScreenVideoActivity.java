package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import android.os.Bundle;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.qo.ix;
import com.byazt.tmb.s;
import com.byazt.vi.st;
import com.google.android.exoplayer2.ExoPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    @Override // com.byazt.ipt.TTBaseVideoActivity
    public boolean dw() {
        return false;
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void gi() {
        if (this.l.getAndSet(true) || this.px.l()) {
            return;
        }
        st("onAdClose", (Bundle) null);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void l(boolean z) {
        char c = 65535;
        if (this.p) {
            if (jf.ix().ye() == 1) {
                c = 2000;
            }
        } else if (z) {
            c = 0;
        }
        if (c < 0 || this.g.get()) {
            return;
        }
        if (c != 0) {
            this.ix.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TTFullScreenVideoActivity.this.g.getAndSet(true)) {
                        return;
                    }
                    ix.st().st(String.valueOf(TTFullScreenVideoActivity.this.zw));
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        } else {
            if (this.g.getAndSet(true)) {
                return;
            }
            ix.st().st(String.valueOf(this.zw));
        }
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void rt() {
        String str;
        super.rt();
        if (s.iy(this.ut) || this.mp.ab()) {
            return;
        }
        if (this.vr.wy()) {
            this.wy.st(false, null, null, true, true);
            return;
        }
        int z = ((int) this.vr.z()) / 1000;
        String str2 = this.yq.re(false) + "s";
        boolean z2 = z >= this.yq.jz();
        if (z2 || !jf.ix().eb(String.valueOf(this.zw))) {
            str = null;
        } else {
            str = (this.yq.jz() - z) + "s后可跳过";
        }
        this.wy.st(false, str2, str, z2, z2);
    }

    @Override // com.byazt.ipt.TTBaseVideoActivity
    public void st(String str, Bundle bundle) {
        st.st(1, this.gu, str, bundle);
    }
}
