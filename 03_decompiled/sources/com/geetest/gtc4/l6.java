package com.geetest.gtc4;

import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class l6 implements h6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m6 f4483a;

    public l6(m6 m6Var) {
        this.f4483a = m6Var;
    }

    @Override // com.geetest.gtc4.h6
    public final String a(IBinder iBinder) {
        try {
            return this.f4483a.a(iBinder);
        } catch (RemoteException e) {
            throw e;
        } catch (e6 e2) {
            throw e2;
        } catch (Exception e3) {
            throw new e6(e3);
        }
    }
}
