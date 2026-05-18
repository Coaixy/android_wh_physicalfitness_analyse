package com.byazt.qi;

import android.text.TextUtils;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1843, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static String[] st(File file) {
        String[] st = com.byazt.jsj.ix.st(file);
        return TextUtils.isEmpty(st[0]) ? com.byazt.jsj.st.st(file) : st;
    }
}
