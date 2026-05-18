package com.baidu.oauth.sdkbqt.a.a;

import android.os.Looper;
import com.baidu.passbqt.http.HttpErrorException;
import com.baidu.passbqt.http.HttpResponseHandler;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class d extends HttpResponseHandler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f3652a;
    final /* synthetic */ String b;
    final /* synthetic */ g c;
    final /* synthetic */ HashMap d;
    final /* synthetic */ List e;
    final /* synthetic */ String f;
    final /* synthetic */ int g;
    final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Looper looper, boolean z, f fVar, String str, g gVar, HashMap hashMap, List list, String str2, int i) {
        super(looper, z);
        this.h = aVar;
        this.f3652a = fVar;
        this.b = str;
        this.c = gVar;
        this.d = hashMap;
        this.e = list;
        this.f = str2;
        this.g = i;
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a() {
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void b() {
        this.f3652a.b();
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a(int i, String str, HashMap<String, String> hashMap) {
        this.f3652a.a(i, str, hashMap);
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    public void a(Throwable th, String str) {
        boolean z;
        if ((th instanceof HttpErrorException) && ((HttpErrorException) th).f3722a == 304) {
            this.h.c = false;
        }
        z = this.h.c;
        if (!z) {
            this.h.a(this.f3652a, th, str);
        } else {
            this.h.c = false;
            this.h.a(this.b, this.c, this.d, this.e, this.f, this.g, this.f3652a);
        }
    }
}
