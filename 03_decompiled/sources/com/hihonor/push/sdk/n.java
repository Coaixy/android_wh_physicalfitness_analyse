package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n implements Callable<Void> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f5192a;

    public n(s sVar) {
        this.f5192a = sVar;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        s sVar = this.f5192a;
        a0 a0Var = sVar.b;
        Context context = sVar.f5202a;
        a0Var.getClass();
        try {
            d1 d1Var = new d1(UpMsgType.UNREGISTER_PUSH_TOKEN, null);
            d1Var.e = b.a();
            b.a(z.c.a(d1Var));
            d.b.a(context, null);
            return null;
        } catch (Exception e) {
            throw b.a(e);
        }
    }
}
