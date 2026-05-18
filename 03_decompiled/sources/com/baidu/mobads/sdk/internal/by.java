package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.ck;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class by implements ck.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ bx f3558a;

    public by(bx bxVar) {
        this.f3558a = bxVar;
    }

    @Override // com.baidu.mobads.sdk.internal.ck.a
    public void a(bz bzVar) {
        this.f3558a.a(cb.k, bzVar, "download apk successfully, downloader exit");
        bx unused = bx.h = null;
    }

    @Override // com.baidu.mobads.sdk.internal.ck.a
    public void b(bz bzVar) {
        this.f3558a.a(cb.l, bzVar, "downloadApk failed");
    }
}
