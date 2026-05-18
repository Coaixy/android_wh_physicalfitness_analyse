package cn.fly.commons;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import cn.fly.tools.FlyLog;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class t extends Binder implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private CountDownLatch f1288a;
    private volatile String b;
    private volatile boolean c = false;
    private final String d;

    public t() {
        String a2 = n.a("043a+bibdbj)fLbg@f%biZcNbibhbj aeObibebadg7dCbhbbbgSad>bjbiPb;bgbabjccefdbccdjcb$beeKdh7ba)cf");
        this.d = a2;
        attachInterface(this, a2);
    }

    public void a(int i, long j, boolean z, float f, double d, String str) {
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public boolean b() {
        return this.c;
    }

    @Override // android.os.Binder, android.os.IBinder
    public String getInterfaceDescriptor() {
        return this.d;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(this.d);
            a(parcel.readInt(), parcel.readLong(), parcel.readInt() > 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
        } else {
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(this.d);
                return true;
            }
            parcel.enforceInterface(this.d);
            a(parcel.readInt(), parcel.readInt() > 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
        }
        parcel2.writeNoException();
        return true;
    }

    public String a() {
        return this.b;
    }

    public t a(CountDownLatch countDownLatch) {
        this.f1288a = countDownLatch;
        return this;
    }

    public void a(int i, Bundle bundle) {
        try {
            if (bundle.containsKey(n.a("010:biTbLbfbgbabfcd<ebKch"))) {
                this.b = bundle.getString(n.a("010SbiXbBbfbgbabfcd;eb1ch"));
            } else if (bundle.containsKey(n.a("017,bi;b+bfbgbabf0e;bgbdbg=g_bfdg<gbgd"))) {
                this.c = bundle.getBoolean(n.a("017Wbi<b,bfbgbabfGe3bgbdbgCgXbfdg.gbgd"));
            }
            CountDownLatch countDownLatch = this.f1288a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
