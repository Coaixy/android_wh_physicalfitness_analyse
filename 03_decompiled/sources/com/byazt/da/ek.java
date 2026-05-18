package com.byazt.da;

import android.text.TextUtils;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.bu.ix
@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILEPLAY_NO_BUFFRING, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ek implements com.byazt.bi.l {

    @com.byazt.bu.st(st = "log_extra")
    public String ix;

    @com.byazt.bu.st(st = "material_meta")
    public zw l;

    @com.byazt.bu.st(st = "label")
    public String st;

    @Override // com.byazt.bi.l
    public boolean st(Map<String, Object> map, Map<String, Object> map2, com.byazt.rd.st stVar) {
        if (!st()) {
            com.byazt.hd.ax.k("UChain_ReportEventAction", "ifHasAllRequiredParam = false");
            stVar.ix(map2);
            return false;
        }
        JSONObject st = st(map);
        com.byazt.zc.k.ix(this.l, uh.ix(this.l), this.st, st);
        stVar.st(map2);
        return true;
    }

    private JSONObject st(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add("label");
            hashSet.add("ad_id");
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
        return (TextUtils.isEmpty(this.st) || TextUtils.isEmpty(this.ix) || this.l == null) ? false : true;
    }
}
