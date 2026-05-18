package com.hihonor.push.sdk;

import android.os.Handler;
import android.os.Message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e0 implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f5175a;

    public e0(f0 f0Var) {
        this.f5175a = f0Var;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 1001) {
            return false;
        }
        this.f5175a.a(8002003);
        return true;
    }
}
