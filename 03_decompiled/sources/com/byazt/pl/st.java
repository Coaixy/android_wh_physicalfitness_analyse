package com.byazt.pl;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;

@com.byazt.od.st(st = {0, 1, 265, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder("https://sf3-fe-tos.pglstatp-toutiao.com/obj/ad-pattern/static/images/");
        if (str.indexOf(FileUtil.FILE_EXTENSION_SEPARATOR) > 0) {
            sb.append(str);
            return sb.toString();
        }
        sb.append(str);
        sb.append(PictureMimeType.PNG);
        return sb.toString();
    }
}
