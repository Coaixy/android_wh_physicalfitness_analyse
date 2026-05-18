package com.byazt.pvb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.ai;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public float dm;
    public String eb;
    public JSONObject ix;
    public JSONObject k;
    public String l;
    public float lg;
    public boolean mi;
    public JSONObject re;
    public JSONObject st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, ai.s})
    public static class st {
        public String dm;
        public LinkedList<st> eb;
        public String ix;
        public JSONObject k;
        public JSONObject l;
        public boolean lg;
        public boolean m;
        public String mi;
        public st re;
        public String st;

        public List<st> eb() {
            return this.eb;
        }

        public JSONObject re() {
            return this.k;
        }

        public String toString() {
            return "UGNode{id='" + this.st + "', name='" + this.ix + "'}";
        }

        public JSONObject k() {
            return this.l;
        }

        public String ix() {
            return this.mi;
        }

        public String l() {
            return this.ix;
        }

        public void ix(boolean z) {
            this.m = z;
        }

        public String st() {
            return this.st;
        }

        public void ix(st stVar) {
            if (this.eb == null) {
                this.eb = new LinkedList<>();
            }
            this.eb.addLast(stVar);
        }

        public void st(String str) {
            this.ix = str;
        }

        public void st(boolean z) {
            this.lg = z;
        }

        public void st(st stVar) {
            if (this.eb == null) {
                this.eb = new LinkedList<>();
            }
            this.eb.add(stVar);
        }

        public void st(int i, st stVar) {
            if (this.eb == null) {
                this.eb = new LinkedList<>();
            }
            this.eb.add(i, stVar);
        }
    }

    public lg(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    private st eb() {
        if (!k()) {
            return st(this.st, (st) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            float f = this.dm;
            if (f > 0.0f) {
                jSONObject.put("width", f);
            }
            float f2 = this.lg;
            if (f2 > 0.0f) {
                jSONObject.put("height", f2);
            }
            JSONObject jSONObject2 = this.k;
            if (jSONObject2 != null) {
                String optString = jSONObject2.optString("xSize");
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject3 = new JSONObject(optString);
                    if (jSONObject3.optInt("width") > 0) {
                        jSONObject.put("width", jSONObject3.optInt("width"));
                    }
                    if (jSONObject3.optInt("height") > 0) {
                        jSONObject.put("height", jSONObject3.optInt("height"));
                    }
                }
            }
        } catch (JSONException unused) {
        }
        st stVar = new st();
        stVar.ix = "View";
        stVar.st = "virtualNode";
        stVar.l = jSONObject;
        stVar.re = null;
        stVar.mi = this.l;
        stVar.dm = this.eb;
        stVar.st(st(this.st, stVar));
        return stVar;
    }

    public String ix() {
        return this.l;
    }

    public boolean k() {
        return this.mi;
    }

    public List<st> l() {
        if (this.ix == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = this.ix.keys();
        while (keys.hasNext()) {
            st st2 = st(this.ix.optJSONObject(keys.next()), (st) null);
            if (st2 != null) {
                arrayList.add(st2);
            }
        }
        return arrayList;
    }

    public st st() {
        return eb();
    }

    public lg(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.st = jSONObject.optJSONObject(TtmlNode.TAG_BODY);
            } else {
                this.st = jSONObject.optJSONObject("main_template");
            }
            this.ix = jSONObject.optJSONObject("sub_templates");
            JSONObject optJSONObject = jSONObject.has("meta") ? jSONObject.optJSONObject("meta") : jSONObject.optJSONObject("template_info");
            if (optJSONObject != null) {
                if (jSONObject.has(TtmlNode.TAG_BODY)) {
                    this.mi = true;
                    String optString = optJSONObject.optString("version");
                    this.l = optString;
                    if (TextUtils.isEmpty(optString)) {
                        this.l = SocializeConstants.PROTOCOL_VERSON;
                    }
                } else {
                    this.l = optJSONObject.optString("sdk_version");
                }
                if (optJSONObject.has("adType")) {
                    this.eb = optJSONObject.optString("adType");
                }
            } else if (jSONObject.has(TtmlNode.TAG_BODY)) {
                this.l = SocializeConstants.PROTOCOL_VERSON;
                this.mi = true;
            }
            this.k = jSONObject2;
            this.re = jSONObject3;
        }
    }

    public static boolean k(st stVar) {
        return (stVar == null || stVar.l == null) ? false : true;
    }

    public boolean ix(st stVar) {
        JSONObject k;
        if (stVar == null || (k = stVar.k()) == null) {
            return false;
        }
        return TextUtils.equals(k.optString("height"), "match_parent");
    }

    public void st(float f, float f2) {
        this.dm = f;
        this.lg = f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.pvb.lg.st st(org.json.JSONObject r12, com.byazt.pvb.lg.st r13) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pvb.lg.st(org.json.JSONObject, com.byazt.pvb.lg$st):com.byazt.pvb.lg$st");
    }

    public boolean l(st stVar) {
        JSONObject k;
        if (stVar == null || (k = stVar.k()) == null) {
            return false;
        }
        return TextUtils.equals(k.optString("position"), "absolute");
    }

    public boolean st(st stVar) {
        JSONObject k;
        if (stVar == null || (k = stVar.k()) == null) {
            return false;
        }
        return TextUtils.equals(k.optString("width"), "match_parent");
    }

    private void st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.re == null || jSONObject2 == null) {
            return;
        }
        try {
            String optString = this.re.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(optString);
            JSONObject optJSONObject = jSONObject2.optJSONObject("targetProps");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = optJSONObject.opt(next);
                    if (TextUtils.equals(next, "events") && jSONObject3.has("events")) {
                        if (opt instanceof JSONArray) {
                            com.byazt.brl.ix.st(jSONObject3.optJSONArray("events"), (JSONArray) opt);
                        }
                    } else {
                        jSONObject3.put(next, opt);
                    }
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("children");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                optJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", optJSONArray);
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }
}
