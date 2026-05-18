package com.huawei.hms.hihealth;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface aabl extends IInterface {

    public static abstract class aab extends Binder implements aabl {

        /* renamed from: com.huawei.hms.hihealth.aabl$aab$aab, reason: collision with other inner class name */
        public static class C0557aab implements aabl {
            private IBinder aab;

            public C0557aab(IBinder iBinder) {
                this.aab = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.aab;
            }
        }

        public static aabl aab(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.hms.hihealth.IDataControllerManager");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof aabl)) ? new C0557aab(iBinder) : (aabl) queryLocalInterface;
        }
    }
}
