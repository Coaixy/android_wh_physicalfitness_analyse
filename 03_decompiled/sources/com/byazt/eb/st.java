package com.byazt.eb;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import com.byazt.iv.q;
import com.byazt.iv.v;
import com.byazt.iv.z;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static boolean ix = false;
    public static volatile String k = null;
    public static AtomicBoolean l = new AtomicBoolean(false);
    public static long st = -1;

    public static boolean ix() {
        if (ix) {
            return true;
        }
        if (st == -1) {
            return false;
        }
        boolean z = SystemClock.elapsedRealtime() - st > 60000;
        ix = z;
        return z;
    }

    public static String l() {
        if (!TextUtils.isEmpty(k)) {
            return k;
        }
        String l2 = k.st().l((String) null);
        k = l2;
        return l2;
    }

    public static void st() {
        if (st > -1) {
            return;
        }
        st = SystemClock.elapsedRealtime();
    }

    public static JSONObject st(Context context, int i) {
        return ix(context, i);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(31:2|3|4|(3:154|(1:156)|157)(3:8|(1:10)|11)|12|(3:150|(1:152)|153)(3:16|(1:18)|19)|20|21|(3:146|(1:148)|149)(3:25|(1:27)|28)|29|30|(1:32)(1:145)|33|(3:141|(1:143)|144)(3:37|(1:39)|40)|41|42|(3:137|(1:139)|140)(3:46|(1:48)|49)|50|(1:52)|53|(3:132|(1:134)(1:136)|135)(3:57|(1:59)|60)|61|(3:127|(1:129)(1:131)|130)(3:65|(1:67)|68)|69|(3:122|(1:124)(1:126)|125)(3:73|(1:75)|76)|77|(3:117|(1:119)(1:121)|120)(3:81|(1:83)(1:116)|84)|85|(3:112|(1:114)|115)(1:89)|90|91)|(2:93|(9:95|96|(1:98)|99|(1:101)|102|103|104|105))|111|96|(0)|99|(0)|102|103|104|105) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0388, code lost:
    
        r2.put("device_score", -1);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x036e A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:3:0x0009, B:6:0x0021, B:8:0x002b, B:11:0x0032, B:14:0x004a, B:16:0x0054, B:19:0x005b, B:20:0x006c, B:23:0x0079, B:25:0x0083, B:28:0x008a, B:29:0x009b, B:32:0x00a7, B:35:0x00ba, B:37:0x00c4, B:40:0x00cb, B:41:0x00dc, B:44:0x0178, B:46:0x0182, B:49:0x0189, B:50:0x019a, B:52:0x0259, B:55:0x0266, B:57:0x0270, B:60:0x0277, B:63:0x028d, B:65:0x0297, B:68:0x029e, B:71:0x02b4, B:73:0x02be, B:76:0x02c5, B:79:0x02db, B:81:0x02e5, B:84:0x02ed, B:87:0x0303, B:89:0x030d, B:90:0x031e, B:93:0x032e, B:95:0x033c, B:96:0x0347, B:98:0x035a, B:99:0x035f, B:101:0x036e, B:103:0x0373, B:104:0x038b, B:110:0x0388, B:111:0x0340, B:112:0x0311, B:115:0x031b, B:117:0x02f1, B:120:0x02fc, B:122:0x02c9, B:125:0x02d4, B:127:0x02a2, B:130:0x02ad, B:132:0x027b, B:135:0x0286, B:137:0x018d, B:140:0x0197, B:141:0x00cf, B:144:0x00d9, B:145:0x00af, B:146:0x008e, B:149:0x0098, B:150:0x005f, B:153:0x0069, B:154:0x0039, B:157:0x0043), top: B:2:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x035a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:3:0x0009, B:6:0x0021, B:8:0x002b, B:11:0x0032, B:14:0x004a, B:16:0x0054, B:19:0x005b, B:20:0x006c, B:23:0x0079, B:25:0x0083, B:28:0x008a, B:29:0x009b, B:32:0x00a7, B:35:0x00ba, B:37:0x00c4, B:40:0x00cb, B:41:0x00dc, B:44:0x0178, B:46:0x0182, B:49:0x0189, B:50:0x019a, B:52:0x0259, B:55:0x0266, B:57:0x0270, B:60:0x0277, B:63:0x028d, B:65:0x0297, B:68:0x029e, B:71:0x02b4, B:73:0x02be, B:76:0x02c5, B:79:0x02db, B:81:0x02e5, B:84:0x02ed, B:87:0x0303, B:89:0x030d, B:90:0x031e, B:93:0x032e, B:95:0x033c, B:96:0x0347, B:98:0x035a, B:99:0x035f, B:101:0x036e, B:103:0x0373, B:104:0x038b, B:110:0x0388, B:111:0x0340, B:112:0x0311, B:115:0x031b, B:117:0x02f1, B:120:0x02fc, B:122:0x02c9, B:125:0x02d4, B:127:0x02a2, B:130:0x02ad, B:132:0x027b, B:135:0x0286, B:137:0x018d, B:140:0x0197, B:141:0x00cf, B:144:0x00d9, B:145:0x00af, B:146:0x008e, B:149:0x0098, B:150:0x005f, B:153:0x0069, B:154:0x0039, B:157:0x0043), top: B:2:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject ix(android.content.Context r16, int r17) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.eb.st.ix(android.content.Context, int):org.json.JSONObject");
    }

    public static void st(JSONObject jSONObject, int i) throws JSONException {
        if (!l.st().st(i)) {
            ix(jSONObject);
            return;
        }
        JSONArray iy = k.st().iy();
        if (iy != null) {
            if (iy.length() > 0) {
                jSONObject.put("scheme_success_list", iy);
            }
            if (l.get()) {
                return;
            }
            l.set(true);
            mi.ix(new lg("tt-scheme") { // from class: com.byazt.eb.st.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        st.ix(null);
                    } catch (Exception unused) {
                    }
                    st.l.set(false);
                }
            });
            return;
        }
        ix(jSONObject);
    }

    public static String[] st(int i) {
        try {
            return v.ix(!ix());
        } catch (Exception unused) {
            return new String[]{"", ""};
        }
    }

    public static String st(String str, int i) {
        return q.st(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(JSONObject jSONObject) throws JSONException {
        Set<String> r = jf.ix().r();
        if (r == null || r.size() <= 0) {
            return;
        }
        Map<String, Boolean> st2 = z.st(259200000L);
        final JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry<String, Boolean> entry : st2.entrySet()) {
            String key = entry.getKey();
            if (r.contains(key)) {
                String scheme = Uri.parse(key).getScheme();
                if (entry.getValue().booleanValue()) {
                    jSONArray.put(scheme);
                } else {
                    jSONArray2.put(scheme);
                }
            }
        }
        if (jSONObject != null && jSONArray.length() > 0) {
            jSONObject.put("scheme_success_list", jSONArray);
        }
        if (jSONObject != null && jSONArray2.length() > 0) {
            jSONObject.put("scheme_fail_list", jSONArray2);
        }
        if (jSONObject == null) {
            k.st().st(jSONArray);
        } else {
            mi.ix(new lg("tt-scheme-save") { // from class: com.byazt.eb.st.2
                @Override // java.lang.Runnable
                public void run() {
                    k.st().st(jSONArray);
                }
            });
        }
    }
}
