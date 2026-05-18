package com.byazt.ahw;

import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 959, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public int eb;
    public int k;
    public int mi;
    public int re;

    public void ix(com.byazt.hrl.st stVar) throws IOException {
        int k = stVar.k();
        st(stVar);
        int k2 = k - stVar.k();
        int i = this.k;
        if (k2 > i) {
            throw new IOException("Out of chunk area");
        }
        if (k2 < i) {
            stVar.st(i - k2);
        }
    }

    public void st(com.byazt.hrl.st stVar) throws IOException {
    }

    public static int st(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }
}
