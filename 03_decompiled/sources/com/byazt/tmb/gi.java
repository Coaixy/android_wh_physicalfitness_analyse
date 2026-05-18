package com.byazt.tmb;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gi {
    public String eb;
    public uj ix;
    public int k;
    public st l;
    public String re;
    public boolean st;

    @com.byazt.od.st(st = {0, 1, 167, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME})
    public static class st extends t {
        public C0282st ix;
        public C0282st l;

        @com.byazt.od.st(st = {0, 1, 167, 2339})
        /* renamed from: com.byazt.tmb.gi$st$st, reason: collision with other inner class name */
        public static class C0282st {
            public int ix;
            public String st;

            public C0282st(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.st = jSONObject.optString("entry");
                this.ix = jSONObject.optInt("displayAreaAndroid");
            }

            public boolean st() {
                return !TextUtils.isEmpty(this.st);
            }
        }

        public st(JSONObject jSONObject, int i) {
            if (jSONObject == null) {
                return;
            }
            this.ix = new C0282st(jSONObject.optJSONObject("vertical"));
            this.l = new C0282st(jSONObject.optJSONObject("horizontal"));
            this.st = i;
        }

        @Override // com.byazt.tmb.t
        public String eb() {
            return "";
        }

        @Override // com.byazt.tmb.t
        public int k() {
            C0282st c0282st = this.ix;
            if (c0282st != null) {
                return c0282st.ix;
            }
            C0282st c0282st2 = this.l;
            if (c0282st2 != null) {
                return c0282st2.ix;
            }
            return 0;
        }

        @Override // com.byazt.tmb.t
        public int l() {
            return 0;
        }

        public boolean re() {
            C0282st c0282st = this.l;
            if (c0282st != null && c0282st.st()) {
                return true;
            }
            C0282st c0282st2 = this.ix;
            return c0282st2 != null && c0282st2.st();
        }

        public String st(boolean z) {
            C0282st c0282st;
            if (z && (c0282st = this.ix) != null && c0282st.st()) {
                return this.ix.st;
            }
            C0282st c0282st2 = this.l;
            if (c0282st2 != null && c0282st2.st()) {
                return this.l.st;
            }
            C0282st c0282st3 = this.ix;
            return (c0282st3 == null || !c0282st3.st()) ? "" : this.ix.st;
        }
    }

    public gi(JSONObject jSONObject) {
        this.st = false;
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optBoolean("use_interact_webview", false);
        JSONObject optJSONObject = jSONObject.optJSONObject("easy_playable_client");
        if (optJSONObject != null) {
            this.ix = new uj(optJSONObject.optJSONObject("components"), 1);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("easy_playable");
        if (optJSONObject2 != null) {
            this.l = new st(optJSONObject2.optJSONObject("components"), 2);
        }
        this.k = jSONObject.optInt("style_category");
        this.eb = jSONObject.optString("exp_id");
        this.re = jSONObject.optString("group_id");
    }

    public static uj dm(zw zwVar) {
        gi un;
        if (zwVar == null || (un = zwVar.un()) == null) {
            return null;
        }
        return un.ix;
    }

    public static String eb(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.un().eb;
    }

    public static boolean ix(zw zwVar) {
        gi un;
        uj ujVar;
        return (zwVar == null || (un = zwVar.un()) == null || (ujVar = un.ix) == null || !ujVar.sl()) ? false : true;
    }

    public static int k(zw zwVar) {
        if (zwVar == null) {
            return 0;
        }
        return zwVar.un().k;
    }

    public static boolean l(zw zwVar) {
        gi un;
        st stVar;
        return (zwVar == null || (un = zwVar.un()) == null || !un.st || (stVar = un.l) == null || !stVar.re()) ? false : true;
    }

    public static st mi(zw zwVar) {
        gi un;
        if (zwVar == null || (un = zwVar.un()) == null) {
            return null;
        }
        return un.l;
    }

    public static String re(zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        return zwVar.un().re;
    }

    public static boolean st(zw zwVar) {
        return ix(zwVar) || l(zwVar);
    }

    public static boolean st() {
        int i = com.byazt.hv.z.k;
        return (i >= 6322 && i < 6400) || i >= 6406;
    }
}
