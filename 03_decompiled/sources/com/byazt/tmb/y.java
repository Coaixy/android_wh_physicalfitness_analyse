package com.byazt.tmb;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class y {
    public static int ax;
    public static int e;
    public static int ek;
    public static int f;
    public static int ix;
    public static int iy;
    public static int k;
    public static int l;
    public static int lg;
    public static int m;
    public static int sl;
    public static int st;
    public static int t;
    public static int v;
    public final String c;
    public final int g;
    public final int i;
    public final int jf;
    public final int p;
    public final int q;
    public final int x;
    public static final ArrayList<int[]> eb = new ArrayList<>();
    public static final ArrayList<int[]> re = new ArrayList<>();
    public static final ArrayList<int[]> mi = new ArrayList<>();
    public static final ArrayList<int[]> dm = new ArrayList<>();
    public static String dw = "已为您延迟到奖励下发后再播放下一个";
    public static int gi = 3;
    public static int qj = 0;
    public static int z = 0;

    public y(JSONObject jSONObject) {
        this.x = jSONObject.optInt("carousel_pos", -1);
        this.q = jSONObject.optInt("insert_ad_control", 0);
        this.g = jSONObject.optInt("refresh_ad_control", 0);
        this.p = jSONObject.optInt("refresh_ad_imp_max_time", 0);
        this.jf = jSONObject.optInt("force_refresh_ad_control", 0);
        this.i = jSONObject.optInt("web_refresh_control", 0);
        this.c = jSONObject.optString("carousel_tip_content", "秒后将继续播放下一个");
    }

    public static int ax() {
        return z;
    }

    public static int dm() {
        return lg;
    }

    public static int eb() {
        return l;
    }

    public static boolean ix() {
        return ix == 1;
    }

    public static boolean k() {
        return e == 1;
    }

    public static boolean l() {
        return ax == 1;
    }

    public static int lg() {
        return iy;
    }

    public static int m() {
        return f / 1000;
    }

    public static int mi() {
        return ek;
    }

    public static int re() {
        return k;
    }

    public static int sl() {
        return gi;
    }

    public static void st(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject != null) {
            try {
                int optInt = optJSONObject.optInt("insert_ad_control", 1);
                st = optInt;
                if (optInt < 0 || optInt > 1) {
                    st = 1;
                }
                int optInt2 = optJSONObject.optInt("insert_ad_control_fs", 1);
                ix = optInt2;
                if (optInt2 < 0 || optInt2 > 1) {
                    ix = 1;
                }
                l = optJSONObject.optInt("insert_ad_req_num", 3);
                k = optJSONObject.optInt("insert_ad_req_num_fs", 2);
                lg = optJSONObject.optInt("insert_ad_toast_max_time", 5);
                m = optJSONObject.optInt("insert_ad_tip_max_time", 0);
                v = optJSONObject.optInt("insert_ad_tip_max_time_fs", 3);
                sl = optJSONObject.optInt("refresh_ad_tip_max_time", 3);
                t = optJSONObject.optInt("refresh_ad_tip_max_time_fs", 3);
                int optInt3 = optJSONObject.optInt("refresh_ad_control", 1);
                ax = optInt3;
                if (optInt3 < 0 || optInt3 > 1) {
                    ax = 1;
                }
                ek = optJSONObject.optInt("refresh_ad_req_num", 3);
                int optInt4 = optJSONObject.optInt("force_refresh_ad_control", 1);
                e = optInt4;
                if (optInt4 < 0 || optInt4 > 1) {
                    e = 1;
                }
                iy = optJSONObject.optInt("force_refresh_ad_pause_over_time", 5000);
                f = optJSONObject.optInt("refresh_ad_reduce_time", 0);
                JSONArray optJSONArray = optJSONObject.optJSONArray("insert_ad_pt_show_time");
                if (optJSONArray == null || optJSONArray.length() <= 0) {
                    eb.add(new int[]{0, 500});
                } else {
                    eb.clear();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(i);
                        if (optJSONArray2 != null && optJSONArray2.length() == 2) {
                            eb.add(new int[]{optJSONArray2.optInt(0), optJSONArray2.optInt(1)});
                        }
                    }
                }
                JSONArray optJSONArray3 = optJSONObject.optJSONArray("insert_ad_vd_show_time");
                if (optJSONArray3 == null || optJSONArray3.length() <= 0) {
                    re.add(new int[]{0, 500});
                } else {
                    re.clear();
                    for (int i2 = 0; i2 < optJSONArray3.length(); i2++) {
                        JSONArray optJSONArray4 = optJSONArray3.optJSONArray(i2);
                        if (optJSONArray4 != null && optJSONArray4.length() == 2) {
                            re.add(new int[]{optJSONArray4.optInt(0), optJSONArray4.optInt(1)});
                        }
                    }
                }
                JSONArray optJSONArray5 = optJSONObject.optJSONArray("insert_ad_pt_show_time_fs");
                if (optJSONArray5 == null || optJSONArray5.length() <= 0) {
                    mi.add(new int[]{0, 500});
                } else {
                    mi.clear();
                    for (int i3 = 0; i3 < optJSONArray5.length(); i3++) {
                        JSONArray optJSONArray6 = optJSONArray5.optJSONArray(i3);
                        if (optJSONArray6 != null && optJSONArray6.length() == 2) {
                            mi.add(new int[]{optJSONArray6.optInt(0), optJSONArray6.optInt(1)});
                        }
                    }
                }
                JSONArray optJSONArray7 = optJSONObject.optJSONArray("insert_ad_vd_show_time_fs");
                if (optJSONArray7 == null || optJSONArray7.length() <= 0) {
                    dm.add(new int[]{0, 500});
                } else {
                    dm.clear();
                    for (int i4 = 0; i4 < optJSONArray7.length(); i4++) {
                        JSONArray optJSONArray8 = optJSONArray7.optJSONArray(i4);
                        if (optJSONArray8 != null && optJSONArray8.length() == 2) {
                            dm.add(new int[]{optJSONArray8.optInt(0), optJSONArray8.optInt(1)});
                        }
                    }
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("reward_aggregation_config");
                if (optJSONObject2 != null) {
                    dw = optJSONObject2.optString("refresh_ad_clickafter_tip_content", "已为您延迟到奖励下发后再播放下一个");
                    gi = optJSONObject2.optInt("refresh_ad_clickafter_tip_content_max_time", 3);
                    qj = optJSONObject2.optInt("refresh_ad_ifclick_swtich");
                    z = optJSONObject2.optInt("refresh_ad_ifclick_swtich_fs");
                }
            } catch (Exception unused) {
            }
        }
    }

    public static int t() {
        return qj;
    }

    public static String v() {
        return dw;
    }

    public static int eb(zw zwVar) {
        y mi2 = mi(zwVar);
        if (mi2 == null) {
            return 0;
        }
        return mi2.p;
    }

    public static int ix(boolean z2) {
        return z2 ? sl : t;
    }

    public static int k(zw zwVar) {
        y mi2 = mi(zwVar);
        if (mi2 == null) {
            return -1;
        }
        return mi2.x;
    }

    public static int l(zw zwVar) {
        y mi2 = mi(zwVar);
        if (mi2 == null) {
            return 0;
        }
        return mi2.jf;
    }

    private static y mi(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.b();
    }

    public static String re(zw zwVar) {
        y mi2 = mi(zwVar);
        return mi2 == null ? "秒后将继续播放下一个" : mi2.c;
    }

    private static boolean ix(boolean z2, int i) {
        if (z2) {
            Iterator<int[]> it = dm.iterator();
            while (it.hasNext()) {
                int[] next = it.next();
                if (i >= next[0] && i <= next[1]) {
                    return true;
                }
            }
        } else {
            Iterator<int[]> it2 = mi.iterator();
            while (it2.hasNext()) {
                int[] next2 = it2.next();
                if (i >= next2[0] && i <= next2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean k(zw zwVar, boolean z2) {
        return (!z2 || ix == 1) && st(zwVar) == 1 && k(zwVar) > 0;
    }

    private static boolean l(zw zwVar, boolean z2) {
        return (!z2 || st == 1) && st(zwVar) == 1 && k(zwVar) > 0;
    }

    public static void ix(com.byazt.yk.l lVar) {
        try {
            lVar.put("insert_ad_control", st);
            lVar.put("insert_ad_control_fs", ix);
            lVar.put("insert_ad_req_num", l);
            lVar.put("insert_ad_req_num_fs", k);
            lVar.put("insert_ad_toast_max_time", lg);
            lVar.put("insert_ad_tip_max_time", m);
            lVar.put("insert_ad_tip_max_time_fs", v);
            lVar.put("refresh_ad_tip_max_time", sl);
            lVar.put("refresh_ad_tip_max_time_fs", t);
            lVar.put("refresh_ad_control", ax);
            lVar.put("refresh_ad_req_num", ek);
            lVar.put("force_refresh_ad_control", e);
            lVar.put("force_refresh_ad_pause_over_time", iy);
            lVar.put("refresh_ad_reduce_time", f);
            ArrayList<int[]> arrayList = eb;
            if (!arrayList.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator<int[]> it = arrayList.iterator();
                while (it.hasNext()) {
                    int[] next = it.next();
                    if (next != null && next.length == 2) {
                        hashSet.add(next[0] + "," + next[1]);
                    }
                }
                lVar.put("insert_ad_pt_show_time", hashSet);
            }
            ArrayList<int[]> arrayList2 = re;
            if (!arrayList2.isEmpty()) {
                HashSet hashSet2 = new HashSet();
                Iterator<int[]> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    int[] next2 = it2.next();
                    if (next2 != null && next2.length == 2) {
                        hashSet2.add(next2[0] + "," + next2[1]);
                    }
                }
                lVar.put("insert_ad_vd_show_time", hashSet2);
            }
            ArrayList<int[]> arrayList3 = mi;
            if (!arrayList3.isEmpty()) {
                HashSet hashSet3 = new HashSet();
                Iterator<int[]> it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    int[] next3 = it3.next();
                    if (next3 != null && next3.length == 2) {
                        hashSet3.add(next3[0] + "," + next3[1]);
                    }
                }
                lVar.put("insert_ad_pt_show_time_fs", hashSet3);
            }
            ArrayList<int[]> arrayList4 = dm;
            if (!arrayList4.isEmpty()) {
                HashSet hashSet4 = new HashSet();
                Iterator<int[]> it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    int[] next4 = it4.next();
                    if (next4 != null && next4.length == 2) {
                        hashSet4.add(next4[0] + "," + next4[1]);
                    }
                }
                lVar.put("insert_ad_vd_show_time_fs", hashSet4);
            }
            lVar.put("refresh_ad_ifclick_swtich_fs", z);
            lVar.put("refresh_ad_ifclick_swtich", qj);
            lVar.put("refresh_ad_clickafter_tip_content", dw);
            lVar.put("refresh_ad_clickafter_tip_content_max_time", gi);
        } catch (Exception unused) {
        }
    }

    public void ix(JSONObject jSONObject) {
        try {
            jSONObject.put("carousel_pos", this.x);
            jSONObject.put("insert_ad_control", this.q);
            jSONObject.put("refresh_ad_control", this.g);
            jSONObject.put("refresh_ad_imp_max_time", this.p);
            jSONObject.put("force_refresh_ad_control", this.jf);
            jSONObject.put("web_refresh_control", this.i);
            jSONObject.put("carousel_tip_content", this.c);
        } catch (JSONException unused) {
        }
    }

    public static int ix(zw zwVar) {
        y mi2 = mi(zwVar);
        if (mi2 == null) {
            return 0;
        }
        return mi2.g;
    }

    public static boolean ix(zw zwVar, boolean z2) {
        return (!z2 || e == 1) && l(zwVar) == 1 && k(zwVar) > 0;
    }

    public static boolean ix(boolean z2, zw zwVar, boolean z3) {
        return st(z2, zwVar, z3) || st(zwVar, z3) || ix(zwVar, z3);
    }

    public static boolean st() {
        return st == 1;
    }

    public static int st(boolean z2) {
        if (z2) {
            return m;
        }
        return v;
    }

    public static boolean st(boolean z2, boolean z3, int i) {
        return z2 ? st(z3, i) : ix(z3, i);
    }

    private static boolean st(boolean z2, int i) {
        if (z2) {
            Iterator<int[]> it = re.iterator();
            while (it.hasNext()) {
                int[] next = it.next();
                if (i >= next[0] && i <= next[1]) {
                    return true;
                }
            }
        } else {
            Iterator<int[]> it2 = eb.iterator();
            while (it2.hasNext()) {
                int[] next2 = it2.next();
                if (i >= next2[0] && i <= next2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean st(int i, zw zwVar, boolean z2) {
        return eb(zwVar) > 0 && i * 1000 >= eb(zwVar) - (ix(z2) * 1000);
    }

    public static boolean st(int i, zw zwVar) {
        return eb(zwVar) > 0 && i * 1000 >= eb(zwVar);
    }

    public static void st(com.byazt.yk.l lVar) {
        try {
            st = lVar.getInt("insert_ad_control", 1);
            ix = lVar.getInt("insert_ad_control_fs", 1);
            l = lVar.getInt("insert_ad_req_num", 3);
            k = lVar.getInt("insert_ad_req_num_fs", 2);
            lg = lVar.getInt("insert_ad_toast_max_time", 5);
            m = lVar.getInt("insert_ad_tip_max_time", 0);
            v = lVar.getInt("insert_ad_tip_max_time_fs", 3);
            sl = lVar.getInt("refresh_ad_tip_max_time", 3);
            t = lVar.getInt("refresh_ad_tip_max_time_fs", 3);
            ax = lVar.getInt("refresh_ad_control", 1);
            ek = lVar.getInt("refresh_ad_req_num", 3);
            e = lVar.getInt("force_refresh_ad_control", 1);
            iy = lVar.getInt("force_refresh_ad_pause_over_time", 5000);
            f = lVar.getInt("refresh_ad_reduce_time", 0);
            Set<String> stringSet = lVar.getStringSet("insert_ad_pt_show_time", null);
            if (stringSet != null && !stringSet.isEmpty()) {
                eb.clear();
                Iterator<String> it = stringSet.iterator();
                while (it.hasNext()) {
                    String[] split = it.next().split(",");
                    if (split.length == 2) {
                        eb.add(new int[]{Integer.parseInt(split[0]), Integer.parseInt(split[1])});
                    }
                }
            }
            Set<String> stringSet2 = lVar.getStringSet("insert_ad_vd_show_time", null);
            if (stringSet2 != null && !stringSet2.isEmpty()) {
                re.clear();
                Iterator<String> it2 = stringSet2.iterator();
                while (it2.hasNext()) {
                    String[] split2 = it2.next().split(",");
                    if (split2.length == 2) {
                        re.add(new int[]{Integer.parseInt(split2[0]), Integer.parseInt(split2[1])});
                    }
                }
            }
            Set<String> stringSet3 = lVar.getStringSet("insert_ad_pt_show_time_fs", null);
            if (stringSet3 != null && !stringSet3.isEmpty()) {
                mi.clear();
                Iterator<String> it3 = stringSet3.iterator();
                while (it3.hasNext()) {
                    String[] split3 = it3.next().split(",");
                    if (split3.length == 2) {
                        mi.add(new int[]{Integer.parseInt(split3[0]), Integer.parseInt(split3[1])});
                    }
                }
            }
            Set<String> stringSet4 = lVar.getStringSet("insert_ad_vd_show_time_fs", null);
            if (stringSet4 != null && !stringSet4.isEmpty()) {
                dm.clear();
                Iterator<String> it4 = stringSet4.iterator();
                while (it4.hasNext()) {
                    String[] split4 = it4.next().split(",");
                    if (split4.length == 2) {
                        dm.add(new int[]{Integer.parseInt(split4[0]), Integer.parseInt(split4[1])});
                    }
                }
            }
            dw = lVar.getString("refresh_ad_clickafter_tip_content", "已为您延迟到奖励下发后再播放下一个");
            gi = lVar.getInt("refresh_ad_clickafter_tip_content_max_time", 3);
            qj = lVar.getInt("refresh_ad_ifclick_swtich", 0);
            z = lVar.getInt("refresh_ad_ifclick_swtich_fs", 0);
        } catch (Exception unused) {
        }
    }

    public static int st(zw zwVar) {
        y mi2 = mi(zwVar);
        if (mi2 == null) {
            return 0;
        }
        return mi2.q;
    }

    public static boolean st(boolean z2, zw zwVar, boolean z3) {
        return z2 ? l(zwVar, z3) : k(zwVar, z3);
    }

    public static boolean st(zw zwVar, boolean z2) {
        return (!z2 || ax == 1) && ix(zwVar) == 1 && k(zwVar) > 0;
    }
}
