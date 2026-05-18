package com.opos.videocache.a;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements c {
    private String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || lastIndexOf + 6 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // com.opos.videocache.a.c
    public String a(String str) {
        String b = b(str);
        String d = com.opos.videocache.h.d(str);
        if (TextUtils.isEmpty(b)) {
            return d;
        }
        return d + FileUtil.FILE_EXTENSION_SEPARATOR + b;
    }
}
