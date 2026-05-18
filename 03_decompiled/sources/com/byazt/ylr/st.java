package com.byazt.ylr;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mobads.sdk.api.SplashAd;
import com.byazt.de.ix;
import com.byazt.hd.ax;
import com.byazt.sa.k;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1123, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final String[] ix;
    public static final ArrayList<String> k;
    public static final ArrayList<String> l;
    public static final ArrayList<C0319st> st = new ArrayList<>();

    @com.byazt.od.st(st = {0, 1, 1123, 230})
    /* renamed from: com.byazt.ylr.st$st, reason: collision with other inner class name */
    public static class C0319st {
        public int ix;
        public String l;
        public String st;

        public C0319st(String str, int i, String str2) {
            this.st = str;
            this.ix = i;
            this.l = str2;
        }
    }

    static {
        String[] strArr = {"TTTransparentActivity", "openadsdk", "com.byazt.m", "com.qq", "com.kwad", "baidu", "mbridge", MediationConstant.ADN_SIGMOB, MediationConstant.ADN_UNITY, MediationConstant.ADN_KLEVIN};
        ix = strArr;
        l = new ArrayList<>(Arrays.asList(strArr));
        k = new ArrayList<>();
    }

    private static boolean ix(String str, String str2) {
        return l(str, str2) >= 0;
    }

    private static int l(String str, String str2) {
        String substring = str2.substring(2);
        if (str.startsWith("v") || str.startsWith(ExifInterface.GPS_MEASUREMENT_INTERRUPTED)) {
            str = str.substring(1);
        }
        return str.compareTo(substring);
    }

    public static boolean st(String str, int i, int i2) {
        ArrayList<C0319st> arrayList = st;
        if (arrayList.size() <= 0) {
            return TextUtils.equals("baidu", str);
        }
        Iterator<C0319st> it = arrayList.iterator();
        while (it.hasNext()) {
            C0319st next = it.next();
            if (next != null && TextUtils.equals(next.st, str) && i2 == next.ix) {
                String str2 = next.l;
                k st2 = ix.st().st(str);
                String ix2 = st2 != null ? st2.ix() : null;
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(ix2)) {
                    if (str2.startsWith("<=")) {
                        return st(ix2, str2);
                    }
                    if (str2.startsWith(">=")) {
                        return ix(ix2, str2);
                    }
                }
            }
        }
        return false;
    }

    public static boolean ix(String str) {
        com.byazt.orw.ix.ix("TTMediationSDK", "--==--- activityStr: ".concat(String.valueOf(str)));
        Iterator<String> it = l.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return l(str);
            }
        }
        return false;
    }

    private static boolean l(String str) {
        ArrayList<String> arrayList = k;
        if (arrayList.size() == 0) {
            return true;
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean st(String str, String str2) {
        return l(str, str2) <= 0;
    }

    public static void st(String str) {
        ArrayList<String> arrayList;
        List asList;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                l.clear();
                JSONArray optJSONArray = jSONObject.optJSONArray("act_str");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i);
                        if (!TextUtils.isEmpty(optString)) {
                            l.add(optString);
                        }
                    }
                }
                k.clear();
                JSONArray optJSONArray2 = jSONObject.optJSONArray("not_act_str");
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        String optString2 = optJSONArray2.optString(i2);
                        if (!TextUtils.isEmpty(optString2)) {
                            k.add(optString2);
                        }
                    }
                }
                st.clear();
                JSONArray optJSONArray3 = jSONObject.optJSONArray("not_support");
                if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                    for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                        JSONObject optJSONObject = optJSONArray3.optJSONObject(i3);
                        if (optJSONObject != null) {
                            st.add(new C0319st(optJSONObject.optString(SplashAd.KEY_BIDFAIL_ADN), optJSONObject.optInt("subtype"), optJSONObject.optString("versions")));
                        }
                    }
                }
                arrayList = l;
                asList = Arrays.asList(ix);
            } catch (JSONException e) {
                ax.st(e);
                arrayList = l;
                asList = Arrays.asList(ix);
            }
            arrayList.addAll(asList);
        } catch (Throwable th) {
            l.addAll(Arrays.asList(ix));
            throw th;
        }
    }
}
