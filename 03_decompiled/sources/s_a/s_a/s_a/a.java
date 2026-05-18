package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public interface a extends IInterface {

    /* renamed from: s_a.s_a.s_a.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC1252a extends Binder implements a {

        /* renamed from: a, reason: collision with root package name */
        public static final String f12783a = s_a.s_a.s_a.c.a.a("Y29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA==");

        /* renamed from: s_a.s_a.s_a.a$a$a, reason: collision with other inner class name */
        public static class C1253a implements a {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f12785a;

            public C1253a(IBinder iBinder) {
                this.f12785a = iBinder;
            }

            @Override // s_a.s_a.s_a.a
            public String a(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1252a.f12783a);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f12785a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f12785a;
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f12783a);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C1253a(iBinder) : (a) queryLocalInterface;
        }
    }

    String a(String str, String str2, String str3);
}
