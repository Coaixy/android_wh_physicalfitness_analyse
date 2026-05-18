package com.byazt.foz;

import android.text.TextUtils;
import com.byazt.mjm.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends ix {
    public v ix;
    public com.byazt.np.st st;

    public st(com.byazt.np.st stVar) {
        this.st = stVar;
    }

    private String eb() {
        com.byazt.np.st stVar = this.st;
        if (stVar != null) {
            return stVar.ix();
        }
        v vVar = this.ix;
        return vVar != null ? vVar.l() : "";
    }

    private String re() {
        com.byazt.np.st stVar = this.st;
        if (stVar != null) {
            return stVar.l();
        }
        v vVar = this.ix;
        return vVar != null ? vVar.k() : "";
    }

    @Override // com.byazt.foz.ix
    public String ix() {
        com.byazt.np.st stVar = this.st;
        if (stVar != null) {
            return stVar.st();
        }
        v vVar = this.ix;
        return vVar != null ? vVar.eb() : "";
    }

    @Override // com.byazt.foz.ix
    public String l() {
        return "";
    }

    @Override // com.byazt.foz.ix
    public Map<String, Object> st() {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", eb());
        hashMap.put("app_key", re());
        hashMap.put("app_name", com.byazt.cm.st.v().f());
        if ("baidu".equals(ix())) {
            hashMap.put("baidu_https", Boolean.valueOf(com.byazt.cm.st.v().dw()));
            if (!TextUtils.isEmpty(com.byazt.cm.st.v().re())) {
                hashMap.put("baidu_wx_app_id", com.byazt.cm.st.v().re());
            }
            Map<String, Object> p = com.byazt.cm.st.v().p();
            if (p != null) {
                hashMap.put(MediationConstant.GM_EXTRA_KEY_CLOSE_SHAKE, p.get(MediationConstant.GM_EXTRA_KEY_CLOSE_SHAKE));
            }
        }
        return hashMap;
    }

    public st(v vVar) {
        this.ix = vVar;
    }
}
