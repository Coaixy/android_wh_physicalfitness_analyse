package com.efs.sdk.base.core.util.a;

import androidx.annotation.Nullable;
import com.acse.ottn.p3;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class b implements com.efs.sdk.base.core.util.concurrent.c<HttpResponse> {

    /* renamed from: a, reason: collision with root package name */
    String f4096a;
    Map<String, String> b;
    public byte[] c;
    public File d;
    public String e;
    public Map<String, String> f;
    public boolean g = false;

    @Override // com.efs.sdk.base.core.util.concurrent.c
    @Nullable
    public final /* synthetic */ HttpResponse a() {
        String str = this.e;
        str.hashCode();
        if (str.equals(p3.f)) {
            return HttpEnv.getInstance().getHttpUtil().get(this.f4096a, this.b);
        }
        if (str.equals("post")) {
            byte[] bArr = this.c;
            return (bArr == null || bArr.length <= 0) ? HttpEnv.getInstance().getHttpUtil().post(this.f4096a, this.b, this.d) : this.g ? HttpEnv.getInstance().getHttpUtil().postAsFile(this.f4096a, this.b, this.c) : HttpEnv.getInstance().getHttpUtil().post(this.f4096a, this.b, this.c);
        }
        Log.e("efs.util.http", "request not support method '" + this.e + "'");
        return null;
    }
}
