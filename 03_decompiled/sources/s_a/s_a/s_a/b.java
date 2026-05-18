package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public interface b extends IInterface {

    public static abstract class a extends Binder implements b {

        /* renamed from: s_a.s_a.s_a.b$a$a, reason: collision with other inner class name */
        public static class C1255a implements b {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f12792a;

            public C1255a(IBinder iBinder) {
                this.f12792a = iBinder;
            }

            @Override // s_a.s_a.s_a.b
            public String a(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.oplus.stdid.IStdID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f12792a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f12792a;
            }
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C1255a(iBinder) : (b) queryLocalInterface;
        }
    }

    String a(String str, String str2, String str3);
}
