package com.kwad.sdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.WorkerThread;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h {
    private static Handler aro;
    private static WeakReference<Context> aru;
    private static Messenger bni;
    private static volatile ExecutorService bnj;
    private static volatile AppStatusRules bnk;
    private static com.kwad.sdk.collector.h bnl;
    private static ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.utils.h.1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                Messenger messenger = new Messenger(iBinder);
                Message obtain = Message.obtain();
                obtain.what = 100;
                if (!h.TX()) {
                    com.kwad.sdk.core.d.c.w("AppStatusHelper", "clientMessenger init error");
                    return;
                }
                obtain.replyTo = h.bni;
                try {
                    messenger.send(obtain);
                } catch (RemoteException unused) {
                }
            } catch (SecurityException e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                com.kwad.sdk.service.d.gatherException(e);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    };

    /* renamed from: com.kwad.sdk.utils.h$2, reason: invalid class name */
    public class AnonymousClass2 extends bi {
        final /* synthetic */ Context dx;

        public AnonymousClass2(Context context) {
            this.dx = context;
        }

        @Override // com.kwad.sdk.utils.bi
        public final void doTask() {
            com.kwad.sdk.collector.c.a(this.dx, new c.a() { // from class: com.kwad.sdk.utils.h.2.1
                @Override // com.kwad.sdk.collector.c.a
                public final void b(AppStatusRules appStatusRules) {
                    appStatusRules.initStatus(AnonymousClass2.this.dx);
                    AppStatusRules unused = h.bnk = appStatusRules;
                    h.b(AnonymousClass2.this.dx, h.bnk);
                    h.cN(AnonymousClass2.this.dx);
                    boolean eD = bt.eD(AnonymousClass2.this.dx);
                    boolean isAppStatusTargetNotEmpty = AppStatusRules.isAppStatusTargetNotEmpty(h.bnk);
                    com.kwad.sdk.core.d.c.d("AppStatusHelper", "appStatusTargetNotEmpty: " + isAppStatusTargetNotEmpty + ", permissionGranted: " + eD);
                    if (eD && isAppStatusTargetNotEmpty) {
                        long obtainDefaultScanInterval = h.bnk.obtainDefaultScanInterval();
                        if (obtainDefaultScanInterval > 0) {
                            h.c(AnonymousClass2.this.dx, obtainDefaultScanInterval);
                        } else {
                            h.cP(AnonymousClass2.this.dx);
                        }
                    }
                    boolean isUploadTargetNotEmpty = AppStatusRules.isUploadTargetNotEmpty(h.bnk);
                    boolean z = h.bnk.obtainUploadConfigFileMaxSize() > 0;
                    com.kwad.sdk.core.d.c.d("AppStatusHelper", "uploadTargetNotEmpty: " + isUploadTargetNotEmpty + ", enableUpload: " + z);
                    if (isUploadTargetNotEmpty && z && eD) {
                        h.TY();
                        h.bnj.submit(new Runnable() { // from class: com.kwad.sdk.utils.h.2.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    com.kwad.sdk.collector.j.a(AnonymousClass2.this.dx, h.bnk);
                                } catch (Throwable th) {
                                    com.kwad.sdk.service.d.gatherException(th);
                                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                                }
                            }
                        });
                    }
                }

                @Override // com.kwad.sdk.collector.c.a
                public final void w(int i, String str) {
                    com.kwad.sdk.core.d.c.e("AppStatusHelper", "fetchAppStatusConfig onFetchError: " + str + ", code: " + i);
                }
            });
        }
    }

    public interface b {
        void D(List<com.kwad.sdk.collector.model.b> list);
    }

    public static class d implements b {
        private b bnt = null;

        public d(b bVar) {
        }

        @Override // com.kwad.sdk.utils.h.b
        public final void D(List<com.kwad.sdk.collector.model.b> list) {
            JSONArray V = a.V(list);
            if (V != null) {
                h.bnl.c(V);
            }
            b bVar = this.bnt;
            if (bVar != null) {
                bVar.D(list);
            }
        }
    }

    public static AppStatusRules TW() {
        return bnk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean TX() {
        if (bni == null) {
            try {
                bni = new Messenger(new c(Looper.getMainLooper()));
            } catch (Throwable unused) {
            }
        }
        return bni != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void TY() {
        if (bnj == null) {
            synchronized (h.class) {
                try {
                    if (bnj == null) {
                        ExecutorService NX = GlobalThreadPools.NX();
                        bnj = NX;
                        com.kwad.sdk.core.threads.c.a((ThreadPoolExecutor) NX, "appStatusHelper");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static boolean TZ() {
        try {
            Class<?> cls = Class.forName("com.kwad.sdk.api.proxy.app.ServiceProxyRemote");
            Context context = ServiceProvider.getContext();
            return context.getPackageManager().queryIntentServices(new Intent(context, cls), 65536).size() > 0;
        } catch (ClassNotFoundException e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return false;
        }
    }

    private static List<com.kwad.sdk.collector.model.b> U(List<com.kwad.sdk.collector.model.b> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    public static void a(Context context, long j, com.kwad.sdk.collector.h hVar) {
        if (be.useStoragePermissionDisable() || com.kwad.sdk.core.config.e.al(8192L) || context == null || com.kwad.sdk.utils.d.cL(context)) {
            return;
        }
        bnl = hVar;
        boolean isInMainProcess = SystemUtil.isInMainProcess(context);
        com.kwad.sdk.core.d.c.d("AppStatusHelper", "isMainProcess: " + isInMainProcess);
        if (isInMainProcess) {
            aru = new WeakReference<>(context);
            if (aro == null) {
                aro = new Handler(Looper.getMainLooper());
            }
            aro.postDelayed(new AnonymousClass2(context), 30000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public static void b(Context context, AppStatusRules appStatusRules) {
        File file = new File(context.getFilesDir(), "LOCAL_APP_STATUS_RULES_JSON");
        String jSONObject = appStatusRules.toJson().toString();
        if (TextUtils.isEmpty(jSONObject)) {
            return;
        }
        com.kwad.sdk.crash.utils.h.k(file.getAbsolutePath(), com.kwad.sdk.core.a.c.encodeKsSdk(jSONObject), false);
    }

    @WorkerThread
    public static void cN(Context context) {
        if (bnk == null) {
            bnk = cO(context);
        }
    }

    @Nullable
    @WorkerThread
    private static AppStatusRules cO(Context context) {
        File file = new File(context.getFilesDir(), "LOCAL_APP_STATUS_RULES_JSON");
        if (!file.exists()) {
            return null;
        }
        try {
            String J = com.kwad.sdk.crash.utils.h.J(file);
            if (TextUtils.isEmpty(J)) {
                return null;
            }
            if (com.kwad.sdk.core.a.c.isEncodeKsSdk(J)) {
                J = com.kwad.sdk.core.a.c.decodeKsSdk(J);
            }
            JSONObject jSONObject = new JSONObject(J);
            AppStatusRules appStatusRules = new AppStatusRules();
            appStatusRules.parseJson(jSONObject);
            return appStatusRules;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cP(Context context) {
        if (context == null) {
            return;
        }
        boolean TZ = TZ();
        com.kwad.sdk.core.d.c.d("AppStatusHelper", "isServiceAvailable: " + TZ);
        if (TZ) {
            com.kwad.sdk.collector.b.a.a(context, serviceConnection);
        } else {
            a(context, new d(null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public static List<com.kwad.sdk.collector.model.b> cQ(Context context) {
        if (!bt.eD(context)) {
            return new ArrayList();
        }
        if (bnk == null) {
            bnk = cO(context);
        }
        return cR(context);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    private static List<com.kwad.sdk.collector.model.b> cR(Context context) {
        ArrayList arrayList = new ArrayList();
        if (be.useStoragePermissionDisable() || com.kwad.sdk.core.config.e.al(8192L) || com.kwad.sdk.utils.d.cL(context)) {
            return arrayList;
        }
        AppStatusRules TW = TW();
        for (AppStatusRules.Strategy strategy : com.kwad.sdk.collector.i.c(TW)) {
            arrayList.addAll(a(strategy));
            strategy.setNeedSaveLaunchTime(System.currentTimeMillis());
        }
        AppStatusRules.Strategy d2 = com.kwad.sdk.collector.i.d(TW);
        arrayList.addAll(a(d2));
        d2.setNeedSaveLaunchTime(System.currentTimeMillis());
        return U(arrayList);
    }

    public static void c(final Context context, final long j) {
        if (aro == null) {
            aro = new Handler(Looper.getMainLooper());
        }
        aro.post(new bi() { // from class: com.kwad.sdk.utils.h.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                h.cP(context);
                h.aro.postDelayed(this, j);
            }
        });
    }

    public static class a implements com.kwad.sdk.core.b {
        private String appName;
        private List<Long> bnr = new ArrayList();
        private String packageName;

        private a(String str, String str2) {
            this.appName = str;
            this.packageName = str2;
        }

        @Nullable
        public static JSONArray V(List<com.kwad.sdk.collector.model.b> list) {
            List<a> list2;
            try {
                list2 = W(list);
            } catch (Exception e) {
                com.kwad.sdk.service.d.gatherException(e);
                list2 = null;
            }
            if (list2 == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<a> it = list2.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            return jSONArray;
        }

        @Nullable
        private static List<a> W(List<com.kwad.sdk.collector.model.b> list) {
            a aVar;
            if (list != null && list.size() != 0) {
                HashMap hashMap = new HashMap();
                try {
                    for (com.kwad.sdk.collector.model.b bVar : list) {
                        String b = com.kwad.sdk.collector.model.c.b(bVar);
                        if (hashMap.containsKey(b)) {
                            aVar = (a) hashMap.get(b);
                        } else {
                            a aVar2 = new a(com.kwad.sdk.collector.model.c.a(bVar), com.kwad.sdk.collector.model.c.b(bVar));
                            hashMap.put(b, aVar2);
                            aVar = aVar2;
                        }
                        long c = com.kwad.sdk.collector.model.c.c(bVar) / 1000;
                        if (aVar != null) {
                            aVar.ba(c);
                        }
                    }
                    return new ArrayList(hashMap.values());
                } catch (ClassCastException e) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                }
            }
            return null;
        }

        private void ba(long j) {
            this.bnr.add(Long.valueOf(j));
        }

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.appName = jSONObject.optString("appName");
            this.packageName = jSONObject.optString(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME);
            JSONArray optJSONArray = jSONObject.optJSONArray("runningTimes");
            if (optJSONArray != null) {
                this.bnr.clear();
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        this.bnr.add(Long.valueOf(optJSONArray.getLong(i)));
                    } catch (JSONException e) {
                        com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                    }
                }
            }
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            ac.putValue(jSONObject, "appName", this.appName);
            ac.putValue(jSONObject, CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, this.packageName);
            JSONArray jSONArray = new JSONArray();
            Iterator<Long> it = this.bnr.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().longValue());
            }
            ac.putValue(jSONObject, "runningTimes", jSONArray);
            return jSONObject;
        }

        public a() {
        }
    }

    public static void a(final Context context, final b bVar) {
        if (context == null || be.useStoragePermissionDisable() || com.kwad.sdk.core.config.e.al(8192L) || com.kwad.sdk.utils.d.cL(context)) {
            return;
        }
        TY();
        bnj.submit(new Runnable() { // from class: com.kwad.sdk.utils.h.4
            @Override // java.lang.Runnable
            public final void run() {
                List cQ;
                try {
                    HashSet hashSet = new HashSet();
                    if (!bt.eD(context) || (cQ = h.cQ(context)) == null) {
                        return;
                    }
                    Iterator it = cQ.iterator();
                    while (it.hasNext()) {
                        com.kwad.sdk.core.d.c.d("AppStatusHelper", "AppRunningInfo: " + ((com.kwad.sdk.collector.model.b) it.next()));
                    }
                    hashSet.addAll(cQ);
                    if (bVar != null) {
                        bVar.D(new ArrayList(hashSet));
                    }
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                    com.kwad.sdk.service.d.gatherException(th);
                }
            }
        });
    }

    @NonNull
    private static List<com.kwad.sdk.collector.model.b> a(AppStatusRules.Strategy strategy) {
        boolean isNeedLaunch = strategy.isNeedLaunch();
        com.kwad.sdk.core.d.c.d("AppStatusHelper", "analysisByFile, strategy: " + strategy.getName() + ", needLaunch: " + isNeedLaunch);
        if (!isNeedLaunch) {
            return new ArrayList();
        }
        return com.kwad.sdk.collector.b.HT().a(strategy);
    }

    public static class c extends Handler {
        public c(@NonNull Looper looper) {
            super(looper);
        }

        private static void X(List<a> list) {
            if (list == null) {
                return;
            }
            h.bnl.c(ac.Y(list));
        }

        private void c(Message message) {
            ArrayList arrayList;
            List list;
            Bundle data = message.getData();
            List<AppStatusRules.Strategy> list2 = null;
            if (data != null) {
                try {
                    if (data.containsKey("resultJson")) {
                        list = ac.a(data.getString("resultJson"), new com.kwad.sdk.core.c<a>() { // from class: com.kwad.sdk.utils.h.c.1
                            private static a Ui() {
                                return new a();
                            }

                            @Override // com.kwad.sdk.core.c
                            public final /* synthetic */ a Iw() {
                                return Ui();
                            }
                        });
                        arrayList = null;
                    } else {
                        arrayList = (ArrayList) data.getSerializable("data");
                        list = null;
                    }
                } catch (Throwable unused) {
                    arrayList = null;
                    list = null;
                }
                if (arrayList != null) {
                    com.kwad.sdk.core.d.c.d("AppStatusHelper", "ClientHandler: handleMessage data size: " + arrayList.size());
                    c((ArrayList<com.kwad.sdk.collector.model.b>) arrayList);
                }
                if (list != null) {
                    X(list);
                }
            }
            if (h.aru != null && h.aru.get() != null && data != null) {
                if (data.containsKey("allStrategyJson")) {
                    String string = data.getString("allStrategyJson");
                    if (string != null) {
                        list2 = ac.a(string, new com.kwad.sdk.core.c<AppStatusRules.Strategy>() { // from class: com.kwad.sdk.utils.h.c.2
                            private static AppStatusRules.Strategy Uj() {
                                return new AppStatusRules.Strategy();
                            }

                            @Override // com.kwad.sdk.core.c
                            public final /* synthetic */ AppStatusRules.Strategy Iw() {
                                return Uj();
                            }
                        });
                    }
                } else {
                    list2 = (ArrayList) data.getSerializable("allStrategy");
                }
                if (list2 != null) {
                    for (AppStatusRules.Strategy strategy : list2) {
                        long needSaveLaunchTime = strategy.getNeedSaveLaunchTime();
                        if (needSaveLaunchTime >= 0) {
                            com.kwad.sdk.collector.i.a((Context) h.aru.get(), strategy, needSaveLaunchTime);
                        }
                    }
                }
            }
            if (h.aru == null || h.serviceConnection == null) {
                return;
            }
            com.kwad.sdk.core.d.c.d("AppStatusHelper", "unbindASService");
            com.kwad.sdk.collector.b.a.b((Context) h.aru.get(), h.serviceConnection);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what != 101) {
                return;
            }
            try {
                c(message);
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }

        private static void c(ArrayList<com.kwad.sdk.collector.model.b> arrayList) {
            JSONArray V;
            if (arrayList == null || (V = a.V(arrayList)) == null) {
                return;
            }
            h.bnl.c(V);
        }
    }
}
