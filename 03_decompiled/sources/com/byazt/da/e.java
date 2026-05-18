package com.byazt.da;

import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class e implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "log_extra")
    public String ix;

    @com.byazt.bu.st(st = "material_meta")
    public zw l;

    @com.byazt.bu.st(st = "type")
    public String st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (!st()) {
            com.byazt.hd.ax.k("UChain_ReportStatsAction", "ifHasAllRequiredParam = false");
            stVar.ix(map2);
            return false;
        }
        final JSONObject st = st(map);
        final int v = uh.v(this.l);
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.da.e.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                return com.byazt.ir.ix.ix().st(e.this.st).dm(e.this.ix).st(v).ix(st.toString());
            }
        }, this.st);
        stVar.st(map2);
        return true;
    }

    private JSONObject st(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add("type");
            hashSet.add("log_extra");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!hashSet.contains(entry.getKey())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private boolean st() {
        return (TextUtils.isEmpty(this.st) || TextUtils.isEmpty(this.ix)) ? false : true;
    }
}
