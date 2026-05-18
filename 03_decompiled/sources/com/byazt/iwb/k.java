package com.byazt.iwb;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.autonavi.ae.svg.SVGParser;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.byazt.iwb.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Interpolator ix(String str) {
        char c;
        switch (str.hashCode()) {
            case -1965072618:
                if (str.equals("ease_in")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        return c != 0 ? c != 1 ? c != 2 ? new LinearInterpolator() : new DecelerateInterpolator() : new AccelerateDecelerateInterpolator() : new AccelerateInterpolator();
    }

    public static float[] l(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray st = com.byazt.brl.ix.st(str, (JSONArray) null);
        if (st != null && st.length() == 2) {
            fArr[0] = (float) st.optDouble(0);
            fArr[1] = (float) st.optDouble(1);
        }
        return fArr;
    }

    public static int st(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return Integer.MIN_VALUE;
        }
        return i - 1;
    }

    public static List<l> st(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(st(optJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static l.st ix(String str, JSONObject jSONObject) {
        JSONArray st;
        if (TextUtils.isEmpty(str) || (st = com.byazt.brl.ix.st(str, (JSONArray) null)) == null || st.length() != 2) {
            return null;
        }
        l.st stVar = new l.st();
        stVar.st = com.byazt.zt.ix.st(st.optString(0), jSONObject);
        stVar.ix = com.byazt.zt.ix.st(st.optString(1), jSONObject);
        return stVar;
    }

    public static l st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        l lVar = new l();
        lVar.ix(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("delay"), jSONObject2), 0L));
        lVar.l(com.byazt.zt.ix.st(jSONObject.optString("name"), jSONObject2));
        lVar.ix(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("playState"), jSONObject2), 1));
        lVar.st(Math.max(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("duration"), jSONObject2), 0L), 0L));
        lVar.st(com.byazt.brl.l.st(com.byazt.zt.ix.st(jSONObject.optString("playCount"), jSONObject2), 1));
        lVar.st(com.byazt.zt.ix.st(jSONObject.optString("playDirection"), jSONObject2));
        lVar.st(ix(jSONObject.optString("transformOrigin"), jSONObject2));
        lVar.ix(com.byazt.zt.ix.st(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        lVar.st(jSONObject.optJSONObject("effect"));
        lVar.st(st(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return lVar;
    }

    public static Map<String, TreeMap<Float, String>> st(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                float optDouble = (float) optJSONObject.optDouble("offset");
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    TreeMap treeMap = (TreeMap) hashMap.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (hashMap.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(optDouble), com.byazt.zt.ix.st(optJSONObject.optString(next), jSONObject));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(optDouble), com.byazt.zt.ix.st(optJSONObject.optString(next), jSONObject));
                            hashMap.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public static int st(String str) {
        int hashCode = str.hashCode();
        if (hashCode == -1408024454) {
            return str.equals(SVGParser.XML_STYLESHEET_ATTR_ALTERNATE) ? 2 : 1;
        }
        if (hashCode != -1039745817) {
            return 1;
        }
        str.equals(PrerollVideoResponse.NORMAL);
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0035, code lost:
    
        if (r6.equals(com.huawei.hms.ads.jsb.constant.Constant.MAP_KEY_TOP) == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int st(java.lang.String r6, int r7) {
        /*
            r0 = 1
            r1 = 0
            r2 = 2
            int r3 = r7 / 2
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto Lc
            return r3
        Lc:
            r6.hashCode()
            r4 = -1
            int r5 = r6.hashCode()
            switch(r5) {
                case -1383228885: goto L43;
                case -1364013995: goto L38;
                case 115029: goto L2f;
                case 3317767: goto L24;
                case 108511772: goto L19;
                default: goto L17;
            }
        L17:
            r2 = r4
            goto L4d
        L19:
            java.lang.String r2 = "right"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L22
            goto L17
        L22:
            r2 = 4
            goto L4d
        L24:
            java.lang.String r2 = "left"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L2d
            goto L17
        L2d:
            r2 = 3
            goto L4d
        L2f:
            java.lang.String r5 = "top"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L4d
            goto L17
        L38:
            java.lang.String r2 = "center"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L41
            goto L17
        L41:
            r2 = r0
            goto L4d
        L43:
            java.lang.String r2 = "bottom"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L4c
            goto L17
        L4c:
            r2 = r1
        L4d:
            switch(r2) {
                case 0: goto L75;
                case 1: goto L74;
                case 2: goto L73;
                case 3: goto L73;
                case 4: goto L75;
                default: goto L50;
            }
        L50:
            java.lang.String r2 = "%"
            boolean r2 = r6.endsWith(r2)
            if (r2 == 0) goto L6d
            int r2 = r6.length()     // Catch: java.lang.NumberFormatException -> L6c
            int r2 = r2 - r0
            java.lang.String r6 = r6.substring(r1, r2)     // Catch: java.lang.NumberFormatException -> L6c
            float r6 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.NumberFormatException -> L6c
            float r7 = (float) r7
            float r7 = r7 * r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r6
            int r6 = (int) r7
            return r6
        L6c:
            return r3
        L6d:
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L72
            return r6
        L72:
            return r3
        L73:
            return r1
        L74:
            return r3
        L75:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iwb.k.st(java.lang.String, int):int");
    }
}
