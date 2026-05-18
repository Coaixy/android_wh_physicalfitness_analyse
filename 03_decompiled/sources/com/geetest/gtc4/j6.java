package com.geetest.gtc4;

import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class j6 implements h6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f4476a;

    public j6(k6 k6Var) {
        this.f4476a = k6Var;
    }

    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        try {
            return this.f4476a.a(iBinder);
        } catch (RemoteException e) {
            throw e;
        } catch (e6 e2) {
            throw e2;
        } catch (Exception e3) {
            throw new e6(e3);
        }
    }
}
