package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.byazt.hd.ax;
import com.google.common.base.Ascii;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblu implements IInterface {
    private final IBinder st;

    public pblu(IBinder iBinder) {
        this.st = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    public final String st() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            try {
                obtain.writeInterfaceToken((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "88ccbe", new byte[]{42, 53, Ascii.GS, 89, 71, 103, 50, 87, 54, 54, Utf8.REPLACEMENT_BYTE, 51, 19, Ascii.DC2, 84, 118, 40, Ascii.FS, 32, 37, 32, 57, Ascii.NAK, 89, 116, 86, 62, 15, 59, 48, 44, 51, Ascii.DC4, 62, 83, 102, 62, 11, 52, 50, 42, Utf8.REPLACEMENT_BYTE}));
                this.st.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } catch (Exception e) {
                ax.st(e);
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
