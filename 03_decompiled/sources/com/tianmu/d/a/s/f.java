package com.tianmu.d.a.s;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.tianmu.d.a.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f implements c {
    private String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || lastIndexOf + 6 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // com.tianmu.d.a.s.c
    public String a(String str) {
        String b = b(str);
        String a2 = o.a(str);
        if (TextUtils.isEmpty(b)) {
            return a2;
        }
        return a2 + FileUtil.FILE_EXTENSION_SEPARATOR + b;
    }
}
