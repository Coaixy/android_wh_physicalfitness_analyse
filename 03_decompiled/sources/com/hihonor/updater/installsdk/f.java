package com.hihonor.updater.installsdk;

import android.os.RemoteException;
import com.hihonor.updater.installsdk.a.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class f extends b.AbstractBinderC0504b {
    @Override // com.hihonor.updater.installsdk.a.b
    public void a(int i, String str) throws RemoteException {
        try {
            b(i, str);
        } catch (Throwable th) {
            com.hihonor.updater.installsdk.c.a.b("RemoteCallback", "onResponse error " + th);
        }
    }

    public abstract void b(int i, String str);
}
