package com.byazt.bgb;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.gj.dm;
import com.byazt.ya.lg;
import com.byazt.ya.re;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.umeng.analytics.pro.bm;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 10, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String eb(android.util.JsonReader r8) {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r8.beginArray()     // Catch: java.lang.Exception -> L3e
        L8:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L3e
            if (r1 == 0) goto L85
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3e
            r1.<init>()     // Catch: java.lang.Exception -> L3e
            r0.put(r1)     // Catch: java.lang.Exception -> L3e
            r8.beginObject()     // Catch: java.lang.Exception -> L3e
        L19:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L81
            java.lang.String r2 = r8.nextName()     // Catch: java.lang.Exception -> L3e
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L3e
            r4 = 3551(0xddf, float:4.976E-42)
            java.lang.String r5 = "on"
            r6 = 1
            java.lang.String r7 = "handlers"
            if (r3 == r4) goto L40
            r4 = 2069097(0x1f9269, float:2.899422E-39)
            if (r3 == r4) goto L36
            goto L48
        L36:
            boolean r2 = r2.equals(r7)     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L48
            r2 = r6
            goto L49
        L3e:
            r8 = move-exception
            goto L89
        L40:
            boolean r2 = r2.equals(r5)     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L48
            r2 = 0
            goto L49
        L48:
            r2 = -1
        L49:
            if (r2 == 0) goto L74
            if (r2 == r6) goto L51
            r8.skipValue()     // Catch: java.lang.Exception -> L3e
            goto L19
        L51:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            r2.<init>()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            r8.beginArray()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
        L59:
            boolean r3 = r8.hasNext()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            if (r3 == 0) goto L69
            java.lang.String r3 = r8.nextString()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            r2.put(r3)     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            goto L59
        L67:
            r2 = move-exception
            goto L70
        L69:
            r8.endArray()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            r1.put(r7, r2)     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L67
            goto L19
        L70:
            com.byazt.hd.ax.st(r2)     // Catch: java.lang.Exception -> L3e
            goto L19
        L74:
            java.lang.String r2 = r8.nextString()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L7c
            r1.put(r5, r2)     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L7c
            goto L19
        L7c:
            r2 = move-exception
            com.byazt.hd.ax.st(r2)     // Catch: java.lang.Exception -> L3e
            goto L19
        L81:
            r8.endObject()     // Catch: java.lang.Exception -> L3e
            goto L8
        L85:
            r8.endArray()     // Catch: java.lang.Exception -> L3e
            goto L8c
        L89:
            com.byazt.hd.ax.st(r8)
        L8c:
            int r8 = r0.length()
            if (r8 <= 0) goto L97
            java.lang.String r8 = r0.toString()
            return r8
        L97:
            java.lang.String r8 = ""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.eb(android.util.JsonReader):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void ix(android.util.JsonReader r5, com.byazt.ya.re.ix r6) {
        /*
            r5.beginObject()     // Catch: java.io.IOException -> L2b
        L3:
            boolean r0 = r5.hasNext()     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L61
            java.lang.String r0 = r5.nextName()     // Catch: java.io.IOException -> L2b
            int r1 = r0.hashCode()     // Catch: java.io.IOException -> L2b
            r2 = 3239(0xca7, float:4.539E-42)
            r3 = 1
            r4 = 2
            if (r1 == r2) goto L37
            r2 = 3276(0xccc, float:4.59E-42)
            if (r1 == r2) goto L2d
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L21
            goto L41
        L21:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L41
            r0 = r4
            goto L42
        L2b:
            r5 = move-exception
            goto L65
        L2d:
            java.lang.String r1 = "fr"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L41
            r0 = 0
            goto L42
        L37:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L41
            r0 = r3
            goto L42
        L41:
            r0 = -1
        L42:
            if (r0 == 0) goto L5a
            if (r0 == r3) goto L53
            if (r0 == r4) goto L4c
            r5.skipValue()     // Catch: java.io.IOException -> L2b
            goto L3
        L4c:
            org.json.JSONArray r0 = k(r5)     // Catch: java.io.IOException -> L2b
            r6.mi = r0     // Catch: java.io.IOException -> L2b
            goto L3
        L53:
            java.lang.String r0 = r5.nextString()     // Catch: java.io.IOException -> L2b
            r6.re = r0     // Catch: java.io.IOException -> L2b
            goto L3
        L5a:
            int r0 = r5.nextInt()     // Catch: java.io.IOException -> L2b
            r6.eb = r0     // Catch: java.io.IOException -> L2b
            goto L3
        L61:
            r5.endObject()     // Catch: java.io.IOException -> L2b
            return
        L65:
            com.byazt.hd.ax.st(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.ix(android.util.JsonReader, com.byazt.ya.re$ix):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static org.json.JSONArray k(android.util.JsonReader r8) {
        /*
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            r8.beginArray()     // Catch: java.lang.Exception -> L3e
        L8:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L3e
            if (r1 == 0) goto L6f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3e
            r1.<init>()     // Catch: java.lang.Exception -> L3e
            r0.put(r1)     // Catch: java.lang.Exception -> L3e
            r8.beginObject()     // Catch: java.lang.Exception -> L3e
        L19:
            boolean r2 = r8.hasNext()     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L6b
            java.lang.String r2 = r8.nextName()     // Catch: java.lang.Exception -> L3e
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L3e
            r4 = 3324(0xcfc, float:4.658E-42)
            r5 = 1
            java.lang.String r6 = "hd"
            java.lang.String r7 = "vid"
            if (r3 == r4) goto L40
            r4 = 116753(0x1c811, float:1.63606E-40)
            if (r3 == r4) goto L36
            goto L48
        L36:
            boolean r2 = r2.equals(r7)     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L48
            r2 = 0
            goto L49
        L3e:
            r8 = move-exception
            goto L73
        L40:
            boolean r2 = r2.equals(r6)     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L48
            r2 = r5
            goto L49
        L48:
            r2 = -1
        L49:
            if (r2 == 0) goto L5e
            if (r2 == r5) goto L51
            r8.skipValue()     // Catch: java.lang.Exception -> L3e
            goto L19
        L51:
            int r2 = r8.nextInt()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L59
            r1.put(r6, r2)     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L59
            goto L19
        L59:
            r2 = move-exception
            com.byazt.hd.ax.st(r2)     // Catch: java.lang.Exception -> L3e
            goto L19
        L5e:
            java.lang.String r2 = r8.nextString()     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L66
            r1.put(r7, r2)     // Catch: java.lang.Exception -> L3e org.json.JSONException -> L66
            goto L19
        L66:
            r2 = move-exception
            com.byazt.hd.ax.st(r2)     // Catch: java.lang.Exception -> L3e
            goto L19
        L6b:
            r8.endObject()     // Catch: java.lang.Exception -> L3e
            goto L8
        L6f:
            r8.endArray()     // Catch: java.lang.Exception -> L3e
            goto L76
        L73:
            com.byazt.hd.ax.st(r8)
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.k(android.util.JsonReader):org.json.JSONArray");
    }

    private static String[] l(JsonReader jsonReader) {
        String[] strArr = null;
        try {
            jsonReader.beginArray();
            strArr = new String[3];
            for (int i = 0; i < 3; i++) {
                if (jsonReader.hasNext()) {
                    strArr[i] = jsonReader.nextString();
                }
            }
            jsonReader.endArray();
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.byazt.ya.lg.l.st mi(android.util.JsonReader r5) {
        /*
            com.byazt.ya.lg$l$st r0 = new com.byazt.ya.lg$l$st     // Catch: java.lang.Exception -> L2a
            r0.<init>()     // Catch: java.lang.Exception -> L2a
            r5.beginObject()     // Catch: java.lang.Exception -> L2a
        L8:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L4d
            java.lang.String r1 = r5.nextName()     // Catch: java.lang.Exception -> L2a
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L2a
            r3 = 99
            r4 = 1
            if (r2 == r3) goto L2c
            r3 = 3706(0xe7a, float:5.193E-42)
            if (r2 == r3) goto L20
            goto L36
        L20:
            java.lang.String r2 = "tn"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L36
            r1 = 0
            goto L37
        L2a:
            r5 = move-exception
            goto L51
        L2c:
            java.lang.String r2 = "c"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L2a
            if (r1 == 0) goto L36
            r1 = r4
            goto L37
        L36:
            r1 = -1
        L37:
            if (r1 == 0) goto L46
            if (r1 == r4) goto L3f
            r5.skipValue()     // Catch: java.lang.Exception -> L2a
            goto L8
        L3f:
            java.lang.String r1 = r5.nextString()     // Catch: java.lang.Exception -> L2a
            r0.ix = r1     // Catch: java.lang.Exception -> L2a
            goto L8
        L46:
            int r1 = r5.nextInt()     // Catch: java.lang.Exception -> L2a
            r0.st = r1     // Catch: java.lang.Exception -> L2a
            goto L8
        L4d:
            r5.endObject()     // Catch: java.lang.Exception -> L2a
            return r0
        L51:
            com.byazt.hd.ax.st(r5)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.mi(android.util.JsonReader):com.byazt.ya.lg$l$st");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<com.byazt.ya.lg.l> re(android.util.JsonReader r9) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.re(android.util.JsonReader):java.util.List");
    }

    public static com.byazt.ya.re st(JsonReader jsonReader) throws IOException {
        float st = com.byazt.fn.lg.st();
        LongSparseArray<com.byazt.gj.dm> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<com.byazt.ni.k> sparseArray = new SparseArray<>();
        re.k kVar = new re.k();
        re.ix ixVar = new re.ix();
        re.l lVar = new re.l();
        re.st stVar = new re.st();
        com.byazt.ya.re reVar = new com.byazt.ya.re();
        jsonReader.beginObject();
        float f = 0.0f;
        float f2 = 0.0f;
        String str = null;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "assets":
                    st(jsonReader, reVar, hashMap, hashMap2);
                    continue;
                case "layers":
                    st(jsonReader, reVar, arrayList, longSparseArray);
                    continue;
                case "globalEvent":
                    st(jsonReader, lVar);
                    continue;
                case "h":
                    i2 = jsonReader.nextInt();
                    continue;
                case "v":
                    String[] split = jsonReader.nextString().split("\\.");
                    if (!com.byazt.fn.lg.st(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        reVar.st("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    } else {
                        continue;
                    }
                case "w":
                    i = jsonReader.nextInt();
                    continue;
                case "dl":
                    str = jsonReader.nextString();
                    continue;
                case "fr":
                    f2 = (float) jsonReader.nextDouble();
                    continue;
                case "gc":
                    st(jsonReader, ixVar);
                    break;
                case "ip":
                    f = (float) jsonReader.nextDouble();
                    continue;
                case "op":
                    f3 = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                case "area":
                    st(jsonReader, stVar);
                    break;
                case "chars":
                    st(jsonReader, reVar, sparseArray);
                    break;
                case "fonts":
                    st(jsonReader, hashMap3);
                    break;
                case "timer":
                    st(jsonReader, kVar);
                    break;
                case "markers":
                    st(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        reVar.st(new Rect(0, 0, (int) (i * st), (int) (i2 * st)), f, f3, f2, arrayList, longSparseArray, hashMap, hashMap2, sparseArray, hashMap3, arrayList2, kVar, str, ixVar, lVar, stVar);
        return reVar;
    }

    private static Map<String, Object> ix(JsonReader jsonReader) throws IOException {
        HashMap hashMap = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "el":
                    hashMap.put(com.kuaishou.weapon.p0.t.n, jsonReader.nextString());
                    break;
                case "lel":
                    hashMap.put("lel", k(jsonReader));
                    break;
                case "lottie_back":
                    JSONObject jSONObject = new JSONObject();
                    hashMap.put("lottie_back", jSONObject);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals(LiveConfigKey.HIGH)) {
                            try {
                                jSONObject.putOpt(LiveConfigKey.HIGH, Integer.valueOf(jsonReader.nextInt()));
                                jSONObject.putOpt(OapsKey.KEY_VERID, "lottie_back");
                            } catch (JSONException e) {
                                com.byazt.hd.ax.st(e);
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        Object remove = hashMap.remove("lottie_back");
        if (remove instanceof JSONObject) {
            Object obj = hashMap.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(remove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(remove);
                hashMap.put("lel", jSONArray);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(android.util.JsonReader r6, com.byazt.ya.re.st r7) {
        /*
            r6.beginObject()     // Catch: java.lang.Exception -> L26
        L3:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L6f
            java.lang.String r0 = r6.nextName()     // Catch: java.lang.Exception -> L26
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L26
            r2 = 104(0x68, float:1.46E-43)
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == r2) goto L3c
            switch(r1) {
                case 119: goto L32;
                case 120: goto L28;
                case 121: goto L1c;
                default: goto L1b;
            }     // Catch: java.lang.Exception -> L26
        L1b:
            goto L46
        L1c:
            java.lang.String r1 = "y"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L46
            r0 = r5
            goto L47
        L26:
            r6 = move-exception
            goto L73
        L28:
            java.lang.String r1 = "x"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L46
            r0 = 0
            goto L47
        L32:
            java.lang.String r1 = "w"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L46
            r0 = r4
            goto L47
        L3c:
            java.lang.String r1 = "h"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L46
            r0 = r3
            goto L47
        L46:
            r0 = -1
        L47:
            if (r0 == 0) goto L68
            if (r0 == r5) goto L61
            if (r0 == r4) goto L5a
            if (r0 == r3) goto L53
            r6.skipValue()     // Catch: java.lang.Exception -> L26
            goto L3
        L53:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L26
            r7.k = r0     // Catch: java.lang.Exception -> L26
            goto L3
        L5a:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L26
            r7.l = r0     // Catch: java.lang.Exception -> L26
            goto L3
        L61:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L26
            r7.ix = r0     // Catch: java.lang.Exception -> L26
            goto L3
        L68:
            java.lang.String r0 = r6.nextString()     // Catch: java.lang.Exception -> L26
            r7.st = r0     // Catch: java.lang.Exception -> L26
            goto L3
        L6f:
            r6.endObject()     // Catch: java.lang.Exception -> L26
            return
        L73:
            com.byazt.hd.ax.st(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.st(android.util.JsonReader, com.byazt.ya.re$st):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(android.util.JsonReader r8, com.byazt.ya.re.l r9) {
        /*
            r8.beginObject()     // Catch: java.lang.Exception -> L34
        L3:
            boolean r0 = r8.hasNext()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto Lab
            java.lang.String r0 = r8.nextName()     // Catch: java.lang.Exception -> L34
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L34
            r2 = -1291329255(0xffffffffb307e119, float:-3.1636862E-8)
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            r7 = -1
            if (r1 == r2) goto L4b
            r2 = 3239(0xca7, float:4.539E-42)
            if (r1 == r2) goto L41
            r2 = 107027(0x1a213, float:1.49977E-40)
            if (r1 == r2) goto L37
            r2 = 3237004(0x31648c, float:4.536009E-39)
            if (r1 == r2) goto L2a
            goto L55
        L2a:
            java.lang.String r1 = "inel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L55
            r0 = r6
            goto L56
        L34:
            r8 = move-exception
            goto Laf
        L37:
            java.lang.String r1 = "lel"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L55
            r0 = r5
            goto L56
        L41:
            java.lang.String r1 = "el"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L55
            r0 = r4
            goto L56
        L4b:
            java.lang.String r1 = "events"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto L55
            r0 = r3
            goto L56
        L55:
            r0 = r7
        L56:
            if (r0 == 0) goto L77
            if (r0 == r4) goto L70
            if (r0 == r5) goto L69
            if (r0 == r3) goto L62
            r8.skipValue()     // Catch: java.lang.Exception -> L34
            goto L3
        L62:
            java.lang.String r0 = eb(r8)     // Catch: java.lang.Exception -> L34
            r9.eb = r0     // Catch: java.lang.Exception -> L34
            goto L3
        L69:
            org.json.JSONArray r0 = k(r8)     // Catch: java.lang.Exception -> L34
            r9.l = r0     // Catch: java.lang.Exception -> L34
            goto L3
        L70:
            java.lang.String r0 = r8.nextString()     // Catch: java.lang.Exception -> L34
            r9.st = r0     // Catch: java.lang.Exception -> L34
            goto L3
        L77:
            int[] r0 = new int[]{r7, r7}     // Catch: java.lang.Exception -> L34
            int[][] r0 = new int[][]{r0}     // Catch: java.lang.Exception -> L34
            r9.ix = r0     // Catch: java.lang.Exception -> L34
            r8.beginArray()     // Catch: java.lang.Exception -> L34
            boolean r0 = r8.hasNext()     // Catch: java.lang.Exception -> L34
            if (r0 == 0) goto La6
            r8.beginArray()     // Catch: java.lang.Exception -> L34
            r0 = r6
        L8e:
            if (r0 >= r5) goto La3
            boolean r1 = r8.hasNext()     // Catch: java.lang.Exception -> L34
            if (r1 == 0) goto La0
            int[][] r1 = r9.ix     // Catch: java.lang.Exception -> L34
            r1 = r1[r6]     // Catch: java.lang.Exception -> L34
            int r2 = r8.nextInt()     // Catch: java.lang.Exception -> L34
            r1[r0] = r2     // Catch: java.lang.Exception -> L34
        La0:
            int r0 = r0 + 1
            goto L8e
        La3:
            r8.endArray()     // Catch: java.lang.Exception -> L34
        La6:
            r8.endArray()     // Catch: java.lang.Exception -> L34
            goto L3
        Lab:
            r8.endObject()     // Catch: java.lang.Exception -> L34
            return
        Laf:
            com.byazt.hd.ax.st(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.st(android.util.JsonReader, com.byazt.ya.re$l):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(android.util.JsonReader r7, com.byazt.ya.re.ix r8) {
        /*
            r7.beginObject()     // Catch: java.lang.Exception -> L35
        L3:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L91
            java.lang.String r0 = r7.nextName()     // Catch: java.lang.Exception -> L35
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L35
            r2 = 3139(0xc43, float:4.399E-42)
            r3 = 1
            r4 = 2
            r5 = 3
            r6 = 4
            if (r1 == r2) goto L56
            r2 = 3232(0xca0, float:4.529E-42)
            if (r1 == r2) goto L4c
            r2 = 3571(0xdf3, float:5.004E-42)
            if (r1 == r2) goto L42
            r2 = 3666(0xe52, float:5.137E-42)
            if (r1 == r2) goto L38
            r2 = 98713(0x18199, float:1.38326E-40)
            if (r1 == r2) goto L2b
            goto L60
        L2b:
            java.lang.String r1 = "cpf"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L60
            r0 = r6
            goto L61
        L35:
            r7 = move-exception
            goto L95
        L38:
            java.lang.String r1 = "se"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L60
            r0 = 0
            goto L61
        L42:
            java.lang.String r1 = "pc"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L60
            r0 = r5
            goto L61
        L4c:
            java.lang.String r1 = "ee"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L60
            r0 = r4
            goto L61
        L56:
            java.lang.String r1 = "be"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L35
            if (r0 == 0) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = -1
        L61:
            if (r0 == 0) goto L89
            if (r0 == r3) goto L81
            if (r0 == r4) goto L7a
            if (r0 == r5) goto L73
            if (r0 == r6) goto L6f
            r7.skipValue()     // Catch: java.lang.Exception -> L35
            goto L3
        L6f:
            ix(r7, r8)     // Catch: java.lang.Exception -> L35
            goto L3
        L73:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L35
            r8.k = r0     // Catch: java.lang.Exception -> L35
            goto L3
        L7a:
            java.util.Map r0 = ix(r7)     // Catch: java.lang.Exception -> L35
            r8.l = r0     // Catch: java.lang.Exception -> L35
            goto L3
        L81:
            java.util.Map r0 = ix(r7)     // Catch: java.lang.Exception -> L35
            r8.ix = r0     // Catch: java.lang.Exception -> L35
            goto L3
        L89:
            int r0 = r7.nextInt()     // Catch: java.lang.Exception -> L35
            r8.st = r0     // Catch: java.lang.Exception -> L35
            goto L3
        L91:
            r7.endObject()     // Catch: java.lang.Exception -> L35
            return
        L95:
            com.byazt.hd.ax.st(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.st(android.util.JsonReader, com.byazt.ya.re$ix):void");
    }

    private static void st(JsonReader jsonReader, re.k kVar) {
        char c;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                switch (nextName.hashCode()) {
                    case -1072509571:
                        if (nextName.equals("begin_lel")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3123:
                        if (nextName.equals("at")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3239:
                        if (nextName.equals(com.kuaishou.weapon.p0.t.n)) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3355:
                        if (nextName.equals("id")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3418:
                        if (nextName.equals("ke")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3459:
                        if (nextName.equals("lo")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3704:
                        if (nextName.equals("tl")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3708:
                        if (nextName.equals("tp")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 104120:
                        if (nextName.equals(OapsKey.KEY_IDS)) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 107027:
                        if (nextName.equals("lel")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3237004:
                        if (nextName.equals("inel")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1489423357:
                        if (nextName.equals("begin_el")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        kVar.st = jsonReader.nextInt();
                        break;
                    case 1:
                        kVar.ix = jsonReader.nextString();
                        break;
                    case 2:
                        kVar.l = jsonReader.nextString();
                        break;
                    case 3:
                        kVar.k = jsonReader.nextString();
                        break;
                    case 4:
                        kVar.eb = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                kVar.eb[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case 5:
                        kVar.re = jsonReader.nextString();
                        break;
                    case 6:
                        kVar.mi = k(jsonReader);
                        break;
                    case 7:
                        kVar.dm = jsonReader.nextString();
                        break;
                    case '\b':
                        kVar.lg = k(jsonReader);
                        break;
                    case '\t':
                        kVar.m = jsonReader.nextInt();
                        break;
                    case '\n':
                        kVar.v = jsonReader.nextInt();
                        break;
                    case 11:
                        kVar.sl = l(jsonReader);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    private static void st(JsonReader jsonReader, com.byazt.ya.re reVar, List<com.byazt.gj.dm> list, LongSparseArray<com.byazt.gj.dm> longSparseArray) throws IOException {
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            com.byazt.gj.dm st = i.st(jsonReader, reVar);
            if (st.v() == dm.st.IMAGE) {
                i++;
            }
            list.add(st);
            longSparseArray.put(st.eb(), st);
            if (i > 4) {
                com.byazt.fn.eb.ix("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void st(JsonReader jsonReader, com.byazt.ya.re reVar, Map<String, List<com.byazt.gj.dm>> map, Map<String, com.byazt.ya.lg> map2) throws IOException {
        int i;
        int i2 = 2;
        int i3 = -1;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            int i4 = 0;
            int i5 = 0;
            String str = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            List<lg.l> list = null;
            String str5 = null;
            int[][] iArr = null;
            JSONArray jSONArray = null;
            String str6 = null;
            String str7 = null;
            lg.st stVar = null;
            lg.ix ixVar = null;
            String str8 = null;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                switch (nextName.hashCode()) {
                    case -1291329255:
                        if (nextName.equals("events")) {
                            i = 0;
                            break;
                        }
                        i = i3;
                        break;
                    case -1109732030:
                        if (nextName.equals("layers")) {
                            i = 1;
                            break;
                        }
                        i = i3;
                        break;
                    case -925180581:
                        if (nextName.equals("rotate")) {
                            i = i2;
                            break;
                        }
                        i = i3;
                        break;
                    case -847116302:
                        if (nextName.equals("ugen_v")) {
                            i = 3;
                            break;
                        }
                        i = i3;
                        break;
                    case 104:
                        if (nextName.equals("h")) {
                            i = 4;
                            break;
                        }
                        i = i3;
                        break;
                    case 112:
                        if (nextName.equals("p")) {
                            i = 5;
                            break;
                        }
                        i = i3;
                        break;
                    case 117:
                        if (nextName.equals("u")) {
                            i = 6;
                            break;
                        }
                        i = i3;
                        break;
                    case AdEventType.AD_MINI_APP /* 119 */:
                        if (nextName.equals(IAdInterListener.AdReqParam.WIDTH)) {
                            i = 7;
                            break;
                        }
                        i = i3;
                        break;
                    case 3239:
                        if (nextName.equals(com.kuaishou.weapon.p0.t.n)) {
                            i = 8;
                            break;
                        }
                        i = i3;
                        break;
                    case 3355:
                        if (nextName.equals("id")) {
                            i = 9;
                            break;
                        }
                        i = i3;
                        break;
                    case 3633:
                        if (nextName.equals("rc")) {
                            i = 10;
                            break;
                        }
                        i = i3;
                        break;
                    case 3695:
                        if (nextName.equals("tc")) {
                            i = 11;
                            break;
                        }
                        i = i3;
                        break;
                    case 107027:
                        if (nextName.equals("lel")) {
                            i = 12;
                            break;
                        }
                        i = i3;
                        break;
                    case 107902:
                        if (nextName.equals("md5")) {
                            i = 13;
                            break;
                        }
                        i = i3;
                        break;
                    case 112793:
                        if (nextName.equals("rel")) {
                            i = 14;
                            break;
                        }
                        i = i3;
                        break;
                    case 3237004:
                        if (nextName.equals("inel")) {
                            i = 15;
                            break;
                        }
                        i = i3;
                        break;
                    default:
                        i = i3;
                        break;
                }
                switch (i) {
                    case 0:
                        str8 = eb(jsonReader);
                        i2 = 2;
                        i3 = -1;
                        break;
                    case 1:
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.byazt.gj.dm st = i.st(jsonReader, reVar);
                            longSparseArray.put(st.eb(), st);
                            arrayList.add(st);
                        }
                        jsonReader.endArray();
                        i2 = 2;
                        i3 = -1;
                        break;
                    case 2:
                        if (jsonReader.peek() == JsonToken.NULL) {
                            jsonReader.nextNull();
                            i2 = 2;
                            i3 = -1;
                            break;
                        } else {
                            lg.ix ixVar2 = new lg.ix();
                            jsonReader.beginObject();
                            st(jsonReader, ixVar2);
                            jsonReader.endObject();
                            ixVar = ixVar2;
                            break;
                        }
                    case 3:
                        str7 = jsonReader.nextString();
                        break;
                    case 4:
                        i5 = jsonReader.nextInt();
                        break;
                    case 5:
                        str2 = jsonReader.nextString();
                        break;
                    case 6:
                        str3 = jsonReader.nextString();
                        break;
                    case 7:
                        i4 = jsonReader.nextInt();
                        break;
                    case 8:
                        str5 = jsonReader.nextString();
                        break;
                    case 9:
                        str = jsonReader.nextString();
                        break;
                    case 10:
                        if (jsonReader.peek() == JsonToken.NULL) {
                            jsonReader.nextNull();
                            i2 = 2;
                            i3 = -1;
                            break;
                        } else {
                            lg.st stVar2 = new lg.st();
                            jsonReader.beginObject();
                            st(jsonReader, stVar2);
                            jsonReader.endObject();
                            stVar = stVar2;
                            break;
                        }
                    case 11:
                        jsonReader.beginArray();
                        list = re(jsonReader);
                        jsonReader.endArray();
                        break;
                    case 12:
                        jSONArray = k(jsonReader);
                        break;
                    case 13:
                        str6 = jsonReader.nextString();
                        break;
                    case 14:
                        str4 = jsonReader.nextString();
                        break;
                    case 15:
                        int[][] iArr2 = {new int[]{i3, i3}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i6 = 0; i6 < i2; i6++) {
                                if (jsonReader.hasNext()) {
                                    iArr2[0][i6] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        iArr = iArr2;
                        break;
                    default:
                        jsonReader.skipValue();
                        i2 = 2;
                        i3 = -1;
                        break;
                }
            }
            jsonReader.endObject();
            if (str2 != null) {
                com.byazt.ya.lg lgVar = new com.byazt.ya.lg(i4, i5, str, str2, str3, str4, list, str5, iArr, jSONArray, str6, str7, stVar, ixVar, str8);
                map2.put(lgVar.sl(), lgVar);
            } else {
                map.put(str, arrayList);
            }
            i2 = 2;
            i3 = -1;
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(android.util.JsonReader r4, com.byazt.ya.lg.st r5) {
        /*
        L0:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L83
            java.lang.String r0 = r4.nextName()     // Catch: java.lang.Exception -> L23
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L23
            r2 = -2128704353(0xffffffff811e8c9f, float:-2.9120907E-38)
            r3 = 1
            if (r1 == r2) goto L25
            r2 = 3308(0xcec, float:4.635E-42)
            if (r1 == r2) goto L19
            goto L2f
        L19:
            java.lang.String r1 = "gs"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L2f
            r0 = r3
            goto L30
        L23:
            r4 = move-exception
            goto L84
        L25:
            java.lang.String r1 = "is_secondary"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L2f
            r0 = 0
            goto L30
        L2f:
            r0 = -1
        L30:
            if (r0 == 0) goto L7b
            if (r0 == r3) goto L38
            r4.skipValue()     // Catch: java.lang.Exception -> L23
            goto L0
        L38:
            android.util.JsonToken r0 = r4.peek()     // Catch: java.lang.Exception -> L23
            android.util.JsonToken r1 = android.util.JsonToken.NULL     // Catch: java.lang.Exception -> L23
            if (r0 != r1) goto L44
            r4.nextNull()     // Catch: java.lang.Exception -> L23
            goto L0
        L44:
            com.byazt.ya.lg$st$st r0 = new com.byazt.ya.lg$st$st     // Catch: java.lang.Exception -> L23
            r0.<init>()     // Catch: java.lang.Exception -> L23
            r5.st = r0     // Catch: java.lang.Exception -> L23
            r4.beginObject()     // Catch: java.lang.Exception -> L23
        L4e:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L77
            java.lang.String r0 = r4.nextName()     // Catch: java.lang.Exception -> L23
            int r1 = r0.hashCode()     // Catch: java.lang.Exception -> L23
            r2 = 114(0x72, float:1.6E-43)
            if (r1 == r2) goto L61
            goto L73
        L61:
            java.lang.String r1 = "r"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L73
            com.byazt.ya.lg$st$st r0 = r5.st     // Catch: java.lang.Exception -> L23
            double r1 = r4.nextDouble()     // Catch: java.lang.Exception -> L23
            float r1 = (float) r1     // Catch: java.lang.Exception -> L23
            r0.st = r1     // Catch: java.lang.Exception -> L23
            goto L4e
        L73:
            r4.skipValue()     // Catch: java.lang.Exception -> L23
            goto L4e
        L77:
            r4.endObject()     // Catch: java.lang.Exception -> L23
            goto L0
        L7b:
            boolean r0 = r4.nextBoolean()     // Catch: java.lang.Exception -> L23
            r5.ix = r0     // Catch: java.lang.Exception -> L23
            goto L0
        L83:
            return
        L84:
            com.byazt.hd.ax.st(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bgb.p.st(android.util.JsonReader, com.byazt.ya.lg$st):void");
    }

    private static void st(JsonReader jsonReader, lg.ix ixVar) {
        char c;
        while (jsonReader.hasNext()) {
            try {
                String nextName = jsonReader.nextName();
                switch (nextName.hashCode()) {
                    case 120:
                        if (nextName.equals("x")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 121:
                        if (nextName.equals("y")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 122:
                        if (nextName.equals(bm.aH)) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                if (c == 0) {
                    ixVar.st = jsonReader.nextInt();
                } else if (c == 1) {
                    ixVar.ix = jsonReader.nextInt();
                } else if (c != 2) {
                    jsonReader.skipValue();
                } else {
                    ixVar.l = jsonReader.nextInt();
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
                return;
            }
        }
    }

    private static void st(JsonReader jsonReader, Map<String, com.byazt.ni.l> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (!nextName.equals("list")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.byazt.ni.l st = ax.st(jsonReader);
                    map.put(st.ix(), st);
                }
                jsonReader.endArray();
            }
        }
        jsonReader.endObject();
    }

    private static void st(JsonReader jsonReader, com.byazt.ya.re reVar, SparseArray<com.byazt.ni.k> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.byazt.ni.k st = t.st(jsonReader, reVar);
            sparseArray.put(st.hashCode(), st);
        }
        jsonReader.endArray();
    }

    private static void st(JsonReader jsonReader, List<com.byazt.ni.re> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float f = 0.0f;
            String str = null;
            float f2 = 0.0f;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                switch (nextName) {
                    case "cm":
                        str = jsonReader.nextString();
                        break;
                    case "dr":
                        f2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        f = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new com.byazt.ni.re(str, f, f2));
        }
        jsonReader.endArray();
    }
}
