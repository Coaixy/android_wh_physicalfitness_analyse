package com.xiaomi.onetrack.util.oaid.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface d extends IInterface {

    public static abstract class a extends Binder implements d {

        /* renamed from: com.xiaomi.onetrack.util.oaid.a.d$a$a, reason: collision with other inner class name */
        public static class C1171a implements d {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f11995a;

            public C1171a(IBinder iBinder) {
                this.f11995a = iBinder;
            }

            public String a(String str, String str2, String str3) {
                String str4;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{5, 13, 92, Ascii.US, 88, 87, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, Ascii.SYN, 7, 95, 88, 84, Ascii.FS, 40, 42, 66, 85, 89, 47, 34}, "fb1102"));
                        obtain.writeString(str);
                        obtain.writeString(str2);
                        obtain.writeString(str3);
                        this.f11995a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        str4 = obtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        obtain.recycle();
                        obtain2.recycle();
                        str4 = null;
                    }
                    return str4;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11995a;
            }
        }

        public static d a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(s.d(new byte[]{82, 12, 88, Ascii.ETB, 80, 80, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 65, 6, 91, 80, 92, Ascii.ESC, 40, 42, 66, 85, 89, 47, 117}, "1c5985"));
            return (queryLocalInterface == null || !(queryLocalInterface instanceof d)) ? new C1171a(iBinder) : (d) queryLocalInterface;
        }
    }
}
