package com.baidu.oauth.sdkbqt.view;

import android.widget.TextView;
import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class b implements i.k {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f3704a;

    public b(a aVar) {
        this.f3704a = aVar;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.k
    public void a(String str) {
        TextView textView;
        textView = this.f3704a.b;
        textView.setText(str);
    }
}
