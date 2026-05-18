package com.byazt.wax;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.nax.st;
import com.byazt.wax.c;
import com.byazt.wax.iy;

@com.byazt.od.st(st = {0, 1, 201, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends l<com.byazt.nax.st> {
    public final Context st;

    public re(Context context) {
        super("com.coolpad.deviceidsupport");
        this.st = context;
    }

    @Override // com.byazt.wax.l, com.byazt.wax.iy
    public /* bridge */ /* synthetic */ boolean ix(Context context) {
        return super.ix(context);
    }

    @Override // com.byazt.wax.l, com.byazt.wax.iy
    public iy.st l(Context context) {
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "coolos.oaid");
            if (!TextUtils.isEmpty(string)) {
                iy.st stVar = new iy.st();
                stVar.ix = string;
                return stVar;
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        return super.l(context);
    }

    @Override // com.byazt.wax.l
    public c.ix<com.byazt.nax.st, String> st() {
        return new c.ix<com.byazt.nax.st, String>() { // from class: com.byazt.wax.re.1
            @Override // com.byazt.wax.c.ix
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public com.byazt.nax.st ix(IBinder iBinder) {
                return st.AbstractBinderC0232st.st(iBinder);
            }

            @Override // com.byazt.wax.c.ix
            public String st(com.byazt.nax.st stVar) throws Exception {
                if (stVar == null) {
                    return null;
                }
                return stVar.ix(re.this.st.getPackageName());
            }
        };
    }

    @Override // com.byazt.wax.l
    public Intent st(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        return intent;
    }
}
