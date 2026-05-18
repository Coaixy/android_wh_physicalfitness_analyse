package com.tianmu.apilib.api;

import android.text.TextUtils;
import android.webkit.WebView;
import com.tianmu.apilib.ad.IAdHttp;
import com.tianmu.apilib.utils.QuickAppLinkUtil;
import com.tianmu.apilib.utils.e;
import com.tianmu.apilib.utils.f;
import com.tianmu.apilib.utils.h;
import com.tianmu.c.j.j;
import com.tianmu.c.p.o;
import com.tianmu.c.p.r;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdmobApiAdDataManager {

    /* renamed from: a, reason: collision with root package name */
    private static final AdmobApiAdDataManager f10327a = new AdmobApiAdDataManager();

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10328a;
        final AdmobApiAdDataManager b;

        public a(AdmobApiAdDataManager admobApiAdDataManager, String str) {
            this.b = admobApiAdDataManager;
            this.f10328a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.a(this.f10328a, this.b.getUserAgent(), 0, new ArrayList());
        }
    }

    private AdmobApiAdDataManager() {
    }

    public static AdmobApiAdDataManager getInstance() {
        AdmobApiAdDataManager admobApiAdDataManager;
        synchronized (AdmobApiAdDataManager.class) {
            try {
                admobApiAdDataManager = f10327a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return admobApiAdDataManager;
    }

    public IAdHttp getAdHttp() {
        return com.tianmu.b.b.a.c().a(com.tianmu.b.c.a.c().b());
    }

    public Map<String, Object> getAdV2Params(String str, Boolean bool) {
        return com.tianmu.b.c.b.e().a(str, bool);
    }

    public String getAppId() {
        j d = r.L().d();
        return d == null ? "" : d.d();
    }

    public int getCPSize() {
        int h;
        j d = r.L().d();
        if (d != null && (h = d.h()) > 0) {
            return h;
        }
        return 5;
    }

    public String getCode200Url(String str, String str2) {
        h.b().a(str2);
        return e.b(str, getUserAgent(), 0, new ArrayList());
    }

    public long getCurrentTimeMillis() {
        return o.h().c();
    }

    public int getLPSize() {
        int i;
        j d = r.L().d();
        if (d != null && (i = d.i()) > 0) {
            return i;
        }
        return 4;
    }

    public String getMachine() {
        return com.tianmu.b.c.b.e().a();
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return com.tianmu.b.c.a.c().b();
    }

    public String getUserAgent() {
        return com.tianmu.b.c.b.e().c();
    }

    public String getVCode200Url(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str2)) {
            str2 = getUserAgent();
        }
        return e.b(str, str2, 0, arrayList);
    }

    public String getVersion() {
        return com.tianmu.a.b.a.a();
    }

    public boolean isGoogle() {
        return false;
    }

    public boolean isNRO() {
        j d = r.L().d();
        if (d == null) {
            return false;
        }
        return d.k();
    }

    public void loadResource(String str) {
        loadResource(str, null);
    }

    public boolean needCheckRedirect(String str) {
        return com.tianmu.b.a.a().a(str);
    }

    public void removeJavascriptInterfaces(WebView webView) {
        f.a(webView);
    }

    public IAdHttp getAdHttp(ThreadPoolExecutor threadPoolExecutor) {
        return com.tianmu.b.b.a.c().a(threadPoolExecutor);
    }

    public void loadResource(String str, String str2) {
        if (QuickAppLinkUtil.isFilterQuickAppLink(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            QuickAppLinkUtil.reportAppLink(arrayList);
        } else {
            h.b().a(str2);
            e.a(str, getUserAgent(), 0, new ArrayList());
        }
    }

    public void loadResource(String str, String str2, ThreadPoolExecutor threadPoolExecutor) {
        if (QuickAppLinkUtil.isFilterQuickAppLink(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            QuickAppLinkUtil.reportAppLink(arrayList);
        } else {
            h.b().a(str2);
            if (threadPoolExecutor != null) {
                threadPoolExecutor.execute(new a(this, str));
            }
        }
    }
}
