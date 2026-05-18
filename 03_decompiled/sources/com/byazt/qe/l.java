package com.byazt.qe;

import android.view.View;
import com.byazt.tmb.gi;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static void ix(zw zwVar, com.byazt.tmb.t tVar) {
        JSONObject jSONObject = new JSONObject();
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_start_render", jSONObject);
    }

    private static boolean st(int i, int i2, int i3, int i4, float f, float f2) {
        return f >= ((float) i) && f <= ((float) (i3 + i)) && f2 >= ((float) i2) && f2 <= ((float) (i4 + i2));
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, JSONObject jSONObject) {
        if (zwVar == null || tVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("style_id", tVar.eb());
            jSONObject.put("component_type", tVar.st());
            jSONObject.put("render_sequence", tVar.l());
            jSONObject.put("display_area", tVar.k());
            if (tVar.ix()) {
                jSONObject.put("style_category", gi.k(zwVar));
                jSONObject.put("exp_id", gi.eb(zwVar));
                jSONObject.put("group_id", gi.re(zwVar));
            }
        } catch (Exception unused) {
        }
    }

    public static void ix(zw zwVar, com.byazt.tmb.t tVar, boolean z) {
        ix(zwVar, tVar, z, 0);
    }

    public static void ix(zw zwVar, com.byazt.tmb.t tVar, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
        } catch (Exception unused) {
        }
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_render_result", jSONObject);
    }

    public static void ix(zw zwVar, com.byazt.tmb.t tVar, boolean z, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
        } catch (Exception unused) {
        }
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_show", jSONObject);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar) {
        JSONObject jSONObject = new JSONObject();
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_start_load", jSONObject);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, boolean z) {
        st(zwVar, tVar, z, 0, (JSONObject) null);
    }

    public static void ix(zw zwVar, com.byazt.tmb.t tVar, boolean z, JSONObject jSONObject) {
        st(zwVar, tVar, z, jSONObject, false);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, boolean z, int i) {
        st(zwVar, tVar, z, i, (JSONObject) null);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, boolean z, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z ? 1 : 0);
            jSONObject.put("error_code", i);
        } catch (Exception unused) {
        }
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_load_result", jSONObject);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, boolean z, JSONObject jSONObject) {
        ix(zwVar, tVar, z, 0, jSONObject);
    }

    public static void st(zw zwVar, com.byazt.tmb.t tVar, boolean z, JSONObject jSONObject, boolean z2) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = 2;
        try {
            jSONObject.put("area_type", z ? 1 : 2);
            int st = tVar.st();
            if (st == 1 || st == 3) {
                if (!z2) {
                    i = 1;
                }
                jSONObject.put(a.hnadsh, i);
            }
        } catch (Exception unused) {
        }
        st(zwVar, tVar, jSONObject);
        com.byazt.zc.k.st(zwVar, "easy_play_click", jSONObject);
    }

    public static boolean st(View view, com.byazt.xf.l lVar) {
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (lVar instanceof x) {
                x xVar = (x) lVar;
                return st(i, i2, width, height, xVar.st, xVar.ix);
            }
        }
        return false;
    }
}
