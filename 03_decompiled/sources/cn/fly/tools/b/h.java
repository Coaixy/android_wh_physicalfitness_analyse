package cn.fly.tools.b;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.a.l;
import cn.fly.commons.n;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class h {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f1392a;

        public a(Object obj) {
            this.f1392a = obj;
        }

        private long l() {
            if (DH.SyncMtd.getOSVersionIntForFly() < 17) {
                return -1L;
            }
            try {
                long longValue = ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, "getElapsedRealtimeNanos", -1L, new Object[0])).longValue();
                long millis = TimeUnit.NANOSECONDS.toMillis(SystemClock.elapsedRealtimeNanos() - longValue);
                if (millis < 0) {
                    return -1L;
                }
                return millis;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return -1L;
            }
        }

        public float a() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("011Xch(dg6db]aaRbebhXba'ca"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public double b() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("011Nch3dgOdc[bg-bg2g*bebaGd"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public double c() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("012Qch_dgQdcbi8cOchbgWg9bebaId"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public long d() {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("007AchEdgSdabgbd8d"), 0L, new Object[0])).longValue();
        }

        public String e() {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("0119ch>dgBejbhbibbbgba-d9bh"), null, new Object[0]);
        }

        public double f() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("011?ch)dg0dbDegNbg@gBbebaDd"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public float g() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("010^chQdg dhAdbKbhbg7c)ch"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public float h() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("008RchHdgXcj)hddRba"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public boolean i() {
            if (DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("019fbJdgeiSd4bhJg:bg-abe<db1aaIbebhGbaFca"), Boolean.FALSE, new Object[0])).booleanValue();
            }
            return false;
        }

        public float j() {
            if (DH.SyncMtd.getOSVersionIntForFly() >= 26) {
                return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.f1392a, n.a("025QchJdgXeiNdAbh4gEbgAabeGdbFaaIbebh8ba_cafaXdgdKbhdg"), Float.valueOf(0.0f), new Object[0])).floatValue();
            }
            return 0.0f;
        }

        public long k() {
            long d = d();
            try {
                long l = l();
                if (l == -1) {
                    return d;
                }
                long caliSysTime = ResHelper.getCaliSysTime() - l;
                return Math.abs(caliSysTime - d) > 600000 ? caliSysTime : d;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return d;
            }
        }

        public float a(Object obj) {
            if (obj != null) {
                try {
                    return ((Float) ReflectHelper.invokeInstanceMethod(this.f1392a, n.a("010Ibabgdg!gbcadOdabi"), new Object[]{obj}, new Class[]{Class.forName(n.a("025bc5babhbibgbabj,eEbi abgZbgbiMcRbjdcbi_abg2bgbi4c"))})).floatValue();
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
            return 0.0f;
        }
    }

    public static Object a(Context context, String str) throws Throwable {
        int i;
        Object a2;
        Parcel parcel;
        Parcel parcel2;
        int i2;
        String attributionTag;
        if (!cn.fly.commons.e.f() || !cn.fly.tools.utils.e.a().a(str) || DH.SyncMtd.getOSVersionIntForFly() < 23) {
            return null;
        }
        cn.fly.tools.a.f a3 = cn.fly.tools.a.f.a(context);
        if (DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            Object a4 = a3.a(n.a("036bc;babhbibgbabj=e'bi;abg=bgbi1c3bjdc@b.dg:g'dcbiQabgTbgbiIcSehOdTbcbeBd^dgOg") + "$" + n.a("007NdhbebgKeZba^d2bh"));
            if (a4 != null) {
                i = 0;
                a2 = a3.a(n.a("036bc6babhbibgbabj9e*biMabgKbgbiZcSbjdc4b@dgLgTdcbi:abgObgbiVcCeh+dEbcbe[d6dgZg") + "$" + n.a("007(dhbebg+eIba(d7bh"), a4, n.a("005RddbebgIe?ba"), (Class[]) null, (Object[]) null, (Class<?>) a3.b(n.a("036bcLbabhbibgbabj:eIbi1abg@bgbi4cTbjdcDb$dg=gSdcbiNabg_bgbiYc@eh:dXbcbe,d,dgCg")), (Class) null);
            } else {
                i = 0;
                a2 = null;
            }
        } else {
            i = 0;
            a2 = a3.a(n.a("032bcWbabhbibgbabj]eEbi>abg9bgbi6c[bjdcbi5abgYbgbiDc7eh8d:bcbe(dYdg g"), (Object) null, n.a("028aYbh2dbgdBeabhbibddjGdhYbhEdabgd@baejbhbibbbgbaTd$bh"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, (Class<?>) a3.b(n.a("036bc7babhbibgbabj2eDbi2abgNbgbiZcAbjdcPb?dgJg1dcbiEabgPbgbi1cPeh^d:bcbe_dFdg2g")), (Class) null);
        }
        String str2 = n.a("033bc6babhbibgbabjBeLbi>abgBbgbi<c!bjccdcbiRabg@bgbi?c^fa+bcb_ch7dDbh") + "$" + n.a("004[cjXgAbedd");
        String a5 = n.a("027Zdaehdbcecjdbcbdaccefcebfch0dg@dcIbBdgGg6dcbi1abg6bgbiSc");
        Class<?> cls = Integer.TYPE;
        int intValue = ((Integer) a3.a(str2, a5, null, cls, -1)).intValue();
        IBinder iBinder = (IBinder) a3.a(n.a("025bc6babhbibgbabjbidgbjcj1d,bhbbbgKad)fa4bcb*ch?dXbh"), (Object) null, n.a("010!ch-dg]cj0d3bhbbbgRad"), new Class[]{String.class}, new Object[]{n.a("008e)bi5abgUbgbi^c")}, IBinder.class, (Class<?>) null);
        if (a2 == null || iBinder == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(n.a("033bc babhbibgbabjYe*biSabg$bgbiCc?bjccdcbiWabg.bgbi$cQfaIbcbPchPd,bh"));
            if (DH.SyncMtd.getOSVersionIntForFly() >= 31) {
                obtain.writeString(str);
                i2 = i;
                obtain.writeTypedObject((Parcelable) a2, i2);
                parcel = obtain2;
                parcel2 = obtain;
            } else {
                i2 = i;
                obtain.writeInt(1);
                Class<?> cls2 = a2.getClass();
                Object obj = a2;
                parcel = obtain2;
                parcel2 = obtain;
                try {
                    a3.a(cls2, obj, n.a("013Fdebhbg!gd7dabiej^b3bh@ade"), new Class[]{Parcel.class, cls}, new Object[]{obtain, Integer.valueOf(i2)}, (Class<?>) null, (Class<?>) null);
                } catch (Throwable th) {
                    th = th;
                    cn.fly.tools.a.f.a(context).b(context);
                    parcel.recycle();
                    parcel2.recycle();
                    throw th;
                }
            }
            parcel2.writeString(context.getPackageName());
            if (DH.SyncMtd.getOSVersionIntForFly() >= 30) {
                attributionTag = context.getAttributionTag();
                parcel2.writeString(attributionTag);
            }
            iBinder.transact(intValue, parcel2, parcel, i2);
            parcel.readException();
            Object readTypedObject = parcel.readTypedObject(a());
            cn.fly.tools.a.f.a(context).b(context);
            parcel.recycle();
            parcel2.recycle();
            return readTypedObject;
        } catch (Throwable th2) {
            th = th2;
            parcel = obtain2;
            parcel2 = obtain;
        }
    }

    private static Parcelable.Creator<?> a() throws Throwable {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(n.a("025bc-babhbibgbabj5eIbi$abg?bgbiIcDbjdcbi.abgUbgbiTc")), n.a("007,cbehegdbdaefeh"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r5v1, types: [cn.fly.tools.a.f] */
    public static Object a(Context context, String str, long j) throws Throwable {
        int i;
        String str2;
        ?? r3;
        Object a2;
        Context context2;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        char c;
        String attributionTag;
        Parcel parcel4;
        Object obj;
        Object a3;
        if (!cn.fly.commons.e.e() || !cn.fly.tools.utils.e.a().a(str) || DH.SyncMtd.getOSVersionIntForFly() < 23) {
            return null;
        }
        cn.fly.tools.a.f a4 = cn.fly.tools.a.f.a(context);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Object[] objArr = new Object[1];
        Class<?> b = cn.fly.tools.a.f.a(FlySDK.getContext()).b(n.a("032bc^babhbibgbabj5e+bi-abg>bgbi+cNbjdcbiFabgObgbi@cSeh.d=bcbe-dAdg_g"));
        if (DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            Object a5 = a4.a(n.a("032bc9babhbibgbabj;e_bi!abg(bgbiZc.bjdcbiWabgNbgbi3c eh7dObcbe[dBdg8g") + "$" + n.a("007MdhbebgMe'ba*dCbh"), new Class[]{Long.TYPE}, new Object[]{0L});
            if (a5 != null) {
                i = 0;
                str2 = "$";
                r3 = 31;
                a2 = a4.a(n.a("032bc(babhbibgbabj.e)bi1abgWbgbiKc_bjdcbi4abgSbgbiCc$ehSd)bcbe(dWdg_g") + "$" + n.a("007*dhbebg:e+ba,dYbh"), a5, n.a("005.ddbebgTe@ba"), (Class[]) null, (Object[]) null, b, (Class<?>) null);
            } else {
                i = 0;
                str2 = "$";
                r3 = 31;
                a2 = null;
            }
        } else {
            i = 0;
            str2 = "$";
            r3 = 31;
            a2 = a4.a(n.a("032bcRbabhbibgbabjFe2biPabgBbgbi'cUbjdcbi6abg:bgbi.c(ehPdCbcbe>dQdg0g"), (Object) null, n.a("028aWbhCdbgdWeabhbibddj1dh=bh)dabgd^baejbhbibbbgbaEdFbh"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, b, (Class<?>) null);
        }
        Object obj2 = a2;
        ?? r15 = (IBinder) a4.a(n.a("025bc)babhbibgbabjbidgbjcj+dUbhbbbgXad=faHbcb:ch]dSbh"), (Object) null, n.a("010Och[dgGcjSd3bhbbbg ad"), new Class[]{String.class}, new Object[]{n.a("008e(bi*abg(bgbi;c")}, IBinder.class, (Class<?>) null);
        if (obj2 == null || r15 == 0) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(n.a("033bc!babhbibgbabjKe'bi8abg%bgbi%cWbjccdcbi-abg;bgbiFc5faWbcbRch%d)bh"));
            try {
                if (DH.SyncMtd.getOSVersionIntForFly() >= r3) {
                    try {
                        obtain.writeString(str);
                        obtain.writeTypedObject((Parcelable) obj2, i);
                        Consumer consumer = new Consumer() { // from class: cn.fly.tools.b.h.1
                            @Override // java.util.function.Consumer
                            public void accept(Object obj3) {
                                try {
                                    objArr[0] = obj3;
                                } finally {
                                    try {
                                    } finally {
                                    }
                                }
                            }
                        };
                        Object a6 = a4.a(n.a("032bcYbabhbibgbabj+eMbi'abgIbgbi.c@bjdcbi6abgObgbiXc7faDbcb+chMd(bh") + str2 + n.a("027XgbDdg$cbbebhbh5dcg:dcbi8abgJbgbi'c_dabh_bc(dg^hCbibhBg"), new Class[]{Executor.class, Consumer.class, CancellationSignal.class}, new Object[]{Executors.newSingleThreadExecutor(), consumer, null});
                        r3 = obtain;
                        try {
                            String str3 = (String) a4.a(AppOpsManager.class, (Object) null, n.a("012g1bieh*dad.bgbb$d>bhccba"), new Class[]{Object.class}, new Object[]{consumer}, String.class, (Class<?>) null);
                            if (TextUtils.isEmpty(str3)) {
                                parcel3 = obtain2;
                            } else {
                                r3.writeStrongInterface((IInterface) a6);
                                r3.writeString(context.getPackageName());
                                attributionTag = context.getAttributionTag();
                                r3.writeString(attributionTag);
                                r3.writeString(str3);
                                parcel3 = obtain2;
                                r15.transact(((Integer) a4.a(n.a("033bcYbabhbibgbabj7eHbiYabg8bgbiFcGbjccdcbiEabgUbgbi!cSfa(bcbRchOd1bh") + str2 + n.a("004=cj$g$bedd"), n.a("030=daehdbcecjdbcbdaccefcebfch0dgIcbbebhbh,dcgTdcbiBabgSbgbiRc"), null, Integer.TYPE, -1)).intValue(), r3, parcel3, 0);
                            }
                            parcel = parcel3;
                            c = 0;
                            parcel4 = r3;
                        } catch (Throwable th) {
                            th = th;
                            obtain = obtain2;
                            context2 = context;
                            parcel = obtain;
                            parcel2 = r3;
                            parcel.recycle();
                            parcel2.recycle();
                            cn.fly.tools.a.f.a(context).b(context2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = obtain;
                        obtain = obtain2;
                    }
                } else {
                    parcel4 = obtain;
                    parcel4.writeInt(1);
                    parcel = obtain2;
                    try {
                        a4.a(obj2.getClass(), obj2, n.a("0139debhbg+gdFdabiej?bMbh^ade"), new Class[]{Parcel.class, Integer.TYPE}, new Object[]{parcel4, 0}, (Class<?>) null, (Class<?>) null);
                        HashMap hashMap = new HashMap();
                        final int identityHashCode = System.identityHashCode(hashMap);
                        try {
                            hashMap.put(n.a("017Qbi;c*dcbi-abg;bgbiCcXcbZfbcNchOd:ba"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.b.h.2
                                @Override // cn.fly.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr2) {
                                    if (objArr2 != null) {
                                        try {
                                            if (objArr2.length > 0) {
                                                FlyLog.getInstance().d("[212] oncge" + objArr2[0], new Object[0]);
                                                Object obj3 = objArr2[0];
                                                if (!(obj3 instanceof List) || ((List) obj3).size() <= 0) {
                                                    objArr[0] = objArr2[0];
                                                } else {
                                                    objArr[0] = ((List) objArr2[0]).get(r5.size() - 1);
                                                }
                                            }
                                        } finally {
                                            try {
                                            } finally {
                                            }
                                        }
                                    }
                                    return null;
                                }
                            });
                            hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.b.h.3
                                @Override // cn.fly.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr2) {
                                    if (objArr2 != null) {
                                        Object obj3 = objArr2[0];
                                        if (obj3 != null) {
                                            return Boolean.valueOf(obj3.hashCode() == identityHashCode);
                                        }
                                    }
                                    return Boolean.FALSE;
                                }
                            });
                            hashMap.put(n.a("008fb+dgKfNcbbiba+d"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.b.h.4
                                @Override // cn.fly.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr2) {
                                    return Integer.valueOf(identityHashCode);
                                }
                            });
                            obj = ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{Class.forName(n.a("033bc3babhbibgbabj>e_bi<abg,bgbi4cDbjdcbiAabg4bgbiWcAdcbgdg?gdcdHbh"))});
                        } catch (Throwable th3) {
                            FlyLog.getInstance().d(th3);
                            obj = null;
                        }
                        if (DH.SyncMtd.getOSVersionIntForFly() >= 30) {
                            a3 = a4.a(n.a("032bcEbabhbibgbabjMe(bi)abgKbgbi(c5bjdcbi8abg6bgbiEc.fa(bcb)ch9d)bh") + str2 + n.a("025$dcbi:abg2bgbiMc$dcbgdg9gdcd8bhdabh5bc?dg1hAbibh5g"), new Class[]{Class.forName(n.a("032bc+babhbibgbabjQeEbi)abg$bgbi.c_bjdcbiKabgGbgbiYc1fa0bcb7chWdObh")), Class.forName(n.a("033bcUbabhbibgbabjFeEbiRabg8bgbiYcXbjdcbi[abgCbgbiGc$dcbgdg)gdcdGbh"))}, new Object[]{DH.SyncMtd.getSystemServiceSafe(n.a("008e2biDabg bgbi3c")), obj});
                            a4.a(a3.getClass(), a3, n.a("008Vbh7dWchbgdg;gd[bh"), new Class[]{Executor.class}, new Object[]{Executors.newSingleThreadExecutor()}, (Class<?>) null, (Class<?>) null);
                        } else {
                            a3 = a4.a(n.a("032bc^babhbibgbabjQeMbiTabg=bgbi cJbjdcbiTabgXbgbiRcTfaFbcb+ch'dTbh") + str2 + n.a("017@dcbgdg0gdcd]bhdabh[bcRdgShSbibh6g"), new Class[]{Class.forName(n.a("032bc^babhbibgbabj;eMbi5abg>bgbiWcYbjdcbiWabg_bgbi@c[fa6bcbIch-dTbh")), Class.forName(n.a("033bcMbabhbibgbabj5eQbi,abgZbgbi9cLbjdcbiZabg.bgbi c(dcbgdg!gdcd'bh")), Looper.class}, new Object[]{DH.SyncMtd.getSystemServiceSafe(n.a("008eXbi5abgObgbi^c")), obj, l.a().c()});
                        }
                        parcel4.writeStrongBinder((IBinder) a3);
                        parcel4.writeInt(0);
                        parcel4.writeString(context.getPackageName());
                        int intValue = ((Integer) a4.a(n.a("033bcEbabhbibgbabjDeNbi1abg:bgbiOcHbjccdcbiBabg bgbiJc.faBbcb<chBd:bh") + str2 + n.a("004Fcj?gWbedd"), n.a("034>daehdbcecjdbcbdaccefcebfbhXdTbcbeCdKdgWg1dcbiJabgXbgbi'c?ci)h$ba+bgdHdg"), null, Integer.TYPE, -1)).intValue();
                        c = 0;
                        r15.transact(intValue, parcel4, parcel, 0);
                        parcel4 = parcel4;
                    } catch (Throwable th4) {
                        th = th4;
                        context2 = context;
                        parcel2 = parcel4;
                        parcel.recycle();
                        parcel2.recycle();
                        cn.fly.tools.a.f.a(context).b(context2);
                        throw th;
                    }
                }
                parcel.readException();
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
                Object obj3 = objArr[c];
                parcel.recycle();
                parcel4.recycle();
                cn.fly.tools.a.f.a(context).b(context);
                return obj3;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            context2 = context;
            parcel = obtain2;
            parcel2 = obtain;
        }
    }
}
