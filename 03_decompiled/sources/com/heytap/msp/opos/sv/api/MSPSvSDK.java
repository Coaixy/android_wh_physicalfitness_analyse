package com.heytap.msp.opos.sv.api;

import android.content.Context;
import com.heytap.msp.opos.sv.a.c;
import com.heytap.msp.opos.sv.a.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MSPSvSDK implements c {
    private static volatile MSPSvSDK sInstance;
    private final c mIMSPSvSDK = new d();

    private MSPSvSDK() {
    }

    public static MSPSvSDK getInstance() {
        if (sInstance == null) {
            synchronized (MSPSvSDK.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MSPSvSDK();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.heytap.msp.opos.sv.a.c
    public void enableLog() {
        this.mIMSPSvSDK.enableLog();
    }

    @Override // com.heytap.msp.opos.sv.a.c
    public int getSDKVerCode() {
        return this.mIMSPSvSDK.getSDKVerCode();
    }

    @Override // com.heytap.msp.opos.sv.a.c
    public String getSDKVerName() {
        return this.mIMSPSvSDK.getSDKVerName();
    }

    @Override // com.heytap.msp.opos.sv.a.c
    public void init(Context context) {
        this.mIMSPSvSDK.init(context);
    }
}
