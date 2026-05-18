package cn.fly.tools.b;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.a.l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import com.igexin.push.g.s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    static volatile IBinder f1468a = null;
    private static volatile int b = Integer.MIN_VALUE;
    private static volatile int c = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:13:0x003d, B:15:0x0043, B:18:0x0049, B:27:0x005c, B:29:0x0062, B:30:0x0066, B:6:0x0014, B:8:0x002c, B:10:0x0032, B:19:0x0039), top: B:2:0x000e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:13:0x003d, B:15:0x0043, B:18:0x0049, B:27:0x005c, B:29:0x0062, B:30:0x0066, B:6:0x0014, B:8:0x002c, B:10:0x0032, B:19:0x0039), top: B:2:0x000e, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set<java.lang.String> a(android.content.Context r4, int r5) {
        /*
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "M-H-XPL-1"
            r0.<init>(r1)
            r0.start()
            r1 = 1
            r2 = 18
            r3 = 0
            if (r5 == r1) goto L39
            r1 = 4
            if (r5 == r1) goto L14
            goto L3d
        L14:
            java.lang.String r5 = "005LegMg@ejheeh"
            java.lang.String r5 = cn.fly.commons.a.l.a(r5)     // Catch: java.lang.Throwable -> L37
            cn.fly.tools.b.c r1 = cn.fly.tools.b.c.a(r4)     // Catch: java.lang.Throwable -> L37
            cn.fly.tools.b.a r1 = r1.d()     // Catch: java.lang.Throwable -> L37
            java.lang.String r1 = r1.p()     // Catch: java.lang.Throwable -> L37
            boolean r5 = r5.equalsIgnoreCase(r1)     // Catch: java.lang.Throwable -> L37
            if (r5 != 0) goto L3d
            boolean r5 = a()     // Catch: java.lang.Throwable -> L37
            if (r5 == 0) goto L3d
            java.util.Set r3 = a(r4, r0)     // Catch: java.lang.Throwable -> L37
            goto L3d
        L37:
            r4 = move-exception
            goto L55
        L39:
            java.util.Set r3 = a(r4, r1, r0)     // Catch: java.lang.Throwable -> L37
        L3d:
            int r4 = cn.fly.tools.utils.DH.SyncMtd.getOSVersionIntForFly()     // Catch: java.lang.Throwable -> L47
            if (r4 < r2) goto L49
            r0.quitSafely()     // Catch: java.lang.Throwable -> L47
            goto L69
        L47:
            r4 = move-exception
            goto L4d
        L49:
            r0.quit()     // Catch: java.lang.Throwable -> L47
            goto L69
        L4d:
            cn.fly.tools.log.NLog r5 = cn.fly.tools.FlyLog.getInstance()
            r5.d(r4)
            goto L69
        L55:
            cn.fly.tools.log.NLog r5 = cn.fly.tools.FlyLog.getInstance()     // Catch: java.lang.Throwable -> L6a
            r5.d(r4)     // Catch: java.lang.Throwable -> L6a
            int r4 = cn.fly.tools.utils.DH.SyncMtd.getOSVersionIntForFly()     // Catch: java.lang.Throwable -> L47
            if (r4 < r2) goto L66
            r0.quitSafely()     // Catch: java.lang.Throwable -> L47
            goto L69
        L66:
            r0.quit()     // Catch: java.lang.Throwable -> L47
        L69:
            return r3
        L6a:
            r4 = move-exception
            int r5 = cn.fly.tools.utils.DH.SyncMtd.getOSVersionIntForFly()     // Catch: java.lang.Throwable -> L75
            if (r5 < r2) goto L77
            r0.quitSafely()     // Catch: java.lang.Throwable -> L75
            goto L82
        L75:
            r5 = move-exception
            goto L7b
        L77:
            r0.quit()     // Catch: java.lang.Throwable -> L75
            goto L82
        L7b:
            cn.fly.tools.log.NLog r0 = cn.fly.tools.FlyLog.getInstance()
            r0.d(r5)
        L82:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.b.j.a(android.content.Context, int):java.util.Set");
    }

    private static Parcelable.Creator<?> b() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(l.a("030ef7edekelejedem?d elFfjgfjJem0kQegemhmQed)fiGeRfk)gYff5fQfgel")), l.a("007Zfehkhjgegdhihk"));
    }

    private static int c() {
        if (c != Integer.MIN_VALUE) {
            return c;
        }
        if (DH.SyncMtd.getOSVersionIntForFly() < 17) {
            return 0;
        }
        try {
            int intValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(l.a("021ef=edekelejedemelgjemflgj5g]ekgl<efXedBhg")), l.a("009Mfk'gj;flgj5g9ekffed"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
            c = intValue;
            return intValue;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0;
        }
    }

    public static Set<String> a(Context context, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (cn.fly.commons.e.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, l.a("002Iej1f") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                a(context, l.a("007ked@fiYeRfk6g"), new String[]{l.a("004h4ejgj=j"), "packages"}, file2, file3, file4, handlerThread);
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, s.b);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        String a2 = l.a("008ked;fi)ePfk7gl");
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            String trim = readLine.trim();
                            if (trim.length() > a2.length() && trim.substring(0, a2.length()).equalsIgnoreCase(a2)) {
                                String trim2 = trim.substring(a2.length()).trim();
                                if (!TextUtils.isEmpty(trim2)) {
                                    hashSet.add(trim2);
                                }
                            }
                        }
                        C1257r.a(bufferedReader, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        return hashSet;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        C1257r.a(bufferedReader2, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        throw th;
                    }
                }
                C1257r.a(null, null, null);
                file2.delete();
                file3.delete();
                file4.delete();
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    public static Set<String> a(Context context, boolean z, HandlerThread handlerThread) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (cn.fly.commons.e.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, l.a("002Kej8f") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, NotificationCompat.CATEGORY_ERROR + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z) {
                    a(context, l.a("007ked@fi5e,fkLg"), new String[]{l.a("016%efehHgNekfdil8edjZejeeejTjAej)g%gj"), "-a", l.a("026ef.edekelejedemej!fjgfj1emZedj(ejelHf7emidgefffh"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    a(context, l.a("007kedOfi>eIfkKg"), new String[]{l.a("016<efehJg$ekfdilIedj3ejeeejJj=ej,g9gj"), "-a", l.a("026efNedekelejedemejJfjgfjHemXedjLejel2f emidgefffh"), "-c", l.a("032efEedekelejedemej7fjgfj]em3dejg]fkelekfdemgfgeflfhfeglhjhk"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, s.b);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader);
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamReader = null;
                    }
                    try {
                        String a2 = l.a("012kedDfi:e?fk$g6fhPe3egFg<jj");
                        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                            String trim = readLine.trim();
                            if (trim.length() > a2.length() && trim.substring(0, a2.length()).equalsIgnoreCase(a2)) {
                                String trim2 = trim.substring(a2.length()).trim();
                                if (!TextUtils.isEmpty(trim2)) {
                                    hashSet.add(trim2);
                                }
                            }
                        }
                        C1257r.a(bufferedReader, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        return hashSet;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        C1257r.a(bufferedReader2, inputStreamReader, fileInputStream);
                        file2.delete();
                        file3.delete();
                        file4.delete();
                        throw th;
                    }
                }
                C1257r.a(null, null, null);
                file2.delete();
                file3.delete();
                file4.delete();
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    private static int a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object a2;
        FileOutputStream fileOutputStream3;
        FileOutputStream fileOutputStream4;
        FileOutputStream fileOutputStream5 = null;
        try {
            IBinder iBinder = (IBinder) cn.fly.tools.a.f.a(context).a(l.a("025efWedekelejedemelgjemfm<gHekeeej3dg^idRefeUfk=g2ek"), (Object) null, l.a("010+fkSgj:fm:g.ekeeej!dg"), new Class[]{String.class}, new Object[]{str}, IBinder.class, (Class<?>) null);
            if (iBinder == null || (a2 = cn.fly.tools.a.f.a(context).a(l.a("024ef+edekelejedemelgjemfmYighh6fe*ehh*ggAed,fi"))) == null) {
                C1257r.a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream6 = new FileOutputStream(file);
            try {
                fileOutputStream3 = new FileOutputStream(file2);
                try {
                    fileOutputStream4 = new FileOutputStream(file3);
                    try {
                        fileOutputStream = fileOutputStream4;
                        fileOutputStream2 = fileOutputStream3;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream4;
                        fileOutputStream2 = fileOutputStream3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = fileOutputStream3;
                    fileOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
            try {
                cn.fly.tools.a.f.a(context).a(IBinder.class, iBinder, l.a("012-gj4ighh_feelegeg.efAed"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(l.a("024ef,edekelejedemelgjemfm6ighhXfeNehh=gg^ed.fi")), ResultReceiver.class}, new Object[]{fileOutputStream6.getFD(), fileOutputStream3.getFD(), fileOutputStream4.getFD(), strArr, a2, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Class<?>) null, (Class<?>) null);
                C1257r.a(fileOutputStream6, fileOutputStream2, fileOutputStream);
                return 0;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream5 = fileOutputStream6;
                C1257r.a(fileOutputStream5, fileOutputStream2, fileOutputStream);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
    }

    public static Object a(Context context, String str, int i) throws Throwable {
        return a(context, str, i, c(), a(context));
    }

    private static Object a(Context context, String str, int i, int i2, int i3) throws Throwable {
        if (DH.SyncMtd.getOSVersionInt() < 23) {
            return null;
        }
        if (f1468a == null) {
            f1468a = (IBinder) cn.fly.tools.a.f.a(context).a(l.a("025ef;edekelejedemelgjemfmTgAekeeej@dg)id%efeIfk;gYek"), (Object) null, l.a("010[fk gjPfmSgFekeeejEdg"), new Class[]{String.class}, new Object[]{l.a("007ked,fi0eJfk4g")}, IBinder.class, (Class<?>) null);
        }
        if (f1468a == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(l.a("034efKedekelejedem]d$elSfjgfj3em'kKegemffhm;edKfiAeLfk%g+id)efe@fkKgDek"));
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeInt(i2);
            f1468a.transact(i3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readTypedObject(b());
        } finally {
            obtain2.recycle();
            obtain.recycle();
            cn.fly.tools.a.f.a(context).b(context);
        }
    }

    private static int a(Context context) throws Throwable {
        if (b != Integer.MIN_VALUE) {
            return b;
        }
        try {
            b = ((Integer) cn.fly.tools.a.f.a(context).a(l.a("034ef]edekelejedem0d5el(fjgfjFem(k;egemffhmCed1fi:e?fk!g;idCefeYfk7gCek") + "$" + l.a("004Nfm6jAehgg"), l.a("026Fgdhkgefhfmgefegdffhifheifk]gjBhm_edAfiDePfk9gNff<f,fgel"), null, Integer.TYPE, 3)).intValue();
            return b;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return b;
        }
    }

    public static boolean a() {
        try {
            if (!l.a("006i$ehEe%ghUgPej").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly())) {
                return true;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final int[] iArr = new int[1];
            DH.requester(FlySDK.getContext()).getHmOsDetailedVer().request(new DH.DHResponder() { // from class: cn.fly.tools.b.j.1
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    String hmOsDetailedVer = dHResponse.getHmOsDetailedVer();
                    if (hmOsDetailedVer == null) {
                        hmOsDetailedVer = "";
                    }
                    iArr[0] = "3.0.0.200".compareTo(hmOsDetailedVer);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return iArr[0] > 0;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return true;
        }
    }
}
