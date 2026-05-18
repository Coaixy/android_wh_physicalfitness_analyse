package com.igexin.push.g;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import android.util.Base64;
import com.getui.gtc.base.GtcProvider;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static int f6299a = Integer.MIN_VALUE;
    private static String b = "GT_PM";
    private static Object c;

    private static int a() {
        int i = f6299a;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (GtcProvider.context() != null) {
            try {
                Class<?> cls = Class.forName(new String(Base64.decode("YW5kcm9pZC5vcy5Vc2VySGFuZGxl", 0)));
                Method declaredMethod = cls.getDeclaredMethod(new String(Base64.decode("Z2V0VXNlcklk", 0)), Integer.TYPE);
                declaredMethod.setAccessible(true);
                int intValue = ((Integer) declaredMethod.invoke(cls, Integer.valueOf(Process.myUid()))).intValue();
                f6299a = intValue;
                return intValue;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return 0;
    }

    private static PackageInfo a(Object obj, String str, int i) {
        try {
            IBinder asBinder = ((IInterface) obj).asBinder();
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
            com.igexin.c.a.c.a.a(th2);
        }
        return r0;
    }

    public static PackageInfo a(String str, int i) throws PackageManager.NameNotFoundException {
        PackageInfo a2 = a(str, i, a());
        if (a2 != null) {
            return a2;
        }
        throw new PackageManager.NameNotFoundException(str + " not found");
    }

    private static PackageInfo a(String str, int i, int i2) {
        try {
            if (c == null) {
                c = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=", 0))).getMethod(new String(Base64.decode("Z2V0UGFja2FnZU1hbmFnZXI=", 0)), null).invoke(null, null);
            }
            if (Build.VERSION.SDK_INT >= 33) {
                return a(c, str, i);
            }
            String str2 = new String(Base64.decode("Z2V0UGFja2FnZUluZm8=", 0));
            Class<?> cls = c.getClass();
            Class cls2 = Integer.TYPE;
            return (PackageInfo) cls.getMethod(str2, String.class, cls2, cls2).invoke(c, str, Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }
}
