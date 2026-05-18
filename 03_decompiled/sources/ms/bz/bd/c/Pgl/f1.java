package ms.bz.bd.c.Pgl;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class f1 implements IInterface {
    public IBinder st;

    public f1(IBinder iBinder) {
        this.st = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.st;
    }
}
