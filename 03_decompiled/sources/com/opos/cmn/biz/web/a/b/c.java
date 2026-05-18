package com.opos.cmn.biz.web.a.b;

import android.content.Context;
import android.webkit.WebResourceResponse;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c implements com.opos.cmn.biz.web.a.a.a {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7370a = new byte[0];
    private static volatile c b;
    private com.opos.cmn.biz.web.a.a.a c = new com.opos.cmn.biz.web.a.a.b();

    private c() {
    }

    @Override // com.opos.cmn.biz.web.a.a.a
    public WebResourceResponse a(String str) {
        return this.c.a(str);
    }

    public static c a() {
        if (b == null) {
            synchronized (f7370a) {
                try {
                    if (b == null) {
                        b = new c();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // com.opos.cmn.biz.web.a.a.a
    public void a(Context context, b bVar) {
        if (context == null || bVar == null) {
            throw new Exception("init params error");
        }
        this.c.a(context, bVar);
    }

    @Override // com.opos.cmn.biz.web.a.a.a
    public void a(List<a> list) {
        this.c.a(list);
    }
}
