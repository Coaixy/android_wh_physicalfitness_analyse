package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.aa;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class bk implements aa.a {
    final /* synthetic */ bj c;

    public bk(bj bjVar) {
        this.c = bjVar;
    }

    @Override // com.baidu.mobads.sdk.internal.aa.a
    public void onFailure() {
        this.c.k.a(bj.b, "AbstractProdTemplate,load-dex请求，回调失败");
        this.c.i();
    }

    @Override // com.baidu.mobads.sdk.internal.aa.a
    public void onSuccess() {
        this.c.k.a(bj.b, "AbstractProdTemplate,load-dex请求，回调成功");
        this.c.h();
    }
}
