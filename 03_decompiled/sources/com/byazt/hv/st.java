package com.byazt.hv;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.tmb.aa;
import com.byazt.tmb.an;
import com.byazt.tmb.ez;
import com.byazt.tmb.j;
import com.byazt.tmb.rt;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static com.byazt.tmb.re eb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.byazt.tmb.re reVar = new com.byazt.tmb.re();
        reVar.k(jSONObject.optString("developer_name"));
        reVar.ix(jSONObject.optString("app_version"));
        JSONArray optJSONArray = jSONObject.optJSONArray("permissions");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            reVar.ix(optJSONArray);
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    reVar.st(optJSONObject.optString("permission_name"), optJSONObject.optString("permission_desc"));
                }
            }
        }
        reVar.st(jSONObject.optString("permissions_url"));
        reVar.st(jSONObject.optInt("score", 0));
        reVar.st(jSONObject.optJSONArray("creative_tags"));
        reVar.eb(jSONObject.optString("privacy_policy_url"));
        reVar.re(jSONObject.optString("desc_url"));
        reVar.mi(jSONObject.optString("reg_number"));
        reVar.dm(jSONObject.optString("reg_url"));
        reVar.m(jSONObject.optString("app_name"));
        reVar.lg(jSONObject.optString("package_name"));
        return reVar;
    }

    public static com.byazt.tmb.eb ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.byazt.tmb.eb ebVar = new com.byazt.tmb.eb();
        ebVar.l(jSONObject.optString("app_name"));
        ebVar.k(jSONObject.optString("package_name"));
        ebVar.ix(jSONObject.optString("download_url"));
        ebVar.st(jSONObject.optInt("score", 4));
        ebVar.ix(jSONObject.optInt("comment_num", 0));
        ebVar.l(jSONObject.optInt("app_size", 0));
        ebVar.st(jSONObject.optString("quick_app_url", ""));
        return ebVar;
    }

    public static com.byazt.tmb.dw k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.byazt.tmb.dw dwVar = new com.byazt.tmb.dw();
        dwVar.k(jSONObject.optString("bg_url"));
        dwVar.l(jSONObject.optString("title"));
        dwVar.st(jSONObject.optString("reward_image_url"));
        dwVar.ix(jSONObject.optString("reward_title"));
        dwVar.eb(jSONObject.optString(MediaFormat.KEY_SUBTITLE));
        return dwVar;
    }

    public static com.byazt.tmb.c l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.byazt.tmb.c cVar = new com.byazt.tmb.c();
        cVar.l(jSONObject.optString("ugen_dialog_md5"));
        cVar.ix(jSONObject.optString("ugen_dialog_url"));
        cVar.st(jSONObject.optString("dialog_style"));
        return cVar;
    }

    private static Map<String, Object> mi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    private static com.byazt.tmb.jf re(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.byazt.tmb.jf jfVar = new com.byazt.tmb.jf();
        jfVar.st(jSONObject.optInt("ah", 1));
        jfVar.ix(jSONObject.optInt(CommonNetImpl.AM, 1));
        return jfVar;
    }

    public static Pair<com.byazt.tmb.st, ArrayList<Integer>> st(JSONObject jSONObject, com.byazt.cy.ix ixVar, rt rtVar, long j) {
        if (jSONObject == null) {
            return null;
        }
        try {
            com.byazt.tmb.st stVar = new com.byazt.tmb.st();
            stVar.st(jSONObject.optString("request_id"));
            stVar.st(jSONObject.optInt("ret"));
            stVar.ix(jSONObject.optString("message"));
            String optString = jSONObject.optString("auction_price");
            com.byazt.iv.q.ix(jSONObject.optString("client_ipv4", ""));
            boolean optBoolean = jSONObject.optBoolean("need_get_materials");
            if (stVar.st() != 0) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int i = 0;
                while (i < optJSONArray.length()) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    i++;
                    zw st = st(optJSONObject, ixVar, rtVar, i);
                    int st2 = st(st, ixVar != null ? ixVar.g() : 0);
                    boolean vr = st.vr();
                    String by = st.by();
                    if (st2 != 200 && ((!optBoolean && !vr) || TextUtils.isEmpty(by))) {
                        arrayList.add(Integer.valueOf(st2));
                    }
                    st.ab(optString);
                    st.l(j);
                    st.re(optBoolean);
                    stVar.st(st);
                }
            }
            return new Pair<>(stVar, arrayList);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    private static int ix(zw zwVar, int i) {
        if (i != 3 && i != 4 && i != 0) {
            if (!yq.st(zwVar)) {
                return 416;
            }
            if (TextUtils.isEmpty(yq.mi(zwVar))) {
                return 417;
            }
        }
        return 200;
    }

    private static int ix(List<com.byazt.tmb.mp> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (com.byazt.tmb.mp mpVar : list) {
            if (mpVar == null) {
                return 411;
            }
            if (TextUtils.isEmpty(mpVar.st())) {
                return 412;
            }
        }
        return 200;
    }

    public static zw st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return st(jSONObject, (com.byazt.cy.ix) null, (rt) null, 0);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0596  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.tmb.zw st(org.json.JSONObject r19, com.byazt.cy.ix r20, com.byazt.tmb.rt r21, int r22) {
        /*
            Method dump skipped, instructions count: 2444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.st.st(org.json.JSONObject, com.byazt.cy.ix, com.byazt.tmb.rt, int):com.byazt.tmb.zw");
    }

    private static com.byazt.rk.st st(JSONObject jSONObject, zw zwVar) {
        com.byazt.rk.st stVar = new com.byazt.rk.st();
        stVar.st(jSONObject.optString("id"));
        stVar.ix(jSONObject.optString("md5"));
        stVar.l(jSONObject.optString("url"));
        stVar.st(jSONObject.optInt(a.InterfaceC0463a.hnadsd));
        return stVar;
    }

    private static void st(zw zwVar, JSONObject jSONObject) {
        com.byazt.tmb.iy ps;
        if (zwVar == null || jSONObject == null) {
            return;
        }
        if ((yq.st(zwVar) || an.st(zwVar)) && (ps = zwVar.ps()) != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("reward_live_deep_link_params");
            j jVar = new j();
            if (optJSONObject != null) {
                jVar.st(optJSONObject.optString("reward_live_deep_link_user_id"));
                jVar.eb(optJSONObject.optString("reward_live_deep_link_request_id"));
                jVar.ix(optJSONObject.optString("reward_live_deep_link_room_id"));
                jVar.l(optJSONObject.optString("reawrd_live_short_touch_params"));
                jVar.k(optJSONObject.optString("reawrd_live_extra_pangle_scheme_params"));
                jVar.st(optJSONObject.optLong("reward_live_last_time"));
                zwVar.st(jVar);
            } else {
                Map<String, String> st = com.byazt.iv.zw.st(ps.ix());
                if (st == null || st.size() <= 0) {
                    return;
                }
                jVar.st(st.get(SocializeConstants.TENCENT_UID));
                jVar.eb(st.get("request_id"));
                jVar.ix(st.get("room_id"));
                jVar.l(st.get("live_short_touch_params"));
                jVar.k(st.get("extra_pangle_scheme_params"));
                zwVar.st(jVar);
            }
            zwVar.m(jSONObject.optBoolean("not_valid_download_url", false));
        }
    }

    private static aa st(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return null;
        }
        aa aaVar = new aa();
        double optDouble = jSONObject.optDouble("splash_clickarea", 1.0d);
        aaVar.st((int) ((optDouble == 1.0d || optDouble == 2.0d) ? optDouble : 1.0d));
        aaVar.mi(jSONObject.optInt("splash_style_id", 0));
        aaVar.st(jSONObject.optString("splash_clicktext", ""));
        aaVar.ix(jSONObject.optInt("area_height", 50));
        aaVar.l(jSONObject.optInt("area_width", TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS));
        if (i == 2) {
            aaVar.k(jSONObject.optInt("area_blank_height", 32));
        } else {
            aaVar.k(jSONObject.optInt("area_blank_height", 82));
        }
        aaVar.eb(jSONObject.optInt("half_blank_height", 56));
        aaVar.ix(jSONObject.optString("btn_background_dest_color", "#008DEA"));
        aaVar.l(jSONObject.optString("top_splash_clicktext"));
        aaVar.st(jSONObject.optJSONObject("text_config"));
        aaVar.ix(jSONObject.optJSONObject("top_text_config"));
        aaVar.dm(jSONObject.optInt("sliding_distance", 5));
        aaVar.st(jSONObject.optJSONObject("slide_area"), i);
        aaVar.re(jSONObject.optInt("splash_load_time_optimization"));
        JSONObject optJSONObject = jSONObject.optJSONObject("mock_interact");
        if (optJSONObject != null) {
            try {
                aaVar.st((float) optJSONObject.optDouble("enable_ratio", 0.0d));
                aaVar.lg(optJSONObject.optInt("backup_add", 0));
                aaVar.m(optJSONObject.optInt("slide_direction", 0));
                aaVar.v(optJSONObject.optInt("slide_threshold", 55));
                aaVar.sl(optJSONObject.optInt("view_height_dynamic", 0));
                aaVar.ix((float) optJSONObject.optDouble("view_height_percent", 0.0d));
                aaVar.t(optJSONObject.optInt("view_post", 100));
                aaVar.ax(optJSONObject.optInt("ignore_up", 0));
                aaVar.ek(optJSONObject.optInt("long_press_duration", 0));
                aaVar.e(optJSONObject.optInt("long_press_threshold", 10));
            } catch (Exception unused) {
                com.byazt.hd.ax.k("SplashControl", "interact parse error");
            }
        }
        return aaVar;
    }

    public static int st(zw zwVar, int i) {
        if (TextUtils.isEmpty(zwVar.yj()) || zwVar.yj().length() <= 1) {
            return 401;
        }
        int st = st(zwVar.ps());
        if (st != 200) {
            return st;
        }
        int st2 = st(zwVar);
        if (st2 != 200) {
            return st2;
        }
        int hb = zwVar.hb();
        if (hb == 2 || hb == 3) {
            if (TextUtils.isEmpty(zwVar.oc())) {
                return 405;
            }
        } else if (hb != 4) {
            if (hb == 5 && TextUtils.isEmpty(zwVar.us())) {
                return 408;
            }
        } else {
            st2 = st(zwVar.iv());
            if (st2 != 200) {
                return st2;
            }
        }
        int lx = zwVar.lx();
        if (lx != 2 && lx != 3 && lx != 4) {
            if (lx == 5 || lx == 15) {
                st2 = ez.m(zwVar);
                if (st2 != 200) {
                    return st2;
                }
            } else if (lx != 16) {
                if (lx == 166 && (st2 = ix(zwVar, i)) != 200) {
                    return st2;
                }
            }
            return st2;
        }
        st2 = ix(zwVar.r());
        if (st2 != 200) {
        }
        return st2;
    }

    private static int st(zw zwVar) {
        if (zwVar.lx() != 166 || !yq.st(zwVar) || z.eb()) {
            return 200;
        }
        com.byazt.hd.ax.l("穿山甲sdk没有集成点播/直播aar，不支持直播物料");
        return 404;
    }

    private static int st(com.byazt.tmb.iy iyVar) {
        if (iyVar == null) {
            return 200;
        }
        return (TextUtils.isEmpty(iyVar.ix()) || TextUtils.isEmpty(iyVar.k())) ? TextUtils.isEmpty(iyVar.ix()) ? 402 : 418 : (iyVar.eb() == 1 || iyVar.eb() == 2) ? 200 : 403;
    }

    private static int st(com.byazt.tmb.eb ebVar) {
        if (ebVar == null) {
            return 406;
        }
        return TextUtils.isEmpty(ebVar.ix()) ? 407 : 200;
    }

    public static void st(List<zw> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        List<zw> subList = list.subList(1, list.size());
        JSONArray jSONArray = new JSONArray();
        Iterator<zw> it = subList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().cb());
        }
        if (jSONArray.length() > 0) {
            list.get(0).j(jSONArray.toString());
        }
    }
}
