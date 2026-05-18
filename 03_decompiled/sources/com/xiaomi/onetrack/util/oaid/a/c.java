package com.xiaomi.onetrack.util.oaid.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface c extends IInterface {

    public static abstract class a extends Binder implements c {

        /* renamed from: com.xiaomi.onetrack.util.oaid.a.c$a$a, reason: collision with other inner class name */
        public static class C1170a implements c {

            /* renamed from: a, reason: collision with root package name */
            private IBinder f11994a;

            public C1170a(IBinder iBinder) {
                this.f11994a = iBinder;
            }

            @Override // com.xiaomi.onetrack.util.oaid.a.c
            public String a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{86, 13, 8, Ascii.GS, Ascii.EM, 69, 8, 75, 86, 85, 65, 15, 86, 7, 12, 87, 16, 85, 19, 19, 91, 83, 82, 72, 124, 38, 0, 69, 10, 83, 4, 12, 86, 121, 89, Ascii.DC2, 80, 16, 3, 82, 0, 85}, "5be3c0"));
                        this.f11994a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        return obtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }

            @Override // com.xiaomi.onetrack.util.oaid.a.c
            public String b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{7, 94, 92, 74, 77, Ascii.ETB, 8, 75, 86, 85, 65, 15, 7, 84, 88, 0, 68, 7, 19, 19, 91, 83, 82, 72, 45, 117, 84, Ascii.DC2, 94, 1, 4, 12, 86, 121, 89, Ascii.DC2, 1, 67, 87, 5, 84, 7}, "d11d7b"));
                        this.f11994a.transact(2, obtain, obtain2, 0);
                        obtain2.readException();
                        return obtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.onetrack.util.oaid.a.c
            public boolean c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                boolean z = false;
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{80, 13, 90, 72, 77, 17, 8, 75, 86, 85, 65, 15, 80, 7, 94, 2, 68, 1, 19, 19, 91, 83, 82, 72, 122, 38, 82, 16, 94, 7, 4, 12, 86, 121, 89, Ascii.DC2, 86, 16, 81, 7, 84, 1}, "3b7f7d"));
                    this.f11994a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    boolean z2 = obtain2.readInt() != 0;
                    try {
                        obtain2.recycle();
                        obtain.recycle();
                        return z2;
                    } catch (Throwable unused) {
                        z = z2;
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                } catch (Throwable unused2) {
                }
            }

            @Override // com.xiaomi.onetrack.util.oaid.a.c
            public String a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{85, 12, 15, Ascii.FS, 76, 68, 8, 75, 86, 85, 65, 15, 85, 6, 11, 86, 69, 84, 19, 19, 91, 83, 82, 72, Byte.MAX_VALUE, 39, 7, 68, 95, 82, 4, 12, 86, 121, 89, Ascii.DC2, 83, 17, 4, 83, 85, 84}, "6cb261"));
                        this.f11994a.transact(4, obtain, obtain2, 0);
                        obtain2.readException();
                        return obtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.onetrack.util.oaid.a.c
            public String b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken(s.d(new byte[]{1, 93, 15, Ascii.US, 78, Ascii.DC4, 8, 75, 86, 85, 65, 15, 1, 87, 11, 85, 71, 4, 19, 19, 91, 83, 82, 72, 43, 118, 7, 71, 93, 2, 4, 12, 86, 121, 89, Ascii.DC2, 7, SignedBytes.MAX_POWER_OF_TWO, 4, 80, 87, 4}, "b2b14a"));
                        this.f11994a.transact(5, obtain, obtain2, 0);
                        obtain2.readException();
                        return obtain2.readString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(s.d(new byte[]{81, 10, 15, Ascii.FS, 75, 69, 8, 75, 86, 85, 65, 15, 81, 0, 11, 86, 66, 85, 19, 19, 91, 83, 82, 72, 123, 33, 7, 68, 88, 83, 4, 12, 86, 121, 89, Ascii.DC2, 87, Ascii.ETB, 4, 83, 82, 85}, "2eb210"));
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new C1170a(iBinder) : (c) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String d = s.d(new byte[]{91, 93, 11, 75, 74, Ascii.SYN, 8, 75, 86, 85, 65, 15, 91, 87, 15, 1, 67, 6, 19, 19, 91, 83, 82, 72, 113, 118, 3, 19, 89, 0, 4, 12, 86, 121, 89, Ascii.DC2, 93, SignedBytes.MAX_POWER_OF_TWO, 0, 4, 83, 6}, "82fe0c");
            if (i == 1598968902) {
                parcel2.writeString(d);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(d);
                String a2 = a();
                parcel2.writeNoException();
                parcel2.writeString(a2);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(d);
                String b = b();
                parcel2.writeNoException();
                parcel2.writeString(b);
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(d);
                boolean c = c();
                parcel2.writeNoException();
                parcel2.writeInt(c ? 1 : 0);
                return true;
            }
            if (i == 4) {
                parcel.enforceInterface(d);
                String a3 = a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(a3);
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(d);
            String b2 = b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(b2);
            return true;
        }
    }

    String a();

    String a(String str);

    String b();

    String b(String str);

    boolean c();
}
