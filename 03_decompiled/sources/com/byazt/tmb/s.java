package com.byazt.tmb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class s {
    public static int ix = 0;
    public static int l = 0;
    public static long st = 27000;
    public boolean ab;
    public int ax;
    public ArrayList<gh> c;
    public double dm;
    public sp dw;
    public boolean e;
    public int eb;
    public int ek;
    public boolean f;
    public int g;
    public boolean gi;
    public int i;
    public double iy;
    public int jf;
    public String k;
    public boolean lg;
    public double m;
    public boolean mi;
    public int mp;
    public boolean p;
    public double q;
    public boolean qj;
    public boolean re;
    public int sl;
    public int t;
    public String v;
    public float wy;
    public boolean x;
    public int y;
    public int z;

    public s(JSONObject jSONObject) {
        this.i = 0;
        this.p = false;
        this.x = false;
        this.c = new ArrayList<>();
        this.wy = 1.0f;
        this.y = 0;
        if (jSONObject == null) {
            return;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("reward");
        if (optJSONObject != null) {
            JSONArray optJSONArray = optJSONObject.optJSONArray("retain_dialog_config");
            if (optJSONArray != null) {
                this.c = new ArrayList<>();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 != null) {
                        this.c.add(new gh(optJSONObject2));
                    }
                }
            }
            this.dw = new sp(optJSONObject);
            this.qj = optJSONObject.optBoolean("endcard_transform_enabled", false);
            this.y = optJSONObject.optInt("video_no_play_start", 0);
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("reward_data");
        if (optJSONObject3 != null) {
            this.eb = optJSONObject3.optInt(MediationConstant.REWARD_AMOUNT, 0);
            this.k = optJSONObject3.optString(MediationConstant.REWARD_NAME, "");
            this.re = optJSONObject3.optBoolean("reward_info_show", false);
            this.t = optJSONObject3.optInt("reward_back_type", 0);
            this.ax = optJSONObject3.optInt("reward_backup_timing", 0);
            this.ek = optJSONObject3.optInt("reward_backup_duration", Integer.MAX_VALUE);
            this.z = optJSONObject3.optInt("reward_is_callback", 0);
            this.ab = optJSONObject3.optBoolean("reward_need_click", false);
            this.wy = (float) optJSONObject3.optDouble("reward_speed_time", 1.0d);
            JSONObject optJSONObject4 = optJSONObject3.optJSONObject("reward_advanced_config");
            if (optJSONObject4 != null) {
                JSONObject optJSONObject5 = optJSONObject4.optJSONObject("easy_playable");
                if (optJSONObject5 != null) {
                    this.mi = optJSONObject5.optBoolean("enable");
                    double optDouble = optJSONObject5.optDouble("propose_reward", 0.0d);
                    this.dm = optDouble;
                    if (optDouble < 0.0d) {
                        this.dm = 0.0d;
                    }
                }
                JSONObject optJSONObject6 = optJSONObject4.optJSONObject("play_complete");
                if (optJSONObject6 != null) {
                    this.lg = optJSONObject6.optBoolean("enable");
                    double optDouble2 = optJSONObject6.optDouble("propose_reward", 0.0d);
                    this.m = optDouble2;
                    if (optDouble2 < 0.0d) {
                        this.m = 0.0d;
                    }
                    this.v = optJSONObject6.optString("tip_toast");
                    this.sl = optJSONObject6.optInt("min_duration");
                }
                JSONObject optJSONObject7 = optJSONObject4.optJSONObject("playable_interactive");
                if (optJSONObject7 != null) {
                    this.e = optJSONObject7.optBoolean("enable");
                    this.iy = optJSONObject7.optDouble("propose_reward", 0.0d);
                }
                JSONObject optJSONObject8 = optJSONObject4.optJSONObject("click_landing");
                if (optJSONObject8 != null) {
                    this.f = optJSONObject8.optBoolean("enable");
                    this.q = optJSONObject8.optDouble("propose_reward", 0.0d);
                    this.g = optJSONObject8.optInt("landing_view_time", 5);
                }
            }
        }
        this.jf = jSONObject.optInt("reward_full_play_time", 30);
        this.i = jSONObject.optInt("reward_full_time_type", 0);
        this.gi = jSONObject.optBoolean("interstitial_bg_transparent", false);
        this.mp = jSONObject.optInt("template_sign", 0);
        this.p = jSONObject.optBoolean("__is_use_local_time", false);
        this.x = jSONObject.optBoolean("__is_click_landing_reward", false);
    }

    public static int ax(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 5;
        }
        return Math.max(5, z.g);
    }

    public static boolean c(zw zwVar) {
        s z = z(zwVar);
        return z != null && z.z == 1;
    }

    public static double dm(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0.0d;
        }
        return z.m;
    }

    public static float dw(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 1.0f;
        }
        return z.wy;
    }

    public static int e(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0;
        }
        return z.i;
    }

    public static boolean eb(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.mi;
    }

    public static int ek(zw zwVar) {
        int i;
        s z = z(zwVar);
        if (z != null && (i = z.jf) >= 10 && i <= 60) {
            return i;
        }
        return 30;
    }

    public static boolean f(zw zwVar) {
        s z = z(zwVar);
        return z != null && z.p && e(zwVar) == 1;
    }

    public static ArrayList<gh> g(zw zwVar) {
        s z = z(zwVar);
        return z != null ? z.c : new ArrayList<>();
    }

    public static boolean gi(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.ab;
    }

    public static sp i(zw zwVar) {
        s z = z(zwVar);
        if (z != null) {
            return z.dw;
        }
        return null;
    }

    public static void ix(com.byazt.yk.l lVar) {
        st = lVar.get("reward_time_limited", 27000L);
        ix = lVar.get("reward_force_close_max_count", 0);
        l = lVar.get("reward_local_countdown_close_style", 0);
    }

    public static boolean iy(zw zwVar) {
        s z = z(zwVar);
        if (z != null && z.p) {
            return q.k(zwVar) || e(zwVar) == 1 || e(zwVar) == 2;
        }
        return false;
    }

    public static boolean jf(zw zwVar) {
        s z = z(zwVar);
        return z != null && z.ax == 1;
    }

    public static boolean k(zw zwVar) {
        s z = z(zwVar);
        return z != null && z.t == 1;
    }

    public static boolean l(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.re;
    }

    public static String lg(zw zwVar) {
        s z = z(zwVar);
        return z == null ? "" : TextUtils.isEmpty(z.v) ? "别急着跳过，继续观看完整视频，可获得更多额外奖励～" : z.v;
    }

    public static int m(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 30000;
        }
        int max = Math.max(z.sl, 30);
        return (max <= 60 ? max : 30) * 1000;
    }

    public static boolean mi(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.lg;
    }

    public static boolean p(zw zwVar) {
        s z = z(zwVar);
        if (z != null) {
            return z.gi;
        }
        return false;
    }

    public static boolean q(zw zwVar) {
        s z = z(zwVar);
        if (z != null && z.x) {
            return t(zwVar);
        }
        return false;
    }

    public static int qj(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0;
        }
        return z.mp;
    }

    public static double re(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0.0d;
        }
        return z.dm;
    }

    public static double sl(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0.0d;
        }
        return z.iy;
    }

    public static void st(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject != null) {
            try {
                st = optJSONObject.optLong("reward_time_limited", 27000L);
                ix = optJSONObject.optInt("reward_force_close_max_count", 0);
                l = optJSONObject.optInt("reward_local_countdown_close_style", 0);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean t(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.f;
    }

    public static boolean v(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.e;
    }

    public static boolean x(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return false;
        }
        return z.qj;
    }

    private static s z(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.jz();
    }

    public static boolean l() {
        return l == 1;
    }

    public static boolean l(zw zwVar, boolean z) {
        s z2 = z(zwVar);
        return (z2 != null && z && z2.y == 1) ? false : true;
    }

    public void ix(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            ArrayList<gh> arrayList = this.c;
            if (arrayList != null && arrayList.size() != 0) {
                Iterator<gh> it = this.c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().st());
                }
            }
            jSONObject2.put("retain_dialog_config", jSONArray);
            sp spVar = this.dw;
            if (spVar != null) {
                spVar.st(jSONObject2);
            }
            jSONObject2.put("endcard_transform_enabled", this.qj);
            jSONObject2.put("video_no_play_start", this.y);
            jSONObject.put("reward", jSONObject2);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(MediationConstant.REWARD_NAME, this.k);
            jSONObject3.put(MediationConstant.REWARD_AMOUNT, this.eb);
            jSONObject3.put("reward_info_show", this.re);
            jSONObject3.put("reward_back_type", this.t);
            jSONObject3.put("reward_backup_timing", this.ax);
            jSONObject3.put("reward_backup_duration", this.ek);
            jSONObject3.put("reward_is_callback", this.z);
            jSONObject3.put("reward_need_click", this.ab);
            jSONObject3.put("reward_speed_time", this.wy);
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("enable", this.mi);
            jSONObject5.put("propose_reward", this.dm);
            jSONObject4.put("easy_playable", jSONObject5);
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("enable", this.lg);
            jSONObject6.put("propose_reward", this.m);
            jSONObject6.put("tip_toast", this.v);
            jSONObject6.put("min_duration", this.sl);
            jSONObject4.put("play_complete", jSONObject6);
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("enable", this.e);
            jSONObject7.put("propose_reward", this.iy);
            jSONObject4.put("playable_interactive", jSONObject7);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("enable", this.f);
            jSONObject8.put("propose_reward", this.q);
            jSONObject8.put("landing_view_time", this.g);
            jSONObject4.put("click_landing", jSONObject8);
            jSONObject3.put("reward_advanced_config", jSONObject4);
            jSONObject.put("reward_data", jSONObject3);
        } catch (JSONException e2) {
            com.byazt.hd.ax.st(e2);
        }
        try {
            jSONObject.put("reward_full_play_time", this.jf);
            jSONObject.put("reward_full_time_type", this.i);
            jSONObject.put("interstitial_bg_transparent", this.gi);
            jSONObject.put("template_sign", this.mp);
            jSONObject.put("__is_use_local_time", this.p);
            jSONObject.put("__is_click_landing_reward", this.x);
        } catch (JSONException e3) {
            com.byazt.hd.ax.st(e3);
        }
    }

    public static void st(com.byazt.yk.l lVar) {
        lVar.put("reward_time_limited", st);
        lVar.put("reward_force_close_max_count", ix);
        lVar.put("reward_local_countdown_close_style", l);
    }

    public static String st(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return "";
        }
        return z.k;
    }

    public static long st() {
        return st;
    }

    public static float st(zw zwVar, int i) {
        double re;
        if (i == 0) {
            return 1.0f;
        }
        if (i == 1) {
            re = re(zwVar);
        } else if (i == 2) {
            re = dm(zwVar);
        } else {
            if (i != 3) {
                return 0.0f;
            }
            re = sl(zwVar);
        }
        return (float) re;
    }

    public static void st(zw zwVar, boolean z) {
        s z2 = z(zwVar);
        if (z2 != null) {
            z2.p = z;
        }
    }

    public static int ix(zw zwVar) {
        s z = z(zwVar);
        if (z == null) {
            return 0;
        }
        return z.eb;
    }

    public static long ix() {
        return ix;
    }

    public static void ix(zw zwVar, boolean z) {
        s z2 = z(zwVar);
        if (z2 != null) {
            z2.x = z;
        }
    }

    public static int ix(zw zwVar, int i) {
        int i2;
        s z = z(zwVar);
        return (z != null && (i2 = z.ek) > 0) ? Math.min(i, i2) : i;
    }
}
