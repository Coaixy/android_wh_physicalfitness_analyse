package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblb implements IInterface {
    private final IBinder st;

    public pblb(IBinder iBinder) {
        this.st = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.st;
    }

    public final String st() {
        String str;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7b1f8e", new byte[]{37, 111, 79, 92, 6, 97, 33, 80, 46, 59, 53, 97, 12, 33, Ascii.DC2, 98, 36, 79, 101, 59, 35, 110, 86, 19, Ascii.NAK, 107, 16, 106, 68, 120, 15, 68, 75, Ascii.SYN, 38, 123, 48, 79, 73, 56, 50, 101, 80, Ascii.DC4, 6, 113, 49}));
            this.st.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            str = obtain2.readString();
        } catch (Throwable unused) {
            obtain.recycle();
            obtain2.recycle();
            str = null;
        }
        obtain.recycle();
        obtain2.recycle();
        return str;
    }
}
