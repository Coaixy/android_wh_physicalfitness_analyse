package com.byazt.pnh;

import android.content.Context;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.tmb.gi;
import com.byazt.tmb.t;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public zw eb;
    public JSONObject ix;
    public final Context k = jf.getContext();
    public ix l;
    public t re;
    public com.byazt.xr.ix st;

    public st(zw zwVar, t tVar) {
        this.eb = zwVar;
        this.re = tVar;
    }

    public Context getContext() {
        return this.k;
    }

    public JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        if (!gi.st()) {
            return jSONObject;
        }
        try {
            com.byazt.xr.ix ixVar = this.st;
            if (ixVar != null) {
                JSONObject st = ixVar.st();
                this.ix = st;
                return st;
            }
        } catch (Exception e) {
            ax.ix("xeasy", e.getMessage());
        }
        return jSONObject;
    }

    public void l() {
        if (gi.st()) {
            ax.st("xeasy", "oc");
            com.byazt.xr.ix ixVar = this.st;
            if (ixVar != null) {
                ixVar.ix();
            }
        }
    }

    public void st(com.byazt.xr.ix ixVar) {
        this.st = ixVar;
    }

    public void st(ix ixVar) {
        this.l = ixVar;
    }

    public zw st() {
        return this.eb;
    }

    public void st(zw zwVar) {
        if (this.st != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("style_category", String.valueOf(gi.k(zwVar)));
            } catch (JSONException e) {
                ax.st(e);
            }
            this.st.st(jSONObject);
        }
    }

    public void st(boolean z, JSONObject jSONObject) {
        if (gi.st()) {
            ax.st("xeasy", "er:".concat(String.valueOf(z)));
            com.byazt.xr.ix ixVar = this.st;
            if (ixVar != null) {
                if (z) {
                    ixVar.ix(jSONObject);
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("estimatedArea", this.ix);
                hashMap.put("realArea", this.l.getMaxRectJson());
                hashMap.put("exceedAreaRate", Double.valueOf(this.l.getExceedAreaRate()));
                hashMap.put("widgetArea", this.l.getActualRectJson());
                com.byazt.qe.l.ix(this.eb, this.re, false, 100, new JSONObject(hashMap));
                this.st.l(jSONObject);
            }
        }
    }

    public void st(zw zwVar, float f, float f2, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("convert", 0);
            jSONObject.put("down_x", f);
            jSONObject.put("down_y", f2);
        } catch (Exception e) {
            ax.st("xeasy", "e:" + e.getMessage());
        }
        com.byazt.qe.l.ix(zwVar, this.re, false, jSONObject);
    }
}
