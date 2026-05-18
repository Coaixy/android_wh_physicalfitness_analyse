package com.xiaomi.onetrack.util.oaid.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface b extends IInterface {

    public static final class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private IBinder f11993a;

        public a(IBinder iBinder) {
            this.f11993a = iBinder;
        }

        @Override // com.xiaomi.onetrack.util.oaid.a.b
        public String a() {
            String str;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(s.d(new byte[]{91, 90, 11, 75, Ascii.SYN, 95, 5, 12, 65, Ascii.RS, 88, Ascii.SYN, 93, 91, 2, 0, Ascii.NAK, 89, 2, 0, Ascii.FS, 81, 94, 2, 84, Ascii.ESC, 41, Ascii.NAK, 6, 94, 37, 0, 68, 89, 84, 3, 113, 81, 3, 11, Ascii.ETB, 89, 7, 12, 87, 66, 100, 3, 74, 67, 15, 6, 6}, "85fec0"));
                this.f11993a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readString();
            } catch (Throwable th) {
                obtain.recycle();
                obtain2.recycle();
                th.printStackTrace();
                str = null;
            }
            obtain.recycle();
            obtain2.recycle();
            return str;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f11993a;
        }

        @Override // com.xiaomi.onetrack.util.oaid.a.b
        public boolean b() {
            boolean z = false;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(s.d(new byte[]{5, 91, 91, Ascii.RS, Ascii.ETB, 9, 5, 12, 65, Ascii.RS, 88, Ascii.SYN, 3, 90, 82, 85, Ascii.DC4, 15, 2, 0, Ascii.FS, 81, 94, 2, 10, 26, 121, SignedBytes.MAX_POWER_OF_TWO, 7, 8, 37, 0, 68, 89, 84, 3, 47, 80, 83, 94, Ascii.SYN, 15, 7, 12, 87, 66, 100, 3, Ascii.DC4, 66, 95, 83, 7}, "f460bf"));
                this.f11993a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() == 0) {
                    z = true;
                }
            } catch (Throwable unused) {
                obtain.recycle();
                obtain2.recycle();
            }
            obtain.recycle();
            obtain2.recycle();
            return z;
        }
    }

    String a();

    boolean b();
}
