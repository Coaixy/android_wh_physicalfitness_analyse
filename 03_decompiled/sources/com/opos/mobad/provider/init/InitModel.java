package com.opos.mobad.provider.init;

import android.content.Context;
import com.opos.cmn.an.custom.policy.PolicyConfig;
import com.opos.cmn.an.custom.policy.PolicyManager;
import com.opos.cmn.biz.a.d;
import com.opos.process.bridge.annotation.BridgeMethod;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.IBridgeHandler;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class InitModel implements IBridgeHandler {
    public static final IBridgeHandler.Factory FACTORY = new IBridgeHandler.Factory() { // from class: com.opos.mobad.provider.init.InitModel.1
        @Override // com.opos.process.bridge.provider.IBridgeHandler.Factory
        public IBridgeHandler getInstance(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
            return InitModel.b(context.getApplicationContext());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private static volatile InitModel f8593a;
    private Context b;

    public InitModel(Context context) {
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitModel b(Context context) {
        if (f8593a != null) {
            return f8593a;
        }
        synchronized (InitModel.class) {
            try {
                if (f8593a == null) {
                    f8593a = new InitModel(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8593a;
    }

    private static void a() {
        HashMap hashMap = new HashMap();
        hashMap.put(PolicyConfig.UserData.KEY_IMEI, Boolean.FALSE);
        PolicyManager.getInstance().setPolicyConfig(new PolicyConfig.Builder().setCanReadUserDataMap(hashMap).build());
    }

    @BridgeMethod
    public void a(boolean z, boolean z2, String str) {
        a();
        com.opos.cmn.c.a.a(this.b.getApplicationContext(), z, z2);
        d.a(this.b.getApplicationContext(), str);
        com.opos.cmn.an.f.a.b("", "init ContentProvider Log " + z2 + "," + str);
    }
}
