package com.byazt.om;

import android.util.Base64;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 1932, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.yk.st {
    @Override // com.byazt.yk.st
    public String decrypt(String str) {
        return new String(Base64.decode(str.toString().getBytes(Charset.forName("UTF-8")), 0), Charset.forName("UTF-8"));
    }

    @Override // com.byazt.yk.st
    public String encrypt(String str) {
        return Base64.encodeToString(str.toString().getBytes(Charset.forName("UTF-8")), 0);
    }

    @Override // com.byazt.yk.st
    public int type() {
        return 32;
    }
}
