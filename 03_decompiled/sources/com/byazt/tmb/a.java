package com.byazt.tmb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {
    public static JSONObject lg;
    public JSONObject dm;
    public int eb;
    public int ix;
    public int k;
    public int l;
    public vz mi;
    public qm re;
    public int st;

    public a(JSONObject jSONObject, String str, rt rtVar) {
        this.st = 2;
        this.ix = 0;
        this.l = 1;
        this.k = 0;
        this.eb = 100;
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optInt("render_control", rtVar != null ? rtVar.re : 1);
        JSONObject optJSONObject = jSONObject.optJSONObject("render");
        if (optJSONObject != null) {
            this.ix = optJSONObject.optInt("render_sequence", 0);
            this.l = optJSONObject.optInt("backup_render_control", 1);
            this.k = optJSONObject.optInt("render_thread", 0);
            this.eb = optJSONObject.optInt("reserve_time", 100);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("tpl_info");
        if (optJSONObject2 != null) {
            qm qmVar = new qm();
            qmVar.ix(optJSONObject2.optString("id"));
            qmVar.l(optJSONObject2.optString("md5"));
            qmVar.k(optJSONObject2.optString("url"));
            qmVar.eb(optJSONObject2.optString("data"));
            qmVar.re(optJSONObject2.optString("diff_data"));
            qmVar.mi(optJSONObject2.optString("dynamic_creative"));
            qmVar.st(optJSONObject2.optString("version"));
            qmVar.dm(optJSONObject2.optString("material_type"));
            qmVar.lg(optJSONObject2.optString("ugen_url"));
            qmVar.m(optJSONObject2.optString("ugen_md5"));
            qmVar.sl(optJSONObject2.optString("express_gesture_priority"));
            qmVar.v(optJSONObject2.optString("engine_version"));
            this.re = qmVar;
            com.byazt.oq.k st = st(str);
            if (st != null) {
                com.byazt.to.ix.st(st);
            }
            com.byazt.gx.m.st(qmVar.lg(), qmVar.m(), (com.byazt.gx.l) null);
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("tpl_info_v3");
        if (optJSONObject3 != null) {
            vz st2 = vz.st(optJSONObject3);
            this.mi = st2;
            com.byazt.bo.ix.st().st(st2, str, "ad");
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("dynamic_creative");
        if (optJSONObject4 != null) {
            this.dm = optJSONObject4;
        }
    }

    private static a ax(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.nh();
    }

    public static boolean dm(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return false;
        }
        qm qmVar = ax.re;
        if (qmVar != null) {
            return !TextUtils.isEmpty(qmVar.v());
        }
        int i = ax.ix;
        return i == 9 || i == 10;
    }

    public static int eb(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return 100;
        }
        return ax.eb;
    }

    public static void ix(com.byazt.yk.l lVar) {
        try {
            lg = new JSONObject(lVar.getString("dark_mode_config", ""));
        } catch (Exception unused) {
        }
    }

    public static int k(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.k;
    }

    public static int l(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return 1;
        }
        return ax.l;
    }

    public static com.byazt.oq.k lg(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return null;
        }
        return ax.st(String.valueOf(com.byazt.iv.uh.sl(zwVar)));
    }

    public static boolean m(zw zwVar) {
        return zwVar != null && ix(zwVar) == 7;
    }

    public static vz mi(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return null;
        }
        return ax.mi;
    }

    public static qm re(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return null;
        }
        return ax.re;
    }

    public static boolean sl(zw zwVar) {
        return zwVar != null && ix(zwVar) == 10;
    }

    public static void st(zw zwVar, int i) {
        a ax = ax(zwVar);
        if (ax == null) {
            return;
        }
        ax.st = i;
    }

    public static JSONObject t(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return null;
        }
        return ax.dm;
    }

    public static boolean v(zw zwVar) {
        return zwVar != null && ix(zwVar) == 3;
    }

    public void ix(JSONObject jSONObject) {
        try {
            jSONObject.put("render_control", this.st);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("render_sequence", this.ix);
            jSONObject2.put("backup_render_control", this.l);
            jSONObject2.put("render_thread", this.k);
            jSONObject2.put("reserve_time", this.eb);
            jSONObject.put("render", jSONObject2);
            if (this.re != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", this.re.ix());
                jSONObject3.put("md5", this.re.l());
                jSONObject3.put("url", this.re.k());
                jSONObject3.put("data", this.re.eb());
                jSONObject3.put("diff_data", this.re.re());
                jSONObject3.put("version", this.re.st());
                jSONObject3.put("dynamic_creative", this.re.mi());
                jSONObject3.put("material_type", this.re.dm());
                jSONObject3.put("ugen_url", this.re.lg());
                jSONObject3.put("ugen_md5", this.re.m());
                jSONObject3.put("engine_version", this.re.v());
                jSONObject3.put("express_gesture_priority", this.re.sl());
                jSONObject.put("tpl_info", jSONObject3);
            }
            jSONObject.put("dynamic_creative", this.dm);
            vz vzVar = this.mi;
            if (vzVar != null) {
                jSONObject.put("tpl_info_v3", vzVar.lg());
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static void st(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
                if (optJSONObject != null) {
                    lg = optJSONObject.optJSONObject("dark_mode_config");
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void st(com.byazt.yk.l lVar) {
        try {
            lVar.put("dark_mode_config", lg.toString());
        } catch (Exception unused) {
        }
    }

    public static JSONObject st() {
        return lg;
    }

    private com.byazt.oq.k st(String str) {
        qm qmVar = this.re;
        if (qmVar == null) {
            return null;
        }
        String ix = qmVar.ix();
        String k = this.re.k();
        String l = this.re.l();
        String eb = this.re.eb();
        return com.byazt.oq.k.st().st(ix).ix(l).l(k).k(eb).eb(this.re.st()).re(String.valueOf(str));
    }

    public static int st(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return 2;
        }
        return ax.st;
    }

    public static boolean st(int i) {
        JSONObject jSONObject = lg;
        if (jSONObject == null) {
            return i == 1 || i == 5 || i == 8;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("support_slot_type");
            if (optJSONArray == null) {
                return i == 1 || i == 5 || i == 8;
            }
            int length = optJSONArray.length();
            if (length == 0) {
                return i == 1 || i == 5 || i == 8;
            }
            for (int i2 = 0; i2 < length; i2++) {
                if (i == optJSONArray.optInt(i2)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return i == 1 || i == 5 || i == 8;
        }
    }

    public static int ix(zw zwVar) {
        a ax = ax(zwVar);
        if (ax == null) {
            return 0;
        }
        return ax.ix;
    }
}
