package com.getui.gtc.dim.e;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.util.Base64;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static int f4713a = Integer.MIN_VALUE;
    private static Object b;
    private static Method c;
    private static Method d;

    private static int a() {
        int i = f4713a;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        try {
            Class<?> cls = Class.forName(new String(Base64.decode("YW5kcm9pZC5vcy5Vc2VySGFuZGxl", 0)));
            Method declaredMethod = cls.getDeclaredMethod(new String(Base64.decode("Z2V0VXNlcklk", 0)), Integer.TYPE);
            declaredMethod.setAccessible(true);
            int intValue = ((Integer) declaredMethod.invoke(cls, Integer.valueOf(Process.myUid()))).intValue();
            f4713a = intValue;
            return intValue;
        } catch (Throwable th) {
            b.a(th);
            return 0;
        }
    }

    private static PackageInfo b(String str, int i) {
        try {
            IBinder asBinder = ((IInterface) b).asBinder();
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken(asBinder.getInterfaceDescriptor());
                obtain.writeString(str);
                obtain.writeLong(i);
                obtain.writeInt(a());
                asBinder.transact(3, obtain, obtain2, 0);
                obtain2.readException();
                r0 = obtain2.readInt() != 0 ? (PackageInfo) PackageInfo.CREATOR.createFromParcel(obtain2) : null;
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            b.a(th2);
        }
        return r0;
    }

    public static PackageInfo a(int i) {
        try {
            if (b == null) {
                b = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=", 0))).getMethod(new String(Base64.decode("Z2V0UGFja2FnZU1hbmFnZXI=", 0)), null).invoke(null, null);
            }
            if (d == null) {
                d = b.getClass().getMethod(new String(Base64.decode("Z2V0UGFja2FnZXNGb3JVaWQ=", 0)), Integer.TYPE);
            }
            String[] strArr = (String[]) d.invoke(b, Integer.valueOf(i));
            if (strArr == null || strArr.length != 1) {
                return null;
            }
            return a(strArr[0], 0);
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    public static PackageInfo a(String str, int i) throws PackageManager.NameNotFoundException {
        PackageInfo a2 = a(str, i, a());
        if (a2 != null) {
            return a2;
        }
        throw new PackageManager.NameNotFoundException(str);
    }

    private static PackageInfo a(String str, int i, int i2) {
        try {
            if (b == null) {
                b = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=", 0))).getMethod(new String(Base64.decode("Z2V0UGFja2FnZU1hbmFnZXI=", 0)), null).invoke(null, null);
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return b(str, i);
            }
            if (c == null) {
                String str2 = new String(Base64.decode("Z2V0UGFja2FnZUluZm8=", 0));
                Class<?> cls = b.getClass();
                Class cls2 = Integer.TYPE;
                c = cls.getMethod(str2, String.class, cls2, cls2);
            }
            return (PackageInfo) c.invoke(b, str, Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }
}
