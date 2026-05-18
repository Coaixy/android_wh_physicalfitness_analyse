package com.heytap.msp.opos.sv.api;

import android.content.Context;
import com.heytap.msp.opos.sv.a.a;
import com.heytap.msp.opos.sv.a.b;
import com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderRequest;
import com.heytap.msp.opos.sv.interapi.bean.csc.reorder.ReorderResult;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CSCManager implements b {
    private static volatile CSCManager sInstance;
    private final b mICSCManager = new a();

    private CSCManager() {
    }

    public static CSCManager getInstance() {
        if (sInstance == null) {
            synchronized (CSCManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new CSCManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.heytap.msp.opos.sv.a.b
    public ReorderResult reorder(Context context, ReorderRequest reorderRequest) {
        return this.mICSCManager.reorder(context, reorderRequest);
    }
}
