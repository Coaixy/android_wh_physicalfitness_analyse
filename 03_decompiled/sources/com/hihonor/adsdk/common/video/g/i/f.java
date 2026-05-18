package com.hihonor.adsdk.common.video.g.i;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f implements c {
    private static final int hnadsa = 4;

    private String hnadsb(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || lastIndexOf + 6 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // com.hihonor.adsdk.common.video.g.i.c
    public String hnadsa(String str) {
        String hnadsb = hnadsb(str);
        String hnadsa2 = com.hihonor.adsdk.common.video.g.l.a.hnadsa(str);
        if (TextUtils.isEmpty(hnadsb)) {
            return hnadsa2;
        }
        return hnadsa2 + FileUtil.FILE_EXTENSION_SEPARATOR + hnadsb;
    }
}
