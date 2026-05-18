package com.baidu.oauth.sdkbqt.view;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class e implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ View f3707a;
    final /* synthetic */ a b;

    public e(a aVar, View view) {
        this.b = aVar;
        this.f3707a = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.b.runOnUiThread(new f(this));
    }
}
