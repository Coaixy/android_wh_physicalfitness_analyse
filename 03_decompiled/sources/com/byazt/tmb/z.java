package com.byazt.tmb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class z {
    public long ix;
    public int l;
    public int st;

    public static z st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        z zVar = new z();
        zVar.st = jSONObject.optInt("refresh_control", 0);
        zVar.ix = jSONObject.optLong("refresh_imp_max_time", 0L);
        zVar.l = jSONObject.optInt("refresh_num", 0);
        return zVar;
    }

    public void ix(JSONObject jSONObject) {
        try {
            jSONObject.put("refresh_control", this.st);
            jSONObject.put("refresh_imp_max_time", this.ix);
            jSONObject.put("refresh_num", this.l);
        } catch (JSONException unused) {
        }
    }

    public int l() {
        return this.l;
    }

    public static boolean l(zw zwVar) {
        return com.byazt.hv.jf.ix().ek(String.valueOf(com.byazt.iv.uh.sl(zwVar))) && st(zwVar) && !com.byazt.lw.k.st(String.valueOf(com.byazt.iv.uh.sl(zwVar)));
    }

    public long ix() {
        return this.ix;
    }

    public static int ix(zw zwVar) {
        z ef;
        if (zwVar == null || (ef = zwVar.ef()) == null) {
            return 0;
        }
        return ef.l();
    }

    public static boolean st(zw zwVar) {
        z ef;
        return (zwVar == null || (ef = zwVar.ef()) == null || ef.st() != 1) ? false : true;
    }

    public int st() {
        return this.st;
    }

    public static boolean st(List<zw> list) {
        Iterator<zw> it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            if (it.next().po() == 100.0f) {
                z = true;
            } else {
                z2 = true;
            }
        }
        return (z && z2) ? false : true;
    }
}
