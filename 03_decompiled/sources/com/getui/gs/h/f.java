package com.getui.gs.h;

import com.getui.gs.b.e;
import com.getui.gtc.base.crypt.CryptTools;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class f {
    public static String a() throws NoSuchAlgorithmException {
        com.getui.gs.b.e eVar;
        eVar = e.a.f4572a;
        long a2 = eVar.f4571a.a(6);
        if (a2 <= 0) {
            a2 = System.currentTimeMillis();
        }
        return a(com.getui.gs.a.d.d(), com.getui.gs.a.d.f(), a2);
    }

    public static String a(String str, String str2, long j) throws NoSuchAlgorithmException {
        return CryptTools.digestToHexString("MD5", (str + "-" + str2 + "-" + j).getBytes());
    }
}
