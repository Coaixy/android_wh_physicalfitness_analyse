package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.byazt.hd.ax;
import com.google.common.base.Ascii;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pbla implements IInterface {
    private final IBinder st;

    public pbla(IBinder iBinder) {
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
            obtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "90fe61", new byte[]{43, Base64.padSymbol, Ascii.CAN, 95, Ascii.FS, 41, 62, Ascii.CAN, 36, 123, 39, 34, 16, Ascii.US, 13, 35, 44, Ascii.CAN, 52, 48, 102, 51, Ascii.FS, Ascii.NAK, 5, 104, Ascii.NAK, 1, 50, 59, 12, 55, 3, Ascii.CAN, 10, 35, 19, Ascii.NAK, 50, 59, 60, 59, 19, Ascii.CAN, 12, 52, 9, Ascii.DC4, 37, 35, 33, 49, 16}));
            this.st.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            str = obtain2.readString();
        } catch (Throwable th) {
            obtain.recycle();
            obtain2.recycle();
            ax.st(th);
            str = null;
        }
        obtain.recycle();
        obtain2.recycle();
        return str;
    }
}
