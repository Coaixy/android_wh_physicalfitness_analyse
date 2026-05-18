package com.byazt.hiw;

import androidx.annotation.NonNull;
import com.byazt.hiw.re;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 465, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k implements re.st {
    private static boolean ix(@NonNull String str, @NonNull String str2) {
        try {
            return st.st(ix.st(str, str2, ix.ix));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.byazt.hiw.re.st
    public boolean st(String str, int i) {
        String ix = com.byazt.flx.l.ix(str, i);
        ZeusLogger.d(ZeusLogger.TAG_INSTALL, "full DexOpt:".concat(String.valueOf(ix)));
        String l = com.byazt.flx.l.l(str, i);
        StringBuilder sb = new StringBuilder();
        sb.append(l);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("compFully");
        sb.append(ix.ix(ix));
        String sb2 = sb.toString();
        String str3 = l + str2 + ix.st(ix);
        if (!ix(ix, sb2)) {
            return false;
        }
        st(sb2, str3);
        boolean st = ix.st(str3);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "full DexOpt result:".concat(String.valueOf(st)));
        return st;
    }

    private void st(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            file.renameTo(new File(str2));
        }
        File file2 = new File(str.replace(".odex", ".vdex"));
        if (file2.exists()) {
            file2.renameTo(new File(str2.replace(".odex", ".vdex")));
        }
    }
}
