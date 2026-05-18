package com.xiaomi.onetrack.util.oaid.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a extends IInterface {

    /* renamed from: com.xiaomi.onetrack.util.oaid.a.a$a, reason: collision with other inner class name */
    public static final class C1169a implements a {

        /* renamed from: a, reason: collision with root package name */
        private IBinder f11992a;

        public C1169a(IBinder iBinder) {
            this.f11992a = iBinder;
        }

        @Override // com.xiaomi.onetrack.util.oaid.a.a
        public String a() {
            String str;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(s.d(new byte[]{7, 94, 94, Ascii.US, 83, 66, Ascii.DC4, Ascii.SYN, Ascii.FS, 93, 68, 7, 74, 98, 70, 65, 66, 93, 4, 8, 87, 94, 67, 7, Ascii.SYN, 72, 119, 120, 118, Ascii.US, 40, 33, 91, 84, 118, 15, 0, 93, 122, 95, 70, 84, 19, 3, 83, 83, 82}, "d13121"));
                this.f11992a.transact(3, obtain, obtain2, 0);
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
            return this.f11992a;
        }
    }

    String a();
}
