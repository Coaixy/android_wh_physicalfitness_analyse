package com.xiaomi.onetrack.util.oaid.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface f extends IInterface {

    public static class a implements f {

        /* renamed from: a, reason: collision with root package name */
        private IBinder f11997a;

        public a(IBinder iBinder) {
            this.f11997a = iBinder;
        }

        @Override // com.xiaomi.onetrack.util.oaid.a.f
        public String a() {
            String str;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(s.d(new byte[]{6, 12, 8, 72, 66, 86, 12, Ascii.SYN, 71, 94, 80, 72, 4, 13, 1, Ascii.DC4, 94, 94, 5, 75, 86, 85, 65, 15, 6, 6, 12, 2, 66, 82, 19, 19, 91, 83, 82, 72, 44, 39, 0, 16, 88, 84, 4, 44, 86, 99, 82, Ascii.DC4, 19, 10, 6, 3}, "ecef17"));
                this.f11997a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readString();
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                th.printStackTrace();
                str = null;
            }
            obtain2.recycle();
            obtain.recycle();
            return str;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f11997a;
        }
    }

    public static abstract class b extends Binder implements f {
        public b() {
            attachInterface(this, s.d(new byte[]{0, 95, 9, Ascii.GS, 74, 85, 12, Ascii.SYN, 71, 94, 80, 72, 2, 94, 0, 65, 86, 93, 5, 75, 86, 85, 65, 15, 0, 85, 13, 87, 74, 81, 19, 19, 91, 83, 82, 72, 42, 116, 1, 69, 80, 87, 4, 44, 86, 99, 82, Ascii.DC4, Ascii.NAK, 89, 7, 86}, "c0d394"));
        }

        public f a(IBinder iBinder) {
            if (iBinder == null || iBinder.queryLocalInterface(s.d(new byte[]{91, 90, 92, Ascii.ETB, 16, 5, 12, Ascii.SYN, 71, 94, 80, 72, 89, 91, 85, 75, 12, 13, 5, 75, 86, 85, 65, 15, 91, 80, 88, 93, 16, 1, 19, 19, 91, 83, 82, 72, 113, 113, 84, 79, 10, 7, 4, 44, 86, 99, 82, Ascii.DC4, 78, 92, 82, 92}, "8519cd")) == null) {
                return null;
            }
            return new a(iBinder);
        }
    }

    String a();
}
