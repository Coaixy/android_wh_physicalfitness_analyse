package com.xiaomi.onetrack.util.oaid.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface e extends IInterface {

    public static abstract class a extends Binder implements e {

        /* renamed from: com.xiaomi.onetrack.util.oaid.a.e$a$a, reason: collision with other inner class name */
        public static class C1172a implements e {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f11996a;

            public C1172a(IBinder iBinder) {
                this.f11996a = iBinder;
            }

            public String a(String str, String str2, String str3) {
                String str4;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{83, 94, 85, Ascii.ETB, 94, 83, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, SignedBytes.MAX_POWER_OF_TWO, 84, 86, 80, 82, Ascii.CAN, 40, 42, 66, 85, 89, 47, 116}, "018966"));
                        obtain.writeString(str);
                        obtain.writeString(str2);
                        obtain.writeString(str3);
                        this.f11996a.transact(1, obtain, obtain2, 0);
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
                return this.f11996a;
            }
        }

        public static e a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(s.d(new byte[]{80, 14, 12, 79, 92, 80, Ascii.CAN, 17, 83, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM, 9, 67, 4, 15, 8, 80, Ascii.ESC, 40, 42, 66, 85, 89, 47, 119}, "3aaa45"));
            return (queryLocalInterface == null || !(queryLocalInterface instanceof e)) ? new C1172a(iBinder) : (e) queryLocalInterface;
        }
    }
}
