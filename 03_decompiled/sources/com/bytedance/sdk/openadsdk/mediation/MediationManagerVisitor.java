package com.bytedance.sdk.openadsdk.mediation;

import android.os.Bundle;
import com.byazt.od.st;
import com.byazt.rm.ix;
import com.byazt.tck.ek;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;

@st(st = {0, 86, 87, 88, 89, 1753})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class MediationManagerVisitor {
    private static volatile Object ix;
    private static volatile MediationManagerVisitor st;
    private ix l;

    private MediationManagerVisitor() {
    }

    public static MediationManagerVisitor getInstance() {
        if (st == null) {
            synchronized (MediationManagerVisitor.class) {
                try {
                    if (st == null) {
                        st = new MediationManagerVisitor();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public synchronized IMediationManager getMediationManager() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("mediation_manager", "mediation_manager");
            TTAdManager adManager = TTAdSdk.getAdManager();
            Object obj = ix;
            if (adManager != null) {
                ix = adManager.getExtra(null, bundle);
            }
            if (ix == null) {
                return null;
            }
            if (this.l == null) {
                this.l = new ix(ek.st(ix));
            } else if (obj != ix) {
                this.l.st(ek.st(ix));
            }
            return this.l;
        } catch (Throwable th) {
            throw th;
        }
    }
}
