package com.zx.a.I8b7;

import com.zx.module.base.Listener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class c4 implements Listener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Listener f12622a;
    public final /* synthetic */ g4 b;

    public c4(g4 g4Var, Listener listener) {
        this.b = g4Var;
        this.f12622a = listener;
    }

    @Override // com.zx.module.base.Listener
    public void onMessage(String str, String str2) {
        try {
            if (str.equals("zxid") || str.equals("MESSAGE_ON_ZXID_RECEIVED")) {
                this.b.f12642a.set(false);
            }
            this.f12622a.onMessage(str, str2);
        } catch (Throwable unused) {
        }
    }
}
