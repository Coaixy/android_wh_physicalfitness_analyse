package com.byazt.gk;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.cons.b;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends l {
    public final Context eb;
    public final dm re;

    public mi(Context context, dm dmVar) {
        super(false, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        jSONObject.put("sdk_version", MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME);
        jSONObject.put(a.hnadsz, "3.9.1.baseChina-alpha.0-7400apm");
        jSONObject.put("channel", this.re.v());
        lg.st(jSONObject, "aid", this.re.m());
        lg.st(jSONObject, "release_build", this.re.gi());
        lg.st(jSONObject, "app_region", this.re.ax());
        lg.st(jSONObject, "app_language", this.re.t());
        lg.st(jSONObject, b.b, this.re.qj());
        lg.st(jSONObject, "ab_sdk_version", this.re.e());
        lg.st(jSONObject, "ab_version", this.re.g());
        lg.st(jSONObject, "aliyun_uuid", this.re.ix());
        String sl = this.re.sl();
        if (TextUtils.isEmpty(sl)) {
            sl = com.byazt.oeb.k.st(this.eb, this.re);
        }
        if (!TextUtils.isEmpty(sl)) {
            lg.st(jSONObject, "google_aid", sl);
        }
        String dw = this.re.dw();
        if (!TextUtils.isEmpty(dw)) {
            try {
                jSONObject.put("app_track", new JSONObject(dw));
            } catch (Throwable th) {
                com.byazt.oeb.m.ix(th);
            }
        }
        String ek = this.re.ek();
        if (ek != null && ek.length() > 0) {
            jSONObject.put("custom", new JSONObject(ek));
        }
        lg.st(jSONObject, "user_unique_id", this.re.iy());
        return true;
    }
}
