package com.byazt.cvx;

import android.text.TextUtils;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 294, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m {
    public static Map<String, st> st = Collections.synchronizedMap(new HashMap());

    public interface st {
        void st();

        void st(String str);
    }

    public static boolean ix(String str) {
        return com.byazt.yyx.sl.eb().st(com.byazt.yyx.sl.getContext(), str);
    }

    private static st l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return st.remove(str);
    }

    public static void st(String[] strArr, st stVar) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        st(valueOf, stVar);
        TTDelegateActivity.st(valueOf, strArr);
    }

    public static void st(String str) {
        st l;
        if (TextUtils.isEmpty(str) || (l = l(str)) == null) {
            return;
        }
        l.st();
    }

    public static void st(String str, String str2) {
        st l;
        if (TextUtils.isEmpty(str) || (l = l(str)) == null) {
            return;
        }
        l.st(str2);
    }

    private static void st(String str, st stVar) {
        if (TextUtils.isEmpty(str) || stVar == null) {
            return;
        }
        st.put(str, stVar);
    }
}
