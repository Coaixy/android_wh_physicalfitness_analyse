package com.baidu.oauth.sdkbqt.a.a;

import android.os.Looper;
import com.baidu.passbqt.http.HttpResponseHandler;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class c extends HttpResponseHandler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f3651a;
    final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, Looper looper, boolean z, f fVar) {
        super(looper, z);
        this.b = aVar;
        this.f3651a = fVar;
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a() {
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void b() {
        this.f3651a.b();
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a(int i, String str, HashMap<String, String> hashMap) {
        try {
            this.f3651a.a(i, str, hashMap);
        } catch (Throwable th) {
            a(th, str);
        }
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a(Throwable th, String str) {
        this.b.a(this.f3651a, th, str);
    }
}
