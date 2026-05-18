package com.byazt.esl;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.ys.y;

@com.byazt.od.st(st = {0, 1, 291, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final String st = y.k();
    public static boolean ix = true;

    public static String ix() {
        return com.byazt.ra.ix.l();
    }

    public static String k() {
        return com.byazt.ra.ix.k();
    }

    public static String l() {
        if (TextUtils.isEmpty(ix())) {
            return "";
        }
        String[] split = ix().split("\\.");
        if (split.length < 4) {
            return "";
        }
        return split[0] + FileUtil.FILE_EXTENSION_SEPARATOR + split[1] + FileUtil.FILE_EXTENSION_SEPARATOR + split[2];
    }

    public static int st() {
        return Integer.parseInt(ix().replace(FileUtil.FILE_EXTENSION_SEPARATOR, ""));
    }
}
