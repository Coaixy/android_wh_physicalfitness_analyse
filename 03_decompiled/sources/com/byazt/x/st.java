package com.byazt.x;

import android.content.Context;
import com.byazt.k.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static com.byazt.us.st eb = null;
    public static int ix = 10;
    public static int k = 10;
    public static int l = 10;
    public static int st = 10;

    public static int eb() {
        return k;
    }

    public static int ix() {
        return st;
    }

    public static int k() {
        return l;
    }

    public static int l() {
        return ix;
    }

    public static void st(Context context) {
        com.byazt.k.st.st(context);
    }

    public static void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            st = jSONObject.optInt("splash", 10);
            ix = jSONObject.optInt("reward", 10);
            l = jSONObject.optInt("brand", 10);
            int optInt = jSONObject.optInt("other", 10);
            k = optInt;
            if (st < 0) {
                st = 10;
            }
            if (ix < 0) {
                ix = 10;
            }
            if (l < 0) {
                l = 10;
            }
            if (optInt < 0) {
                k = 10;
            }
            l.st("MediaConfig", "splash=", Integer.valueOf(st), ",reward=", Integer.valueOf(ix), ",brand=", Integer.valueOf(l), ",other=", Integer.valueOf(k));
        } catch (Throwable th) {
            l.l("MediaConfig", th.getMessage());
        }
    }

    public static void st(com.byazt.us.st stVar) {
        eb = stVar;
    }

    public static void st() {
        com.byazt.us.st stVar = eb;
        if (stVar != null) {
            stVar.clearCache();
        }
    }
}
