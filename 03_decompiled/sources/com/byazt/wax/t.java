package com.byazt.wax;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.byazt.nax.l;
import com.byazt.wax.c;

@com.byazt.od.st(st = {0, 1, 201, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class t extends l<com.byazt.nax.l> {
    public t() {
        super("com.zui.deviceidservice");
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.nax.l, String> st() {
        return new c.ix<com.byazt.nax.l, String>() { // from class: com.byazt.wax.t.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.nax.l ix(IBinder iBinder) {
                return l.st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.nax.l lVar) throws Exception {
                if (lVar == null) {
                    return null;
                }
                return lVar.st();
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        return intent;
    }
}
