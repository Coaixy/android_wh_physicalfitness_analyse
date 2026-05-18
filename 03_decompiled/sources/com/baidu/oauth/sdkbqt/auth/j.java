package com.baidu.oauth.sdkbqt.auth;

import android.os.Handler;
import android.os.Message;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class j extends Handler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3679a;

    public j(i iVar) {
        this.f3679a = iVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.f3679a.h();
        }
    }
}
