package com.byazt.pvb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public long eb;
    public float ix;
    public long k;
    public List<C0252st> l;
    public String re;
    public String st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, 230})
    /* renamed from: com.byazt.pvb.st$st, reason: collision with other inner class name */
    public static class C0252st {
        public float[] dm;
        public String eb;
        public float ix;
        public long k;
        public String l;
        public String lg;
        public String m;
        public float mi;
        public float re;
        public long st;

        public String dm() {
            return this.lg;
        }

        public float eb() {
            return this.re;
        }

        public String getType() {
            return this.eb;
        }

        public float ix() {
            return this.ix;
        }

        public long k() {
            return this.k;
        }

        public String l() {
            return this.l;
        }

        public String lg() {
            return this.m;
        }

        public float[] mi() {
            return this.dm;
        }

        public float re() {
            return this.mi;
        }

        public long st() {
            return this.st;
        }

        public void ix(long j) {
            this.k = j;
        }

        public void k(String str) {
            this.lg = str;
        }

        public void l(float f) {
            this.mi = f;
        }

        public void st(long j) {
            this.st = j;
        }

        public void ix(String str) {
            this.eb = str;
        }

        public void l(String str) {
            this.m = str;
        }

        public void st(float f) {
            this.ix = f;
        }

        public void ix(float f) {
            this.re = f;
        }

        public void st(String str) {
            this.l = str;
        }

        public void st(float[] fArr) {
            this.dm = fArr;
        }

        public static C0252st st(JSONObject jSONObject, com.byazt.lr.l lVar) {
            if (jSONObject == null) {
                return null;
            }
            C0252st c0252st = new C0252st();
            c0252st.st(jSONObject.optLong("duration"));
            String optString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", optString)) {
                c0252st.st(-1.0f);
            } else {
                try {
                    c0252st.st(Float.parseFloat(optString));
                } catch (NumberFormatException unused) {
                    c0252st.st(0.0f);
                }
            }
            c0252st.st(jSONObject.optString("loopMode"));
            c0252st.ix(jSONObject.optString("type"));
            if (TextUtils.equals(c0252st.getType(), "ripple")) {
                c0252st.l(jSONObject.optString("rippleColor"));
            }
            View lg = lVar.lg();
            Context context = lg != null ? lg.getContext() : null;
            if (TextUtils.equals(c0252st.getType(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                String st = com.byazt.zt.ix.st(jSONObject.optString("valueTo"), lVar.m());
                int st2 = com.byazt.brl.st.st(jSONObject.optString("valueFrom"));
                int st3 = com.byazt.brl.st.st(st);
                c0252st.ix(st2);
                c0252st.l(st3);
            } else if ((TextUtils.equals(c0252st.getType(), "translateX") || TextUtils.equals(c0252st.getType(), "translateY")) && context != null) {
                try {
                    float st4 = com.byazt.brl.dm.st(context, (float) jSONObject.optDouble("valueFrom"));
                    float st5 = com.byazt.brl.dm.st(context, (float) jSONObject.optDouble("valueTo"));
                    c0252st.ix(st4);
                    c0252st.l(st5);
                } catch (Exception unused2) {
                    com.byazt.hd.ax.k("animation", "animation ");
                }
            } else {
                c0252st.ix((float) jSONObject.optDouble("valueFrom"));
                c0252st.l((float) jSONObject.optDouble("valueTo"));
            }
            c0252st.k(jSONObject.optString("interpolator"));
            c0252st.ix(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("startDelay"), lVar.m()), 0L));
            JSONArray optJSONArray = jSONObject.optJSONArray("values");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                float[] fArr = new float[optJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(c0252st.getType(), "translateX") || TextUtils.equals(c0252st.getType(), "translateY")) && context != null) {
                    while (i < optJSONArray.length()) {
                        fArr[i] = com.byazt.brl.dm.st(context, (float) st.st(optJSONArray.optString(i), lVar.m()));
                        i++;
                    }
                } else {
                    while (i < optJSONArray.length()) {
                        fArr[i] = (float) st.st(optJSONArray.optString(i), lVar.m());
                        i++;
                    }
                }
                c0252st.st(fArr);
            }
            return c0252st;
        }
    }

    public long eb() {
        return this.eb;
    }

    public float ix() {
        return this.ix;
    }

    public long k() {
        return this.k;
    }

    public List<C0252st> l() {
        return this.l;
    }

    public String re() {
        return this.re;
    }

    public String st() {
        return this.st;
    }

    public void ix(long j) {
        this.eb = j;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(String str) {
        this.re = str;
    }

    public void st(float f) {
        this.ix = f;
    }

    public void st(List<C0252st> list) {
        this.l = list;
    }

    public void st(long j) {
        this.k = j;
    }

    public static st st(String str, com.byazt.lr.l lVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st(new JSONObject(str), lVar);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    public static st st(JSONObject jSONObject, com.byazt.lr.l lVar) {
        return st(jSONObject, null, lVar);
    }

    public static st st(JSONObject jSONObject, JSONObject jSONObject2, com.byazt.lr.l lVar) {
        if (jSONObject == null) {
            return null;
        }
        st stVar = new st();
        stVar.st(jSONObject.optString("ordering"));
        String optString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", optString)) {
            stVar.st(-1.0f);
        } else {
            try {
                stVar.st(Float.parseFloat(optString));
            } catch (NumberFormatException unused) {
                stVar.st(0.0f);
            }
        }
        stVar.st(jSONObject.optLong("duration", 0L));
        stVar.ix(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("startDelay"), lVar.m()), 0L));
        stVar.ix(jSONObject.optString("loopMode"));
        JSONArray optJSONArray = jSONObject.optJSONArray("animators");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.byazt.brl.ix.st(jSONObject2, optJSONObject);
                }
                arrayList.add(C0252st.st(optJSONObject, lVar));
            }
            stVar.st(arrayList);
        }
        return stVar;
    }

    public static double st(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.byazt.brl.l.st(com.byazt.zt.ix.st((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
