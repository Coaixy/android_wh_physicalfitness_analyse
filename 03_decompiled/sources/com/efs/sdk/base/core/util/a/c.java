package com.efs.sdk.base.core.util.a;

import androidx.annotation.NonNull;
import com.efs.sdk.base.http.HttpResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class c extends com.efs.sdk.base.core.util.concurrent.d<HttpResponse> {

    /* renamed from: a, reason: collision with root package name */
    public b f4097a;

    public c(@NonNull b bVar) {
        super(bVar);
        this.f4097a = bVar;
    }

    @NonNull
    public final HttpResponse b() {
        this.f4097a.e = "post";
        return a();
    }
}
