package com.igexin.push.core.b;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.igexin.push.extension.mod.BaseActionBean;
import com.igexin.sdk.message.GTPopupMessage;
import com.opos.mobad.activity.VideoActivity;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class m extends BaseActionBean implements Serializable {
    private static boolean k = true;
    private static int l;
    private static int m;

    /* renamed from: a, reason: collision with root package name */
    public b f6104a;
    public b b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public GTPopupMessage j;

    public enum a {
        closePopup,
        intent,
        url
    }

    public static class b implements Serializable {
        private String A;
        private String B;
        private String C;
        private String D;
        private String E;
        private float F;
        private float G;

        /* renamed from: a, reason: collision with root package name */
        public String f6106a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public ArrayList<b> g;
        public String h;
        public boolean i;
        public String j;
        public String k;
        public int l;
        public int m;
        public int n;
        public GTPopupMessage o;
        public String p;
        float q = 0.0f;
        private String r;
        private String s;
        private String t;
        private String u;
        private String v;
        private String w;
        private String x;
        private String y;
        private String z;

        public b(JSONObject jSONObject, String str, String str2, float f, float f2) {
            String str3;
            JSONObject optJSONObject;
            if (jSONObject == null) {
                return;
            }
            this.F = f;
            this.G = f2;
            this.f6106a = jSONObject.optString("type");
            JSONObject optJSONObject2 = jSONObject.optJSONObject(TtmlNode.TAG_LAYOUT);
            if (optJSONObject2 != null) {
                this.b = optJSONObject2.optString("align");
                this.r = optJSONObject2.optString("width", null);
                this.s = optJSONObject2.optString("height", null);
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("margin");
                if (optJSONObject3 != null) {
                    this.u = optJSONObject3.optString(Constant.MAP_KEY_TOP, null);
                    this.v = optJSONObject3.optString("bottom", null);
                    this.w = optJSONObject3.optString("right", null);
                    this.x = optJSONObject3.optString(TtmlNode.LEFT, null);
                }
                JSONObject optJSONObject4 = optJSONObject2.optJSONObject("padding");
                if (optJSONObject4 != null) {
                    this.y = optJSONObject4.optString(Constant.MAP_KEY_TOP, null);
                    this.z = optJSONObject4.optString("bottom", null);
                    this.A = optJSONObject4.optString("right", null);
                    this.B = optJSONObject4.optString(TtmlNode.LEFT, null);
                }
                this.t = optJSONObject2.optString("maxHeight");
            }
            JSONObject optJSONObject5 = jSONObject.optJSONObject("properties");
            if (optJSONObject5 != null) {
                this.d = optJSONObject5.optString("name", "");
                this.e = optJSONObject5.optString("elementType");
                this.f = optJSONObject5.optString("elementId", "");
                this.h = optJSONObject5.optString("image");
                this.C = optJSONObject5.optString("cornerRadius", null);
                this.k = optJSONObject5.optString("text");
                this.D = optJSONObject5.optString("font", null);
                this.c = optJSONObject5.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, null);
                this.i = TtmlNode.BOLD.equals(optJSONObject5.optString(TtmlNode.ATTR_TTS_FONT_WEIGHT));
                JSONObject optJSONObject6 = optJSONObject5.optJSONObject("color");
                if (optJSONObject6 != null) {
                    str3 = "";
                    this.l = Color.argb((int) (optJSONObject6.optDouble("a") * 255.0d), (int) optJSONObject6.optDouble(com.kuaishou.weapon.p0.t.k), (int) optJSONObject6.optDouble("g"), (int) optJSONObject6.optDouble("b"));
                } else {
                    str3 = "";
                }
                JSONObject optJSONObject7 = optJSONObject5.optJSONObject(TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
                if (optJSONObject7 != null) {
                    this.m = Color.argb((int) (optJSONObject7.optDouble("a") * 255.0d), (int) optJSONObject7.optDouble(com.kuaishou.weapon.p0.t.k), (int) optJSONObject7.optDouble("g"), (int) optJSONObject7.optDouble("b"));
                }
                this.E = optJSONObject5.optString("borderWidth", null);
                JSONObject optJSONObject8 = optJSONObject5.optJSONObject("borderColor");
                if (optJSONObject8 != null) {
                    this.n = Color.argb((int) (optJSONObject8.optDouble("a") * 255.0d), (int) optJSONObject8.optDouble(com.kuaishou.weapon.p0.t.k), (int) optJSONObject8.optDouble("g"), (int) optJSONObject8.optDouble("b"));
                }
                this.j = optJSONObject5.optString("backgroundImage");
            } else {
                str3 = "";
            }
            JSONObject optJSONObject9 = jSONObject.optJSONObject("action");
            if (optJSONObject9 != null && (optJSONObject = optJSONObject9.optJSONObject("ANDROID")) != null) {
                GTPopupMessage gTPopupMessage = new GTPopupMessage();
                gTPopupMessage.setElementType(this.e);
                GTPopupMessage.GtAction gtAction = new GTPopupMessage.GtAction(optJSONObject.optString(VideoActivity.EXTRA_KEY_ACTION_TYPE), optJSONObject.optString(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK), optJSONObject.optString("url"), optJSONObject.optBoolean("closePopup", false));
                String str4 = this.f;
                StringBuilder sb = new StringBuilder();
                sb.append(this.d);
                sb.append(TextUtils.isEmpty(this.k) ? str3 : "-" + this.k);
                GTPopupMessage.EventProperties eventProperties = new GTPopupMessage.EventProperties(str, str2, str4, sb.toString());
                gTPopupMessage.setAction(gtAction);
                gTPopupMessage.setEventProperties(eventProperties);
                this.o = gTPopupMessage;
                this.p = optJSONObject.optString("clickActionId", str3);
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("subviews");
            if (optJSONArray != null) {
                this.g = new ArrayList<>();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    this.g.add(new b(optJSONArray.optJSONObject(i), str, str2, f, f2));
                }
            }
        }

        private static float a(String str) {
            if (str == null || !str.contains("px")) {
                return 0.0f;
            }
            return (float) (com.igexin.push.core.e.l.getResources().getDisplayMetrics().scaledDensity * Double.parseDouble(str.substring(0, str.length() - 2)));
        }

        public final int b() {
            return a(this.s, this.F, this.G);
        }

        public final int c() {
            return ((Integer) a(this.u, 0, this.F, this.G)).intValue();
        }

        public final int d() {
            return ((Integer) a(this.v, 0, this.F, this.G)).intValue();
        }

        public final int e() {
            return ((Integer) a(this.w, 0, this.F, this.G)).intValue();
        }

        public final int f() {
            return ((Integer) a(this.x, 0, this.F, this.G)).intValue();
        }

        public final int g() {
            return ((Integer) a(this.y, 0, this.F, this.G)).intValue();
        }

        public final int h() {
            return ((Integer) a(this.z, 0, this.F, this.G)).intValue();
        }

        public final int i() {
            return ((Integer) a(this.A, 0, this.F, this.G)).intValue();
        }

        public final int j() {
            return ((Integer) a(this.B, 0, this.F, this.G)).intValue();
        }

        public final int k() {
            return ((Integer) a(this.C, 0, this.F, this.G)).intValue();
        }

        public final float l() {
            return ((Float) a(this.D, Float.valueOf(0.0f), this.F, this.G)).floatValue();
        }

        public final int m() {
            return ((Integer) a(this.E, 0, this.F, this.G)).intValue();
        }

        public final int n() {
            return ((Integer) a(this.t, 0, this.F, this.G)).intValue();
        }

        public final int a() {
            return a(this.r, this.F, this.G);
        }

        private static int a(String str, float f, float f2) {
            if (str == null || !str.contains("px")) {
                return -2;
            }
            return (int) (((m.k ? Math.min(m.m / f2, m.l / f) : Math.min(m.m / f, m.l / f2)) * Double.parseDouble(str.substring(0, str.length() - 2))) + 0.5d);
        }

        private Object a(String str, Object obj) {
            if (this.q == 0.0f) {
                this.q = com.igexin.push.core.e.l.getResources().getDisplayMetrics().density;
            }
            if (str == null || !str.contains("px")) {
                return obj;
            }
            double parseDouble = Double.parseDouble(str.substring(0, str.length() - 2));
            return obj instanceof Float ? Double.valueOf(parseDouble * this.q) : obj instanceof Integer ? Integer.valueOf((int) ((parseDouble * this.q) + 0.5d)) : Integer.valueOf((int) ((parseDouble * this.q) + 0.5d));
        }

        private static Object a(String str, Object obj, float f, float f2) {
            float f3;
            int i;
            if (str == null || !str.contains("px")) {
                return obj;
            }
            if (m.k) {
                f3 = m.m / f2;
                i = m.l;
            } else {
                f3 = m.l / f2;
                i = m.m;
            }
            float min = Math.min(f3, i / f);
            float parseFloat = Float.parseFloat(str.substring(0, str.length() - 2));
            if (obj instanceof Float) {
                return Float.valueOf(parseFloat * min);
            }
            boolean z = obj instanceof Integer;
            return Integer.valueOf((int) ((parseFloat * min) + 0.5f));
        }
    }

    public static void a(Context context) {
        int i;
        int i2 = context.getResources().getConfiguration().orientation;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int min = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (i2 == 1) {
            k = true;
            l = min;
            i = displayMetrics.heightPixels;
        } else {
            k = false;
            l = min;
            i = displayMetrics.widthPixels;
        }
        m = i;
    }

    private String d() {
        return this.g;
    }

    private String e() {
        return this.i;
    }

    private GTPopupMessage f() {
        return this.j;
    }

    private b g() {
        return this.b;
    }

    private b h() {
        return this.f6104a;
    }

    private String i() {
        return this.e;
    }

    private String j() {
        return this.h;
    }

    private String k() {
        return this.f;
    }

    private void a(String str) {
        this.e = str;
    }

    private void b(String str) {
        this.f = str;
    }

    private void c(String str) {
        this.g = str;
    }

    private void d(String str) {
        this.h = str;
    }

    private void a(JSONObject jSONObject) {
        float f;
        float f2;
        JSONObject optJSONObject = jSONObject.optJSONObject("statisticsInfo");
        if (optJSONObject != null) {
            this.c = optJSONObject.optString("planName", "");
            this.d = optJSONObject.optString("nodeName", "");
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("properties");
        if (optJSONObject2 != null) {
            String optString = optJSONObject2.optString("baseWidth");
            String optString2 = optJSONObject2.optString("baseHeight");
            f = Float.parseFloat(optString.substring(0, optString.length() - 2));
            f2 = Float.parseFloat(optString2.substring(0, optString2.length() - 2));
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        this.i = jSONObject.optString("showActionId", "");
        float f3 = f;
        float f4 = f2;
        this.f6104a = new b(jSONObject.optJSONObject("mask"), this.c, this.d, f3, f4);
        this.b = new b(jSONObject.optJSONObject("template"), this.c, this.d, f3, f4);
        GTPopupMessage.EventProperties eventProperties = new GTPopupMessage.EventProperties(this.c, this.d, "", "");
        GTPopupMessage gTPopupMessage = new GTPopupMessage();
        gTPopupMessage.setEventProperties(eventProperties);
        this.j = gTPopupMessage;
    }
}
