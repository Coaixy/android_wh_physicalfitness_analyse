package com.opos.mobad.provider.monitor;

import android.content.Context;
import com.opos.cmn.biz.monitor.MonitorEvent;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MonitorModel implements IBridgeHandler {
    public static final IBridgeHandler.Factory FACTORY = new IBridgeHandler.Factory() { // from class: com.opos.mobad.provider.monitor.MonitorModel.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IBridgeHandler getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            return MonitorModel.b(context.getApplicationContext());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private static volatile MonitorModel f8594a;
    private Context b;

    private MonitorModel(Context context) {
        this.b = context;
        com.opos.cmn.biz.monitor.a.a().a(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MonitorModel b(Context context) {
        if (f8594a != null) {
            return f8594a;
        }
        synchronized (MonitorModel.class) {
            try {
                if (f8594a == null) {
                    f8594a = new MonitorModel(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8594a;
    }

    @BridgeMethod
    public void a(String str, MonitorEvent monitorEvent) {
        com.opos.cmn.biz.monitor.a.a().a(this.b, str, monitorEvent);
    }
}
