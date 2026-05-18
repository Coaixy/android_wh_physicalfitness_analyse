package com.byazt.hiw;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.qi.lg;
import com.bytedance.pangle.util.MethodUtils;
import com.huawei.hms.ads.dynamicloader.b;
import java.io.File;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 465, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix {
    public static int ix = 2;
    public static int st = 1;

    public static String ix(String str) {
        String substring = str.substring(str.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR));
        if (".dex".equals(substring)) {
            return substring;
        }
        if (".zip".equals(substring) || b.b.equals(substring)) {
            return ".odex";
        }
        return str + ".odex";
    }

    public static SharedPreferences st(Context context) {
        return com.byazt.zx.k.st(context.getApplicationContext(), "plugin_oat_info", 0);
    }

    public static String[] st(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        arrayList.add("--runtime-arg");
        arrayList.add("-classpath");
        arrayList.add("--runtime-arg");
        arrayList.add("&");
        arrayList.add("--instruction-set=" + st());
        if (i == st) {
            if (lg.ax()) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
        } else if (i == ix) {
            arrayList.add("--compiler-filter=speed");
        }
        arrayList.add("--dex-file=".concat(String.valueOf(str)));
        arrayList.add("--oat-file=".concat(String.valueOf(str2)));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String st() {
        try {
            return (String) MethodUtils.invokeStaticMethod(Class.forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            com.byazt.ip.re.st(e);
            return null;
        }
    }

    public static String st(String str) {
        String substring = str.substring(str.lastIndexOf("/") + 1);
        String substring2 = substring.substring(substring.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR));
        if (".dex".equals(substring2)) {
            return substring;
        }
        if (!".zip".equals(substring2) && !b.b.equals(substring2)) {
            return substring + ".odex";
        }
        return substring.replace(substring2, ".odex");
    }

    public static boolean st(String str, String str2) {
        return st.st(st(str, str2, st));
    }

    public static boolean st(String... strArr) {
        for (String str : strArr) {
            File file = new File(str);
            if (!file.exists() || !dm.st(file)) {
                return false;
            }
        }
        return true;
    }

    public static boolean st(String str, String... strArr) {
        for (String str2 : strArr) {
            if (!new File(str + File.separator + st(str2)).exists()) {
                return false;
            }
        }
        return true;
    }
}
