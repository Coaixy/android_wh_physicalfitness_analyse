package com.byazt.yr;

import com.alibaba.idst.nui.FileUtil;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 602, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final void st(k kVar, int i) throws IOException {
        int ix = kVar.ix();
        if (ix == i) {
            return;
        }
        throw new IOException("Expected chunk of type 0x" + Integer.toHexString(i) + ", read 0x" + Integer.toHexString(ix) + FileUtil.FILE_EXTENSION_SEPARATOR);
    }
}
