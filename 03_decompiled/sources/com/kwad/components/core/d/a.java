package com.kwad.components.core.d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.idst.nui.FileUtil;
import com.kuaishou.aegon.Aegon;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.report.t;
import com.kwad.sdk.crash.c;
import com.kwad.sdk.crash.d;
import com.kwad.sdk.crash.f;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.h;
import com.kwad.sdk.crash.utils.g;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.n;
import com.kwai.CpuMemoryProfiler;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static boolean Pb;
    private static boolean Pc;
    private static List<Throwable> Pe;
    private static Map<String, String> Pf;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);
    private static final AtomicBoolean Pd = new AtomicBoolean(false);
    private static final List<b> Pg = new CopyOnWriteArrayList();
    private static final List<c> Ph = new CopyOnWriteArrayList();

    /* renamed from: com.kwad.components.core.d.a$a, reason: collision with other inner class name */
    public static class C0700a {
        public static String an(Context context) {
            File file = new File(getDataDir(context), "kwad_ex");
            if (!file.exists()) {
                file.mkdir();
            }
            return file.getAbsolutePath();
        }

        private static File getDataDir(Context context) {
            if (Build.VERSION.SDK_INT >= 29) {
                return new File(context.getExternalFilesDir(null).getAbsolutePath());
            }
            File dataDir = context.getDataDir();
            if (dataDir != null) {
                return dataDir;
            }
            File file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
            if (file.exists()) {
                return file;
            }
            return new File("/data/data/" + context.getPackageName());
        }
    }

    public interface b {
        String getKey();

        JSONObject getValue();
    }

    public interface c {
        void onCrashOccur(int i, String str);
    }

    public static void a(b bVar) {
        Pg.add(bVar);
    }

    private static com.kwad.sdk.crash.model.b ai(String str) {
        if (TextUtils.isEmpty(str)) {
            return new com.kwad.sdk.crash.model.b();
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.kwad.sdk.crash.model.b bVar = new com.kwad.sdk.crash.model.b();
            bVar.parseJson(jSONObject);
            return bVar;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.w("KsAdExceptionCollectorHelper", e);
            return new com.kwad.sdk.crash.model.b();
        }
    }

    private static String aj(String str) {
        try {
            int indexOf = str.indexOf(46, str.indexOf(46) + 1);
            if (indexOf > 0) {
                return str.substring(0, indexOf);
            }
            return null;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return null;
        }
    }

    public static synchronized void am(Context context) {
        synchronized (a.class) {
            if (context != null) {
                if (!Pd.get() && !Pc) {
                    Pc = true;
                    i.execute(new bi() { // from class: com.kwad.components.core.d.a.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (e.b(com.kwad.sdk.core.config.c.aMo)) {
                                com.kwad.sdk.core.d.c.d("KsAdExceptionCollectorHelper", "init Native");
                                com.kwad.sdk.crash.b.b(a.oU());
                                a.Pd.set(true);
                            }
                        }
                    });
                }
            }
        }
    }

    private static void b(Throwable th) {
        if (Pe == null) {
            Pe = new CopyOnWriteArrayList();
        }
        Pe.add(th);
    }

    public static synchronized void initAsync(Context context) {
        synchronized (a.class) {
            if (context != null) {
                if (!mHasInit.get() && !Pb) {
                    Pb = true;
                    i.execute(new bi() { // from class: com.kwad.components.core.d.a.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            if (e.b(com.kwad.sdk.core.config.c.aMo)) {
                                com.kwad.sdk.core.d.c.d("KsAdExceptionCollectorHelper", "init");
                                com.kwad.sdk.crash.b.a(a.oU());
                                a.mHasInit.set(true);
                                a.oS();
                                a.oT();
                            }
                        }
                    });
                }
            }
        }
    }

    public static void j(String str, String str2) {
        if (mHasInit.get()) {
            h.aj(str, str2);
        } else {
            k(str, str2);
        }
    }

    private static void k(String str, String str2) {
        if (Pf == null) {
            Pf = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Pf.put(str, str2);
    }

    private static boolean oR() {
        return e.b(com.kwad.sdk.core.config.c.aMp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oS() {
        if (Pe == null || !oR()) {
            return;
        }
        Iterator<Throwable> it = Pe.iterator();
        while (it.hasNext()) {
            com.kwad.sdk.crash.b.u(it.next());
        }
        Pe.clear();
        Pe = null;
        ServiceProvider.f(new com.kwad.sdk.g.a<Throwable>() { // from class: com.kwad.components.core.d.a.3
            private static void c(Throwable th) {
                com.kwad.sdk.crash.b.u(th);
            }

            @Override // com.kwad.sdk.g.a
            public final /* synthetic */ void accept(Throwable th) {
                c(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oT() {
        Map<String, String> map = Pf;
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                h.aj(entry.getKey(), entry.getValue());
            }
        }
        Pf.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static com.kwad.sdk.crash.c oU() {
        String a2 = e.a(com.kwad.sdk.core.config.c.aNN);
        com.kwad.sdk.core.d.c.d("KsAdExceptionCollectorHelper", "configStr:" + a2);
        com.kwad.sdk.crash.model.b ai = ai(a2);
        String str = ai.bdK;
        String str2 = ai.bdL;
        boolean a3 = g.a(ai);
        boolean b2 = g.b(ai);
        final Context context = ServiceProvider.getContext();
        String an = C0700a.an(context);
        c.a fU = new c.a().cv(context).bV(a3).bW(b2).bX(l.Gq().Ft()).fV(str).fU(str2);
        l.Gq();
        c.a gc = fU.gc(ExceptionMessage.getSdkCrashVersionName(l.getSDKVersion(), 1));
        l.Gq();
        return gc.eL(BuildConfig.VERSION_CODE).gd(ExceptionMessage.getSdkCrashVersionName(l.Gq().getApiVersion(), 1)).eM(l.Gq().getApiVersionCode()).eN(1).gb("com.kwad.sdk").ge(context.getPackageName()).gf(ServiceProvider.getSDKConfig().appId).gg(ServiceProvider.getSDKConfig().appName).gh(n.cY(context)).gi(ai.bdG).gj(ai.bdH).fY(bf.getDeviceId()).fZ(ServiceProvider.getSDKConfig().appId).fX(ai.version).gk(ai.bdJ).gl(ai.bdI).fW("Android").ga(an).a(new com.kwad.sdk.crash.h() { // from class: com.kwad.components.core.d.a.5
            @Override // com.kwad.sdk.crash.h
            public final com.kwad.sdk.crash.model.message.a pd() {
                com.kwad.sdk.crash.model.message.a aVar = new com.kwad.sdk.crash.model.message.a();
                aVar.gq(t.Nc());
                aVar.putString("mKsadAppId", ServiceProvider.getSDKConfig().appId);
                aVar.putString("mKsadAppName", ServiceProvider.getSDKConfig().appName);
                aVar.putString("mKsadAppPackageName", context.getPackageName());
                aVar.putString("mKsadAppVersion", n.cY(context));
                aVar.putString("mKsadSdkName", "com.kwad.sdk");
                l.Gq();
                aVar.putString("mKsadSdkVersion", ExceptionMessage.getSdkCrashVersionName(l.getSDKVersion(), 1));
                l.Gq();
                aVar.putInt("mKsadSdKVersionCode", BuildConfig.VERSION_CODE);
                aVar.putString("mKsadSdkApiVersion", ExceptionMessage.getSdkCrashVersionName(l.Gq().getApiVersion(), 1));
                aVar.putInt("mKsadSdKApiVersionCode", l.Gq().getApiVersionCode());
                aVar.putInt("mKsadSdkType", 1);
                aVar.putInt("mBuildNumber", 360);
                for (b bVar : a.Pg) {
                    String key = bVar.getKey();
                    JSONObject value = bVar.getValue();
                    if (key != null && value != null) {
                        aVar.b(bVar.getKey(), bVar.getValue());
                    }
                }
                return aVar;
            }
        }).a(new f() { // from class: com.kwad.components.core.d.a.4
            @Override // com.kwad.sdk.crash.f
            public final void a(int i, ExceptionMessage exceptionMessage) {
                com.kwad.sdk.n.bg(context);
                if (i == 1 || i == 3 || i == 4) {
                    com.kwad.sdk.core.d.c.d("KsAdExceptionCollectorHelper", "onOccurred crashType=" + i);
                }
                Iterator it = a.Ph.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).onCrashOccur(i, exceptionMessage.mCrashDetail);
                }
            }
        }).d(oV()).e(oW()).N(e.Jp()).k(e.a(com.kwad.sdk.core.config.c.aOW)).PS();
    }

    private static String[] oV() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(aj(KsAdSDKImpl.class.getName()));
            arrayList.add(aj(DownloadTask.class.getName()));
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
        try {
            arrayList.add(aj(CpuMemoryProfiler.class.getName()));
            arrayList.add(aj(Aegon.class.getName()));
        } catch (Throwable unused) {
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static String[] oW() {
        String[] strArr = new String[1];
        try {
            String name = d.class.getName();
            strArr[0] = name.substring(0, name.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR));
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
        return strArr;
    }

    public static void reportSdkCaughtException(Throwable th) {
        com.kwad.sdk.core.d.c.printStackTrace(th);
        if (!mHasInit.get()) {
            b(th);
        } else if (oR()) {
            com.kwad.sdk.crash.b.u(th);
        }
    }

    public static void a(c cVar) {
        Ph.add(cVar);
    }
}
