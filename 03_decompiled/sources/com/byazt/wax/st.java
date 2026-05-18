package com.byazt.wax;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.nax.k;
import com.byazt.wax.c;

@com.byazt.od.st(st = {0, 1, 201, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st extends l<com.byazt.nax.k> {
    public st() {
        super("com.asus.msa.SupplementaryDID");
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.nax.k, String> st() {
        return new c.ix<com.byazt.nax.k, String>() { // from class: com.byazt.wax.st.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.nax.k ix(IBinder iBinder) {
                return k.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.nax.k kVar) throws Exception {
                if (kVar == null) {
                    return null;
                }
                return kVar.l();
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.asus.msa.action.ACCESS_DID");
        intent.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        return intent;
    }
}
