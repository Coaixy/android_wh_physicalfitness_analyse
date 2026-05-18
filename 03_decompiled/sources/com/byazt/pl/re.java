package com.byazt.pl;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.hd.ax;
import com.byazt.pl.eb;
import com.byazt.ty.t;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 265, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static HashMap<String, String> mi;
    public l eb;
    public JSONObject ix;
    public st k;
    public com.byazt.ft.l l;
    public com.byazt.ft.k re;
    public JSONObject st;

    @com.byazt.od.st(st = {0, 1, 265, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st {
        public float ix;
        public boolean l;
        public float st;

        public static st st(JSONObject jSONObject) {
            st stVar = new st();
            if (jSONObject != null) {
                stVar.st = (float) jSONObject.optDouble("width");
                stVar.ix = (float) jSONObject.optDouble("height");
                stVar.l = jSONObject.optBoolean("isLandscape");
            }
            return stVar;
        }
    }

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        mi = hashMap;
        hashMap.put(MediaFormat.KEY_SUBTITLE, "description");
        mi.put("source", "source|app.app_name");
        mi.put("screenshot", "dynamic_creative.screenshot");
    }

    public re(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.st = jSONObject;
        this.ix = jSONObject2;
        this.l = new com.byazt.ft.l(jSONObject2);
        this.k = st.st(jSONObject3);
        this.re = com.byazt.ft.k.st(jSONObject4);
    }

    private void ix(com.byazt.ft.dm dmVar) {
        com.byazt.ft.l lVar;
        Object st2;
        Object st3;
        Object st4;
        Object st5;
        if (dmVar == null || (lVar = this.l) == null || (st2 = lVar.st("image.0.url")) == null) {
            return;
        }
        String valueOf = String.valueOf(st2);
        if (TextUtils.isEmpty(valueOf) || (st3 = this.l.st("title")) == null) {
            return;
        }
        String valueOf2 = String.valueOf(st3);
        if (TextUtils.isEmpty(valueOf2) || (st4 = this.l.st("description")) == null) {
            return;
        }
        String valueOf3 = String.valueOf(st4);
        if (TextUtils.isEmpty(valueOf3) || (st5 = this.l.st("icon")) == null) {
            return;
        }
        String valueOf4 = String.valueOf(st5);
        if (TextUtils.isEmpty(valueOf4)) {
            return;
        }
        Object st6 = this.l.st("app.app_name");
        Object st7 = this.l.st("source");
        if (st6 == null && st7 == null) {
            return;
        }
        if (st6 == null) {
            st6 = st7;
        }
        String valueOf5 = String.valueOf(st6);
        if (TextUtils.isEmpty(valueOf5)) {
            return;
        }
        dmVar.st("imageUrl", valueOf);
        dmVar.st("title", valueOf2);
        dmVar.st("description", valueOf3);
        dmVar.st("icon", valueOf4);
        dmVar.st("app_name", valueOf5);
        dmVar.st(true);
    }

    public com.byazt.ft.dm st(double d, int i, double d2, String str, t tVar) {
        JSONObject jSONObject;
        this.l.st();
        try {
            jSONObject = new JSONObject(this.re.ix);
        } catch (JSONException e) {
            ax.st(e);
            jSONObject = null;
        }
        com.byazt.ft.dm st2 = st(k.st(this.st, jSONObject), (com.byazt.ft.dm) null);
        st(st2);
        eb ebVar = new eb(d, i, d2, str, tVar);
        eb.st stVar = new eb.st();
        st stVar2 = this.k;
        stVar.st = stVar2.st;
        stVar.ix = stVar2.ix;
        stVar.l = 0.0f;
        ebVar.st(stVar);
        ebVar.st(st2, 0.0f, 0.0f);
        ebVar.st();
        com.byazt.ft.ix ixVar = ebVar.st;
        if (ixVar.k == 65536.0f) {
            return null;
        }
        return ixVar.re;
    }

    private void st(com.byazt.ft.dm dmVar) {
        int st2;
        if (dmVar == null) {
            return;
        }
        if (com.byazt.cb.st.st().l() != null) {
            st2 = com.byazt.cb.st.st().l().ek();
        } else {
            st2 = com.byazt.qh.dm.st(com.byazt.xf.k.getContext());
        }
        int ix = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), st2);
        st stVar = this.k;
        float min = stVar.l ? stVar.st : Math.min(stVar.st, ix);
        if (this.k.ix == 0.0f) {
            dmVar.eb(min);
            dmVar.m().eb().m("auto");
            dmVar.re(0.0f);
        } else {
            dmVar.eb(min);
            int ix2 = com.byazt.qh.dm.ix(com.byazt.xf.k.getContext(), com.byazt.qh.dm.l(com.byazt.xf.k.getContext()));
            st stVar2 = this.k;
            dmVar.re(stVar2.l ? stVar2.ix : Math.min(stVar2.ix, ix2));
            dmVar.m().eb().m("fixed");
        }
    }

    public com.byazt.ft.dm st(JSONObject jSONObject, com.byazt.ft.dm dmVar) {
        int length;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("type");
        if (TextUtils.equals(optString, "custom-component-vessel")) {
            int optInt = jSONObject.optInt("componentId");
            if (this.re != null) {
                l lVar = new l();
                this.eb = lVar;
                JSONObject st2 = lVar.st(this.re.st, optInt, jSONObject);
                if (st2 != null) {
                    jSONObject = st2;
                }
            }
        }
        com.byazt.ft.dm st3 = st(jSONObject);
        st3.st(dmVar);
        JSONArray optJSONArray = jSONObject.optJSONArray("children");
        if (optJSONArray == null) {
            st3.st((List<com.byazt.ft.dm>) null);
            return st3;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONArray optJSONArray2 = optJSONArray.optJSONArray(i);
            if (optJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                if (TextUtils.equals(optString, "tag-group")) {
                    length = st3.m().eb().tf();
                } else {
                    length = optJSONArray2.length();
                }
                for (int i2 = 0; i2 < length; i2++) {
                    com.byazt.ft.dm st4 = st(optJSONArray2.optJSONObject(i2), st3);
                    if (com.byazt.xf.k.st() && "skip-with-time".equals(st3.m().getType()) && !"transparent".equals(st3.p()) && !TextUtils.isEmpty(st3.p())) {
                        st4.l(st3.p());
                    }
                    arrayList.add(st4);
                    arrayList3.add(st4);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            st3.st(arrayList);
        }
        if (arrayList2.size() > 0) {
            st3.ix(arrayList2);
        }
        return st3;
    }

    public com.byazt.ft.dm st(JSONObject jSONObject) {
        String st2;
        JSONObject jSONObject2;
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("id");
        JSONObject optJSONObject = jSONObject.optJSONObject("values");
        lg.st(optString, optJSONObject);
        JSONObject st3 = lg.st(optString, lg.st(jSONObject.optJSONArray("sceneValues")), optJSONObject);
        com.byazt.ft.dm dmVar = new com.byazt.ft.dm();
        if (TextUtils.isEmpty(optString2)) {
            dmVar.ix(String.valueOf(dmVar.hashCode()));
        } else {
            dmVar.ix(optString2);
        }
        if (optJSONObject != null) {
            ix(dmVar);
            dmVar.l((float) optJSONObject.optDouble("x"));
            dmVar.k((float) optJSONObject.optDouble("y"));
            dmVar.eb((float) optJSONObject.optDouble("width"));
            dmVar.re((float) optJSONObject.optDouble("height"));
            dmVar.mi(optJSONObject.optInt("remainWidth"));
            com.byazt.ft.eb ebVar = new com.byazt.ft.eb();
            ebVar.st(optString);
            ebVar.ix(optJSONObject.optString("data"));
            ebVar.l(optJSONObject.optString("filterData"));
            ebVar.k(optJSONObject.optString("dataExtraInfo"));
            com.byazt.ft.re st4 = com.byazt.ft.re.st(optJSONObject);
            ebVar.st(st4);
            com.byazt.ft.re st5 = com.byazt.ft.re.st(st3);
            if (st5 == null) {
                ebVar.ix(st4);
            } else {
                ebVar.ix(st5);
            }
            st(st4);
            st(st5);
            if (TextUtils.equals(optString, "video-image-budget") && (jSONObject2 = this.ix) != null) {
                st(ebVar, jSONObject2.optInt("image_mode"));
            }
            String type = ebVar.getType();
            com.byazt.ft.re eb = ebVar.eb();
            if (mi.containsKey(type) && !eb.an()) {
                eb.g(mi.get(type));
            }
            if (eb.an()) {
                st2 = ebVar.ix();
            } else {
                st2 = st(ebVar.ix());
            }
            if (com.byazt.xf.k.st()) {
                if (TextUtils.equals(type, "star") || TextUtils.equals(type, "text_star")) {
                    st2 = st("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(type, "score-count") || TextUtils.equals(type, "score-count-type-1") || TextUtils.equals(type, "score-count-type-2")) {
                    st2 = st("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(type) && st4.mj()) {
                    st2 = st("image.0.url");
                }
            }
            if (!TextUtils.isEmpty(st()) && (TextUtils.equals("logo-union", optString) || TextUtils.equals("logo", optString))) {
                ebVar.ix(st2 + "adx:" + st());
            } else {
                ebVar.ix(st2);
            }
            ebVar.l(st(ebVar.l()));
            dmVar.st(ebVar);
        }
        return dmVar;
    }

    private void st(com.byazt.ft.eb ebVar, int i) {
        int lastIndexOf;
        if (i != 5 && i != 15 && i != 50 && i != 154) {
            ebVar.st("image");
            String st2 = lg.st("image");
            com.byazt.ft.re eb = ebVar.eb();
            eb.g(st2);
            ebVar.mi().g(st2);
            String st3 = lg.st("image", "clickArea");
            if (!TextUtils.isEmpty(st3)) {
                eb.ek(st3);
                ebVar.mi().ek(st3);
            }
            JSONObject fi = eb.fi();
            if (fi != null) {
                eb.p(fi.optString("imageLottieTosPath"));
                eb.sl(fi.optBoolean("animationsLoop"));
                eb.dw(fi.optInt("lottieAppNameMaxLength"));
                eb.qj(fi.optInt("lottieAdDescMaxLength"));
                eb.gi(fi.optInt("lottieAdTitleMaxLength"));
            }
            ebVar.ix(st2);
            if (st2 != null && (lastIndexOf = st2.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)) > 0) {
                String substring = st2.substring(0, lastIndexOf);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", st(substring + ".width"));
                    jSONObject.put("height", st(substring + ".height"));
                } catch (JSONException e) {
                    ax.st(e);
                }
                ebVar.k(jSONObject.toString());
            }
            eb.gv();
            return;
        }
        ebVar.st("video");
        String st4 = lg.st("video");
        ebVar.eb().g(st4);
        String st5 = lg.st("video", "clickArea");
        if (!TextUtils.isEmpty(st5)) {
            ebVar.eb().ek(st5);
            ebVar.mi().ek(st5);
        }
        ebVar.mi().g(st4);
        ebVar.ix(st4);
        ebVar.eb().xb();
    }

    private String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.l.ix(str2)) {
                String valueOf = String.valueOf(this.l.st(str2));
                if (!TextUtils.isEmpty(valueOf)) {
                    return valueOf;
                }
            }
        }
        return "";
    }

    private String st() {
        com.byazt.ft.l lVar = this.l;
        if (lVar == null) {
            return "";
        }
        return String.valueOf(lVar.st("adx_name"));
    }

    private void st(com.byazt.ft.re reVar) {
        if (reVar == null) {
            return;
        }
        String z = reVar.z();
        if (com.byazt.xf.k.st()) {
            String k = com.byazt.qh.dm.k(com.byazt.xf.k.getContext());
            if ("zh".equals(k)) {
                k = "cn";
            }
            if (!TextUtils.isEmpty(k) && reVar.re() != null) {
                String optString = reVar.re().optString(k);
                if (!TextUtils.isEmpty(optString)) {
                    z = optString;
                }
            }
        }
        if (TextUtils.isEmpty(z)) {
            return;
        }
        int indexOf = z.indexOf("{{");
        int indexOf2 = z.indexOf("}}");
        if (indexOf >= 0 && indexOf2 >= 0 && indexOf2 >= indexOf) {
            String st2 = st(z.substring(indexOf + 2, indexOf2));
            StringBuilder sb = new StringBuilder(z.substring(0, indexOf));
            if (!TextUtils.isEmpty(st2)) {
                sb.append(st2);
            }
            sb.append(z.substring(indexOf2 + 2));
            reVar.sl(sb.toString());
            return;
        }
        reVar.sl(z);
    }
}
