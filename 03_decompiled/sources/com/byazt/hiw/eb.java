package com.byazt.hiw;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.byazt.hiw.re;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 465, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class eb implements re.st {
    public static volatile Object ix;
    public static volatile IBinder st;

    @com.byazt.od.st(st = {0, 1, 465, 789})
    public static class ix extends ResultReceiver {
        public st st;

        public ix(st stVar) {
            super(null);
            this.st = stVar;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
        }
    }

    public interface st {
    }

    private static void ix(String str, int i) {
        if (str == null) {
            return;
        }
        String ix2 = com.byazt.flx.l.ix(str, i);
        String eb = com.byazt.flx.l.eb(str, i);
        st(ix2, eb);
        st(Zeus.getAppApplication().getPackageName(), eb, com.byazt.hiw.ix.st());
    }

    private static void l(String str, String str2, String str3) {
        if (ix == null || str == null || str2 == null || str3 == null) {
            return;
        }
        st(ix, "notifyDexLoad", new Object[]{str, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(str2), str3}, new Class[]{String.class, List.class, List.class, String.class});
    }

    private static String[] st(String... strArr) {
        return strArr;
    }

    @Override // com.byazt.hiw.re.st
    public boolean st(String str, int i) {
        st();
        ix(str, i);
        boolean st2 = st("speed", str, i);
        l(str, i);
        return st2;
    }

    private static void l(String str, int i) {
        if (str == null) {
            return;
        }
        ix(com.byazt.flx.l.mi(str, i), com.byazt.flx.l.re(str, i));
        ix(com.byazt.flx.l.eb(str, i));
        ix();
    }

    private static void st() {
        PackageManager packageManager;
        Field st2;
        IBinder asBinder;
        if (st == null && (st2 = st((packageManager = Zeus.getAppApplication().getPackageManager()), "mPM")) != null) {
            Object st3 = st(st2, packageManager);
            ix = st3;
            if ((st3 instanceof IInterface) && (asBinder = ((IInterface) ix).asBinder()) != null) {
                st = asBinder;
            }
        }
    }

    private static void ix(String str, String str2, String str3) {
        if (ix == null || str == null || str2 == null || str3 == null) {
            return;
        }
        st(ix, "notifyDexLoad", new Object[]{str, Collections.singletonMap(str2, "PCL[]"), str3}, new Class[]{String.class, Map.class, String.class});
    }

    private static void ix() {
        st(l(), (st) null);
    }

    private static void ix(String str, String str2) {
        try {
            com.byazt.qi.mi.st(str, str2);
        } catch (Exception unused) {
        }
    }

    private static String[] l() {
        return st("reconcile-secondary-dex-files", Zeus.getAppApplication().getPackageName());
    }

    private static void ix(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private static boolean st(String str, String str2, int i) {
        String eb = com.byazt.flx.l.eb(str2, i);
        String str3 = com.byazt.flx.l.dm(str2, i) + File.separator + com.byazt.hiw.ix.st(eb);
        for (int i2 = 1; i2 <= 3; i2++) {
            st(st(str), (st) null);
            if (com.byazt.hiw.ix.st(str3)) {
                return true;
            }
        }
        return false;
    }

    private static void st(String str, String str2, String str3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 30) {
            ix(str, str2, str3);
        } else if (i == 29) {
            l(str, str2, str3);
        }
    }

    private static void st(String[] strArr, st stVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        obtain.writeFileDescriptor(FileDescriptor.in);
        obtain.writeFileDescriptor(FileDescriptor.out);
        obtain.writeFileDescriptor(FileDescriptor.err);
        obtain.writeStringArray(strArr);
        obtain.writeStrongBinder(null);
        new ix(stVar).writeToParcel(obtain, 0);
        try {
            st.transact(1598246212, obtain, obtain2, 0);
            obtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            obtain.recycle();
            obtain2.recycle();
            throw th;
        }
        obtain.recycle();
        obtain2.recycle();
    }

    private static String[] st(String str) {
        return st("compile", "-m", str, "-f", "--secondary-dex", Zeus.getAppApplication().getPackageName());
    }

    private static void st(String str, String str2) {
        try {
            com.byazt.qi.dm.st(str, str2);
        } catch (Exception unused) {
        }
    }

    public static Field st(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return st(obj.getClass(), str);
    }

    public static Field st(Class<?> cls, String str) {
        return FieldUtils.getField(cls, str);
    }

    public static Object st(Field field, Object obj) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            Object obj2 = field.get(obj);
            field.setAccessible(false);
            return obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object st(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        try {
            return MethodUtils.invokeMethod(obj, str, objArr, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
