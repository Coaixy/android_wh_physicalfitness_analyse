package com.opos.mobad.provider.strategy;

import android.content.Context;
import android.os.Bundle;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class StrategyModel implements IBridgeHandler {
    public static final IBridgeHandler.Factory FACTORY = new IBridgeHandler.Factory() { // from class: com.opos.mobad.provider.strategy.StrategyModel.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IBridgeHandler getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            return StrategyModel.b(context);
        }
    };
    private static volatile StrategyModel b;

    /* renamed from: a, reason: collision with root package name */
    private Context f8610a;
    private a c;

    private StrategyModel(Context context) {
        this.f8610a = context;
        this.c = new a(context);
        b();
    }

    private void c(String str) {
        d("dispatch_strategy_" + str);
    }

    private void d(String str) {
        Context context = this.f8610a;
        if (context == null) {
            return;
        }
        context.deleteSharedPreferences(str);
    }

    @BridgeMethod
    public Bundle a(String str) {
        return this.c.b(str);
    }

    @BridgeMethod
    public AppInfo b(String str) {
        return this.c.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StrategyModel b(Context context) {
        if (b != null) {
            return b;
        }
        synchronized (StrategyModel.class) {
            try {
                if (b == null) {
                    b = new StrategyModel(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    @BridgeMethod
    public AppInfo a() {
        return this.c.a();
    }

    private void b() {
        d("dispatch_strategy");
    }

    @BridgeMethod
    public void a(String str, StrategyInfo strategyInfo) {
        this.c.a(str, strategyInfo.b, strategyInfo.f8609a);
    }

    @BridgeMethod
    public void a(String str, String str2, AppInfo appInfo) {
        c(str);
        this.c.a(str2, appInfo.b, appInfo.f8607a);
    }
}
