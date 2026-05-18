package com.byazt.ys;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 999, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q {
    public static final HashSet st = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace"));

    public static String ix() {
        StackTraceElement[] stackTraceElementArr;
        Map<String, List<String>> j;
        try {
            stackTraceElementArr = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTraceElementArr = null;
        }
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0 && (j = com.byazt.cm.ix.ix().j()) != null && !j.isEmpty()) {
            for (String str : j.keySet()) {
                if (st(j.get(str), stackTraceElementArr)) {
                    return str;
                }
            }
        }
        return null;
    }

    private static boolean k() {
        Map<String, List<String>> j = com.byazt.cm.ix.ix().j();
        if (j == null || j.size() == 0) {
            return false;
        }
        return st(com.byazt.cm.ix.ix().yq());
    }

    public static double l() {
        return com.byazt.cm.ix.ix().yq();
    }

    public static String st() {
        StackTraceElement[] stackTraceElementArr;
        try {
            stackTraceElementArr = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTraceElementArr = null;
        }
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    if (st.contains(stackTraceElement.getClassName() + FileUtil.FILE_EXTENSION_SEPARATOR + stackTraceElement.getMethodName())) {
                        continue;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (className != null && className.startsWith("android.app")) {
                            break;
                        }
                        jSONArray.put(stackTraceElement.toString());
                    }
                }
            }
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            com.byazt.hd.ax.st(e);
            return "";
        }
    }

    public static String st(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            if (st(map.get(str))) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        try {
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            com.byazt.hd.ax.st(e);
            return "";
        }
    }

    private static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean st(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (list.get(i) != null) {
                        try {
                            if (stackTraceElement.toString().contains(list.get(i))) {
                                return true;
                            }
                        } catch (OutOfMemoryError e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean st(com.byazt.esl.l lVar) {
        if (lVar == null || !lVar.hp()) {
            return false;
        }
        return k();
    }

    public static boolean st(com.byazt.np.m mVar) {
        if (mVar == null || !mVar.j()) {
            return false;
        }
        return k();
    }

    public static boolean st(double d) {
        return d > 0.0d && Math.random() <= d;
    }
}
