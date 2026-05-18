package com.opos.mobad.provider.openId;

import android.content.Context;
import android.text.TextUtils;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class IdModel implements IBridgeHandler {
    public static final IBridgeHandler.Factory FACTORY = new IBridgeHandler.Factory() { // from class: com.opos.mobad.provider.openId.IdModel.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IdModel getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            IdModelIdentify idModelIdentify = (IdModelIdentify) iBridgeTargetIdentify;
            return IdModel.b(context.getApplicationContext(), idModelIdentify.f8596a, idModelIdentify.b);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private static volatile IdModel f8595a;
    private Context b;
    private boolean c;
    private String d;
    private b e;

    private IdModel(Context context, boolean z, String str) {
        this.b = context;
        this.c = z;
        this.d = str;
        this.e = new b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdModel b(Context context, boolean z, String str) {
        if (f8595a == null) {
            synchronized (IdModel.class) {
                try {
                    if (f8595a == null) {
                        f8595a = new IdModel(context, z, str);
                    }
                } finally {
                }
            }
        }
        return f8595a;
    }

    @BridgeMethod
    public String c() {
        return "";
    }

    @BridgeMethod
    public OpenIdData d() {
        String a2 = this.e.a();
        String b = this.e.b();
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        com.opos.cmn.an.f.a.b("", "readOutOpenId");
        return new OpenIdData(a2, b, "");
    }

    @BridgeMethod
    public OutOpenIdWrapper e() {
        return new OutOpenIdWrapper(b.f8598a.a());
    }

    @BridgeMethod
    public boolean f() {
        return com.opos.cmn.g.a.b.e(this.b);
    }

    @BridgeMethod
    public boolean g() {
        return this.e.c();
    }

    @BridgeMethod
    public OpenIdData a() {
        String b = com.opos.cmn.g.a.b.b(this.b);
        String a2 = com.opos.cmn.g.a.b.a(this.b);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        String c = com.opos.cmn.an.f.a.b(this.b) ? null : com.opos.cmn.g.a.b.c(this.b);
        com.opos.cmn.an.f.a.b("", "readOpenId");
        return new OpenIdData(a2, b, c);
    }

    @BridgeMethod
    public boolean b() {
        return com.opos.cmn.g.a.b.g(this.b);
    }
}
