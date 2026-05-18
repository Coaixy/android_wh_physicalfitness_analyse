package com.byazt.ho;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.hx.mi;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.framework.common.BundleUtil;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 296, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final HashMap<String, mi.st> st = new HashMap<>();

    public static boolean ix(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        int i = Build.VERSION.SDK_INT;
        String optString = jSONObject.optString("allow_os_api_range");
        int optInt = jSONObject.optInt("min_os_api", -1);
        if (TextUtils.isEmpty(optString)) {
            return optInt <= 0 || i >= optInt;
        }
        try {
            String[] split = optString.split("[-,]");
            for (int i2 = 0; i2 < split.length; i2 += 2) {
                int parseInt = Integer.parseInt(split[i2]);
                int parseInt2 = Integer.parseInt(split[i2 + 1]);
                if (i >= parseInt && i <= parseInt2) {
                    return true;
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return false;
    }

    public static boolean l(JSONObject jSONObject) {
        return jSONObject == null || re.st() || jSONObject.optInt("scy_mode") != 1;
    }

    public static boolean st(JSONArray jSONArray, String str) {
        if (jSONArray != null && !TextUtils.isEmpty(str)) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && str.equals(optJSONObject.optString("type")) && st(optJSONObject)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        return ix(jSONObject) && st(jSONObject.optJSONArray("device_requirements")) && l(jSONObject);
    }

    public static boolean st(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) == 0) {
            return true;
        }
        boolean z = false;
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("package_names");
                JSONArray optJSONArray = optJSONObject.optJSONArray("version_allow");
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("version_block");
                String optString2 = optJSONObject.optString("allow_version_range");
                if (TextUtils.isEmpty(optString)) {
                    return false;
                }
                for (String str : optString.split(",")) {
                    if (BaseConstants.SCHEME_MARKET.equals(str)) {
                        str = eb.m();
                    }
                    mi.st ix = ix(str);
                    if (ix != null && !(z = st(optJSONArray, optJSONArray2, optString2, ix))) {
                        return false;
                    }
                }
            }
        }
        return z;
    }

    private static boolean ix(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (str.equalsIgnoreCase(jSONArray.optString(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    private static mi.st ix(String str) {
        HashMap<String, mi.st> hashMap = st;
        if (hashMap.containsKey(str)) {
            mi.st stVar = hashMap.get(str);
            if (stVar != null) {
                return stVar;
            }
            return null;
        }
        mi.st ix = mi.ix(str);
        hashMap.put(str, ix);
        if (ix != null) {
            return ix;
        }
        return null;
    }

    private static boolean st(JSONArray jSONArray, JSONArray jSONArray2, String str, @NonNull mi.st stVar) {
        String mi = stVar.mi();
        int re = stVar.re();
        String str2 = re + BundleUtil.UNDERLINE_TAG + mi;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] split = str.split("[-,]");
                for (int i = 0; i < split.length; i += 2) {
                    int parseInt = Integer.parseInt(split[i]);
                    int parseInt2 = Integer.parseInt(split[i + 1]);
                    if (re >= parseInt && re <= parseInt2) {
                        return true;
                    }
                }
            } catch (Exception e) {
                ax.st(e);
            }
        } else if (jSONArray != null && jSONArray.length() > 0) {
            if (ix(jSONArray, str2)) {
                return true;
            }
        } else if (jSONArray2 != null && jSONArray2.length() > 0 && !ix(jSONArray2, str2)) {
            return true;
        }
        return false;
    }

    public static mi.st st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                mi.st ix = ix(str);
                if (ix != null) {
                    return ix;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean st(JSONObject jSONObject, Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null && jSONObject != null) {
            String optString = jSONObject.optString("s");
            try {
                String st2 = l.st(jSONObject.optString("az"), optString);
                String st3 = l.st(jSONObject.optString("ba"), optString);
                Field declaredField = ContextWrapper.class.getDeclaredField(st2);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(context);
                Field declaredField2 = obj.getClass().getDeclaredField(st3);
                declaredField2.setAccessible(true);
                declaredField2.set(obj, str);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
