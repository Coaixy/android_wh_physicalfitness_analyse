package com.geetest.gtc4;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d7 {
    public static String a(IBinder iBinder) {
        c5 a5Var;
        try {
            int i = b5.f4434a;
            if (iBinder == null) {
                a5Var = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.tencent.soter.soterserver.ISoterService");
                a5Var = (queryLocalInterface == null || !(queryLocalInterface instanceof c5)) ? new a5(iBinder) : (c5) queryLocalInterface;
            }
            return Base64.encodeToString(((a5) a5Var).a().b, 0).trim();
        } catch (Exception unused) {
            return "";
        }
    }
}
