package com.byazt.ve;

import android.text.TextUtils;
import com.byazt.tmb.dm;
import com.byazt.vl.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static final Map<String, st> st = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public final int st;

        public st(dm.k kVar) {
            this.st = kVar.mi();
        }

        public int st(int i, dm.k kVar) {
            int i2 = this.st - i;
            if (i2 < 0) {
                return 0;
            }
            LinkedHashMap<Integer, Integer> re = kVar.re();
            int i3 = -1;
            if (re == null) {
                return -1;
            }
            for (Map.Entry<Integer, Integer> entry : re.entrySet()) {
                int intValue = entry.getKey().intValue();
                if (entry.getValue().intValue() + i2 <= 0 && intValue > i3) {
                    i3 = intValue;
                }
            }
            return i3;
        }

        public void st(final int i, final com.byazt.cy.ix ixVar, final dm.k kVar, final String str, final String str2) {
            ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.ve.re.st.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("slot_type", Integer.valueOf(i));
                    jSONObject.putOpt("rit", ixVar.k());
                    jSONObject.putOpt("reason", str);
                    jSONObject.putOpt("reason_value", str2);
                    jSONObject.putOpt("score", Integer.valueOf(st.this.st));
                    jSONObject.putOpt("score_threshold", Integer.valueOf(kVar.k()));
                    return com.byazt.ir.ix.ix().st("load_score_cache").ix(jSONObject.toString());
                }
            }, "load_score_cache");
        }
    }

    public static st st(String str, dm.k kVar) {
        if (TextUtils.isEmpty(str)) {
            return new st(kVar);
        }
        Map<String, st> map = st;
        st stVar = map.get(str);
        if (stVar != null) {
            return stVar;
        }
        st stVar2 = new st(kVar);
        map.put(str, stVar2);
        return stVar2;
    }
}
