package com.byazt.foz;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.mjm.v;
import com.byazt.sa.k;
import com.byazt.sa.l;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix {
    public final Set<String> ix = new CopyOnWriteArraySet();
    public boolean k = false;
    public boolean l = false;
    public l st;

    private synchronized void l(v vVar) {
        try {
            if (this.k || !com.byazt.de.st.l(ix(), this.l)) {
                String l = l();
                if (!TextUtils.isEmpty(l)) {
                    throw new Exception("adn init ".concat(String.valueOf(l)));
                }
                Map<String, Object> st = st();
                if (st == null) {
                    throw new Exception("adn init getConfig() is null");
                }
                st.put(MediationConstant.EXTRA_ADN_NAME, ix());
                st.put("q_x_c", Integer.valueOf(com.byazt.jyd.ix.st().k()));
                st.put("wf_q_x_c", Integer.valueOf(com.byazt.jyd.ix.st().eb()));
                k st2 = com.byazt.de.ix.st().st(ix(), vVar);
                if (st2 == null) {
                    throw new Exception("configuration is null");
                }
                st(st2, st);
                if (!this.k) {
                    com.byazt.de.st.ix(ix(), this.l);
                }
            }
        } catch (Throwable th) {
            ax.st(th);
            com.byazt.de.st.st(ix(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, th.toString()));
        }
    }

    public abstract String ix();

    public void k() {
        ix((v) null);
    }

    public abstract String l();

    public abstract Map<String, Object> st();

    private void ix(v vVar) {
        com.byazt.np.st st = com.byazt.cm.ix.ix().st(ix());
        if (vVar == null && st == null && !MediationConstant.ADN_PANGLE.equals(ix())) {
            return;
        }
        l(vVar);
    }

    public void st(v vVar) {
        this.k = true;
        ix(vVar);
    }

    public void st(v vVar, l lVar) {
        this.st = lVar;
        this.k = true;
        ix(vVar);
    }

    private synchronized void st(k kVar, Map<String, Object> map) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        com.byazt.orw.ix.st("TMe", "--==--time: start " + ix());
        kVar.st(com.byazt.cm.ix.getContext(), map, new l() { // from class: com.byazt.foz.ix.1
            @Override // com.byazt.sa.l
            public void st() {
                if (ix.this.st != null) {
                    ix.this.st.st();
                }
                if (TextUtils.equals(ix.this.ix(), MediationConstant.ADN_PANGLE)) {
                    x.st();
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                com.byazt.orw.ix.st("TMe", "--==--time: " + ix.this.ix() + ", ----==----- " + elapsedRealtime2);
                if (!ix.this.ix.contains(ix.this.ix())) {
                    ix.this.ix.add(ix.this.ix());
                    qj.l(ix.this.ix(), elapsedRealtime2);
                }
                com.byazt.de.st.st(ix.this.ix(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
            }

            @Override // com.byazt.sa.l
            public void st(@NonNull com.byazt.rc.st stVar) {
                if (ix.this.st != null) {
                    ix.this.st.st(stVar);
                }
                if (stVar != null) {
                    com.byazt.de.st.st(ix.this.ix(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + stVar.st + " errorMessage = " + stVar.ix));
                }
            }
        });
    }
}
