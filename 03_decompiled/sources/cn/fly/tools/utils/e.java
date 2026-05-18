package cn.fly.tools.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.GnssStatus;
import android.os.Handler;
import cn.fly.FlySDK;
import cn.fly.commons.CSCenter;
import cn.fly.commons.a.l;
import cn.fly.commons.m;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ReflectHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SuppressLint({"MissingPermission"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static e f1548a;
    private static final Object j = new Object();
    private volatile Object d;
    private volatile Class<?> f;
    private long g;
    private a h;
    private volatile Object i;
    private volatile List b = new ArrayList();
    private volatile List c = new ArrayList();
    private volatile Object e = g();

    public interface a {
        void a();
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object f() throws Throwable {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        hashMap.put(m.a("0184fmZgFkf l?hkgnYkfkSfihkgf4jfgJglRh$fe"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.2
            @Override // cn.fly.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr == null || ((Integer) objArr[0]).intValue() != 4) {
                    return null;
                }
                e.this.i();
                return null;
            }
        });
        hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.3
            @Override // cn.fly.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                if (objArr != null) {
                    Object obj = objArr[0];
                    if (obj != null) {
                        return Boolean.valueOf(obj.hashCode() == identityHashCode);
                    }
                }
                return Boolean.FALSE;
            }
        });
        hashMap.put(m.a("008jf:hkLjKgffmfe5h"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.4
            @Override // cn.fly.tools.utils.ReflectHelper.a
            public Object a(Object[] objArr) {
                return Integer.valueOf(identityHashCode);
            }
        });
        return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{Class.forName(m.a("026fgMfeflfmfkfefn?i_fm0efkIfkfm<g*fnkf!lFhkgn%kfk>fihk") + "$" + m.a("008Xhgfkhk:khgh6fl"))});
    }

    private Object g() {
        HashMap hashMap = new HashMap();
        final int identityHashCode = System.identityHashCode(hashMap);
        try {
            hashMap.put(m.a("017CfmWg7hgfm7efkSfkfm%gXgfSjfg7gl.h<fe"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.5
                @Override // cn.fly.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                FlyLog.getInstance().d("[212] oncge" + objArr[0], new Object[0]);
                                Object obj = objArr[0];
                                if (obj instanceof List) {
                                    e.this.c.addAll((List) obj);
                                } else {
                                    e.this.c.add(objArr[0]);
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                FlyLog.getInstance().d(th);
                                synchronized (e.j) {
                                    e.j.notifyAll();
                                    return null;
                                }
                            } catch (Throwable th2) {
                                synchronized (e.j) {
                                    e.j.notifyAll();
                                    throw th2;
                                }
                            }
                        }
                    }
                    e.this.j();
                    synchronized (e.j) {
                        e.j.notifyAll();
                    }
                    return null;
                }
            });
            hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.6
                @Override // cn.fly.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    Object obj;
                    FlyLog.getInstance().d("equals " + objArr, new Object[0]);
                    if (objArr == null || (obj = objArr[0]) == null) {
                        return Boolean.FALSE;
                    }
                    return Boolean.valueOf(obj.hashCode() == identityHashCode);
                }
            });
            hashMap.put(m.a("008jf9hkDj<gffmfe=h"), new ReflectHelper.a<Object[], Object>() { // from class: cn.fly.tools.utils.e.7
                @Override // cn.fly.tools.utils.ReflectHelper.a
                public Object a(Object[] objArr) {
                    FlyLog.getInstance().d(m.a("008jfChkRjZgffmfe8h"), new Object[0]);
                    return Integer.valueOf(identityHashCode);
                }
            });
            return ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{k()});
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private GnssStatus.Callback h() {
        if (DH.SyncMtd.getOSVersionIntForFly() >= 31) {
            return new GnssStatus.Callback() { // from class: cn.fly.tools.utils.e.8
                @Override // android.location.GnssStatus.Callback
                public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                    super.onSatelliteStatusChanged(gnssStatus);
                    e.this.i();
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        try {
            a aVar = this.h;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th, "%s", "[cl]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (this.e != null) {
            ReflectHelper.invokeInstanceMethod(this.d, m.a("013 fl4hRfhfmffMhJgm^lZfeAfkh)hk"), new Object[]{this.e}, new Class[]{k()}, null);
        }
    }

    private Class<?> k() {
        if (this.f == null) {
            try {
                this.f = Class.forName(m.a("033fg<feflfmfkfefn%i,fmTefk?fkfmIg)fnhgfmZefkYfkfm;gQhgfkhkAkhghNfl"));
            } catch (Throwable unused) {
            }
        }
        return this.f;
    }

    public static e a() {
        if (f1548a == null) {
            synchronized (e.class) {
                try {
                    if (f1548a == null) {
                        f1548a = new e();
                    }
                } finally {
                }
            }
        }
        return f1548a;
    }

    private Object b(String str) {
        if (DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            return cn.fly.tools.b.e.a(FlySDK.getContext()).b(str);
        }
        try {
            return cn.fly.tools.b.h.a(FlySDK.getContext(), str);
        } catch (Throwable unused) {
            return cn.fly.tools.b.e.a(FlySDK.getContext()).b(str);
        }
    }

    private void e() {
        if (cn.fly.commons.e.g()) {
            try {
                if (DH.SyncMtd.checkPermission(m.a("039fgKfeflfmfkfefn'lh4flfhfkhkhkfkfmNgCfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) {
                    if (this.d == null) {
                        this.d = DH.SyncMtd.getSystemServiceSafe(m.a("008i:fmYefkYfkfmMg"));
                    }
                    if (this.d == null) {
                        return;
                    }
                    if (DH.SyncMtd.getOSVersionIntForFly() < 31 && FlySDK.getContext().getApplicationInfo().targetSdkVersion < 31) {
                        l.a().b().post(new Runnable() { // from class: cn.fly.tools.utils.e.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    ReflectHelper.invokeInstanceMethod(e.this.d, m.a("020f7fefekfOl2hkgn(kfk!fihkhgfkhk%khghWfl"), new Object[]{e.this.f()}, new Class[]{Class.forName(m.a("026fgFfeflfmfkfefn_i5fm)efkYfkfm0g+fnkfKl=hkgnTkfkIfihk") + "$" + m.a("008Rhgfkhk?khgh(fl"))});
                                    FlyLog.getInstance().d("[212] rg < 31", new Object[0]);
                                } catch (Throwable th) {
                                    FlyLog.getInstance().d(th, "%s", "[cl]");
                                }
                            }
                        });
                    } else if (DH.SyncMtd.getOSVersionIntForFly() >= 31) {
                        ReflectHelper.invokeInstanceMethod(this.d, m.a("026=fl1hLglfkhk^khUflkfNgOhkhkgnQkfk4fihkgf8fiiWhh[fe8gj"), new Object[]{h(), l.a().b()}, new Class[]{GnssStatus.Callback.class, Handler.class});
                        FlyLog.getInstance().d("[212] rg >= 31", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th, "%s", "[212]");
            }
        }
    }

    public Object c() {
        return b(m.a("003 gl0l+hk"));
    }

    private void b(Context context, String str, long j2) {
        if (cn.fly.commons.e.e()) {
            try {
                cn.fly.tools.b.e.a(context).a(str, 1000L, 0.0f, this.e);
                j.wait(j2);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            j();
        }
    }

    public void a(a aVar) {
        this.h = aVar;
        e();
    }

    public List a(Context context, int i, int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (CSCenter.getInstance().isLocationDataEnable()) {
            arrayList.addAll(a(z2));
            if (arrayList.isEmpty()) {
                synchronized (j) {
                    try {
                        arrayList.addAll(a(z2));
                        if (arrayList.isEmpty()) {
                            arrayList.addAll(a(context, i, i2, z));
                        }
                    } finally {
                    }
                }
            }
        } else {
            arrayList.add(CSCenter.getInstance().getLocation());
        }
        return arrayList;
    }

    public Object b() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008d A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0005, B:5:0x0011, B:8:0x0077, B:11:0x0081, B:13:0x008d, B:14:0x0092, B:16:0x009a, B:18:0x00a6, B:19:0x00ab, B:21:0x00b3, B:23:0x00bb, B:24:0x00c0, B:26:0x00c8, B:27:0x00ce, B:29:0x00d4, B:32:0x00da, B:37:0x0107, B:40:0x0021, B:42:0x0025, B:43:0x0031, B:46:0x0037, B:47:0x0039, B:58:0x0114, B:60:0x003c, B:62:0x004a, B:50:0x005c, B:52:0x006a, B:53:0x0076), top: B:2:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0005, B:5:0x0011, B:8:0x0077, B:11:0x0081, B:13:0x008d, B:14:0x0092, B:16:0x009a, B:18:0x00a6, B:19:0x00ab, B:21:0x00b3, B:23:0x00bb, B:24:0x00c0, B:26:0x00c8, B:27:0x00ce, B:29:0x00d4, B:32:0x00da, B:37:0x0107, B:40:0x0021, B:42:0x0025, B:43:0x0031, B:46:0x0037, B:47:0x0039, B:58:0x0114, B:60:0x003c, B:62:0x004a, B:50:0x005c, B:52:0x006a, B:53:0x0076), top: B:2:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.List a(android.content.Context r6, int r7, int r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.utils.e.a(android.content.Context, int, int, boolean):java.util.List");
    }

    private void a(Context context, String str, long j2) {
        if (DH.SyncMtd.getOSVersionIntForFly() <= 25) {
            b(context, str, j2);
            return;
        }
        try {
            Object a2 = cn.fly.tools.b.h.a(context, str, j2);
            if (a2 != null) {
                this.c.add(a2);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d("[212] cur err " + th, new Object[0]);
            b(context, str, j2);
        }
    }

    private boolean a(Object obj, String str) {
        return cn.fly.commons.e.e() && ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(obj, m.a("017AfkhkinflfmfffkfeFh9flikFgfChh>ih%fe"), Boolean.FALSE, str)).booleanValue();
    }

    private List a(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            try {
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
            if (!this.b.isEmpty() && System.currentTimeMillis() - this.g <= com.igexin.push.config.c.g) {
                for (Object obj : this.b) {
                    if (obj != null) {
                        arrayList.add(ReflectHelper.newInstance(ReflectHelper.importClass(m.a("025fgXfeflfmfkfefn9iOfm'efkOfkfmPgKfnhgfm8efk.fkfm]g")), obj));
                    }
                }
                return arrayList;
            }
        }
        this.b.clear();
        return arrayList;
    }

    public void a(Object obj) {
        if (obj != null) {
            this.i = obj;
        }
    }

    public boolean a(String str) {
        return (m.a("003%glQlJhk").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(m.a("039fgCfeflfmfkfefn0lh,flfhfkhkhkfkfmMgTfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || (m.a("007ghkQhifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(m.a("039fgUfeflfmfkfefnAlhCflfhfkhkhkfkfmRgXfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ((m.a("007ghk*hifmflgj").equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(m.a("041fgBfeflfmfkfefn6lhPflfhfkhkhkfkfmNg^fnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi"))) || (("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(m.a("039fgGfeflfmfkfefn:lh9flfhfkhkhkfkfm_gVfnhfgfgfikgngnfjiegggiikfjhgijgfhfheggijgi"))) || ("passive".equalsIgnoreCase(str) && DH.SyncMtd.checkPermission(m.a("041fgPfeflfmfkfefnRlh2flfhfkhkhkfkfm8gIfnhfgfgfikgngnfjgfijhfilgnikfjhgijgfhfheggijgi")))));
    }
}
