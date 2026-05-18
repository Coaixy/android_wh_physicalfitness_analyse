package com.byazt.cjq;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.xuk.MainServerManager;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 694, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m {
    public static volatile m st;
    public boolean ix;
    public final List<ZeusPluginStateListener> l = new CopyOnWriteArrayList();
    public final List<sl> k = new ArrayList();
    public final Handler eb = new Handler(Looper.getMainLooper());
    public v re = null;
    public Map<String, JSONObject> mi = new ConcurrentHashMap();

    private Object[] dm() {
        Object[] array;
        synchronized (this.k) {
            try {
                array = !this.k.isEmpty() ? this.k.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array == null ? new Object[0] : array;
    }

    private void mi() {
        try {
            GlobalParam.getInstance().getReporter().st("zeus_stage_common", "invoke disableApiWarning");
            FieldUtils.writeField(com.byazt.flx.st.st(), "mHiddenApiWarningShown", Boolean.TRUE);
            ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusManager disableApiWarningShownForAndroidP, true");
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "disableApiWarningShownForAndroidP failed", e);
        }
    }

    private void re() {
        ProviderInfo[] providerInfoArr;
        String str;
        ProviderInfo providerInfo;
        GlobalParam.getInstance().getReporter().st("zeus_stage_plugin", "start");
        try {
            PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 8);
            if (packageInfo != null && (providerInfoArr = packageInfo.providers) != null) {
                for (ProviderInfo providerInfo2 : providerInfoArr) {
                    if (!TextUtils.isEmpty(providerInfo2.authority)) {
                        if (providerInfo2.authority.contains(Zeus.getAppApplication().getPackageName() + ".pangle.servermanager.")) {
                            if (!TextUtils.isEmpty(providerInfo2.processName) && providerInfo2.processName.contains(":")) {
                                str = providerInfo2.processName.split(":")[1];
                                providerInfo = Zeus.getServerManagerHashMap().get(str);
                                if ((providerInfo != null || !TextUtils.equals(str, "main") || !TextUtils.equals(providerInfo2.name, MainServerManager.class.getName())) && (providerInfo == null || !TextUtils.equals(str, "downloader") || TextUtils.isEmpty(providerInfo.authority) || !providerInfo.authority.contains("com.bytedance.sdk.openadsdk.adhost"))) {
                                    Zeus.getServerManagerHashMap().put(str, providerInfo2);
                                }
                            }
                            str = "main";
                            providerInfo = Zeus.getServerManagerHashMap().get(str);
                            if (providerInfo != null) {
                            }
                            Zeus.getServerManagerHashMap().put(str, providerInfo2);
                        }
                    }
                }
                GlobalParam.getInstance().getReporter().st("zeus_stage_plugin", "finish");
                return;
            }
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "initServerManager failed. packageInfo:".concat(String.valueOf(packageInfo)));
        } catch (Exception e) {
            GlobalParam.getInstance().getReporter().st("zeus_stage_plugin", "error:".concat(String.valueOf(e)));
            throw new RuntimeException(e);
        }
    }

    public static m st() {
        if (st == null) {
            synchronized (m.class) {
                try {
                    if (st == null) {
                        st = new m();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public Map<String, JSONObject> eb() {
        return this.mi;
    }

    public boolean ix() {
        return this.ix;
    }

    public v k() {
        return this.re;
    }

    public List<ZeusPluginStateListener> l() {
        return this.l;
    }

    public void ix(ZeusPluginStateListener zeusPluginStateListener) {
        List<ZeusPluginStateListener> list = this.l;
        if (list != null) {
            list.remove(zeusPluginStateListener);
        }
    }

    public void ix(sl slVar) {
        if (slVar == null) {
            return;
        }
        synchronized (this.k) {
            this.k.remove(slVar);
        }
    }

    public synchronized void st(Application application) {
        if (this.ix) {
            ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusManager zeus has been inited!");
            return;
        }
        st(3000, 0, null, -1, null);
        Zeus.setAppContext(application);
        GlobalParam globalParam = GlobalParam.getInstance();
        globalParam.init();
        if (application != null) {
            ZeusLogger.setDebug(globalParam.isDebug());
            ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusManager init, context = " + application + ", hParam = " + globalParam);
            com.byazt.flx.eb.ix(new Runnable() { // from class: com.byazt.cjq.m.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.qi.v.ix();
                }
            });
            if (GlobalParam.getInstance().isPostBgDexOptByInit()) {
                com.byazt.hiw.re.st();
            }
            com.byazt.jcf.ix.st().st(new com.byazt.jcf.st() { // from class: com.byazt.cjq.m.2
                @Override // com.byazt.jcf.st
                public void st(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                    com.byazt.xl.l.st(str, jSONObject, jSONObject2, jSONObject3);
                }
            });
            if (!globalParam.isCloseFlipped()) {
                ix.st();
            }
            if (com.byazt.qi.lg.iy()) {
                com.byazt.flx.eb.st(new Runnable() { // from class: com.byazt.cjq.m.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            GlobalParam.getInstance().getReporter().st("zeus_stage_common", "invoke SystemConfig");
                            MethodUtils.invokeStaticMethod(Class.forName("com.android.server.SystemConfig"), "getInstance", new Object[0]);
                        } catch (Throwable th) {
                            GlobalParam.getInstance().getReporter().st("zeus_stage_error", "invoke SystemConfig error : ".concat(String.valueOf(th)));
                        }
                    }
                });
            }
            if (com.byazt.qi.lg.ek()) {
                mi();
            }
            re();
            ContentProviderManager.getInstance().initSystemContentProviderInfo();
            if (!globalParam.closeHookHuaweiOnInit()) {
                Zeus.hookHuaWeiVerifier(application);
            }
            this.ix = true;
            st(3100, 0, null, -1, null);
            return;
        }
        GlobalParam.getInstance().getReporter().st("zeus_stage_error", "context is null");
        throw new IllegalArgumentException("context must be not null !!!");
    }

    public void st(ZeusPluginStateListener zeusPluginStateListener) {
        this.l.add(zeusPluginStateListener);
    }

    public void st(sl slVar) {
        if (slVar == null) {
            return;
        }
        synchronized (this.k) {
            this.k.add(slVar);
        }
    }

    public void st(final int i, final int i2, @Nullable final String str, final int i3, @Nullable final Throwable th) {
        for (final Object obj : dm()) {
            this.eb.post(new Runnable() { // from class: com.byazt.cjq.m.4
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
    }

    public void st(v vVar) {
        this.re = vVar;
    }
}
