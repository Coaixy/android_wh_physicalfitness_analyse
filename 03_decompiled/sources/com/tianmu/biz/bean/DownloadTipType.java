package com.tianmu.biz.bean;

import com.tianmu.biz.utils.i1;
import com.tianmu.c.p.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DownloadTipType {
    public static final int TYPE_ALL = 2;
    public static final int TYPE_DEFAULT = 1;
    public static final int TYPE_NOT_ALL = 0;
    public static final int TYPE_NOT_WIFI = 1;

    public static boolean notAutoStartDownload() {
        int h = r.L().h();
        if (2 == h) {
            return true;
        }
        return 1 == h && !i1.a();
    }
}
