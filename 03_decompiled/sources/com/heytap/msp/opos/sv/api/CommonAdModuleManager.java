package com.heytap.msp.opos.sv.api;

import android.content.Context;
import com.heytap.msp.opos.sv.a.a.a;
import com.heytap.msp.opos.sv.a.a.b;
import com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkRequest;
import com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CommonAdModuleManager implements b {
    private static volatile CommonAdModuleManager sInstance;
    private final b mManagerImpl = new a();

    private CommonAdModuleManager() {
    }

    public static CommonAdModuleManager getInstance() {
        if (sInstance == null) {
            synchronized (CommonAdModuleManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CommonAdModuleManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.heytap.msp.opos.sv.a.a.b
    public DeepLinkResult executeDeepLink(Context context, DeepLinkRequest deepLinkRequest) {
        return this.mManagerImpl.executeDeepLink(context, deepLinkRequest);
    }
}
