package com.opos.mobad.provider.ad;

import android.content.Context;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdCacheModel implements IBridgeHandler {
    public static final IBridgeHandler.Factory FACTORY = new IBridgeHandler.Factory() { // from class: com.opos.mobad.provider.ad.AdCacheModel.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IBridgeHandler getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            return AdCacheModel.b(context.getApplicationContext());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private static volatile AdCacheModel f8591a;
    private b b;

    private AdCacheModel(Context context) {
        this.b = new b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdCacheModel b(Context context) {
        if (f8591a != null) {
            return f8591a;
        }
        synchronized (AdCacheModel.class) {
            try {
                if (f8591a == null) {
                    f8591a = new AdCacheModel(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8591a;
    }

    @BridgeMethod
    public AdEntity a(String str) {
        return this.b.a(str);
    }

    @BridgeMethod
    public void a(String str, AdEntity adEntity) {
        this.b.a(str, adEntity);
    }
}
