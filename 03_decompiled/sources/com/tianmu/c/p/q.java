package com.tianmu.c.p;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.tianmu.biz.activity.AdDetailActivity;
import com.tianmu.biz.activity.AdDownloadDetailActivity;
import com.tianmu.biz.activity.LandscapeAdDetailActivity;
import com.tianmu.biz.activity.LandscapeAdDownloadDetailActivity;
import com.tianmu.biz.utils.f1;
import com.tianmu.biz.widget.r.a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {
    private static q d;
    private long b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.j.c> f10767a = new HashMap();
    private Handler c = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10768a;
        final com.tianmu.c.j.c b;

        public a(q qVar, String str, com.tianmu.c.j.c cVar) {
            this.f10768a = str;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tianmu.c.j.c cVar;
            if (e.a().b(this.f10768a) && (cVar = this.b) != null) {
                cVar.j0();
            }
        }
    }

    public class b implements a.d {

        /* renamed from: a, reason: collision with root package name */
        final Context f10769a;
        final com.tianmu.c.j.c b;
        final boolean c;
        final String d;
        final boolean e;
        final q f;

        public b(q qVar, Context context, com.tianmu.c.j.c cVar, boolean z, String str, boolean z2) {
            this.f = qVar;
            this.f10769a = context;
            this.b = cVar;
            this.c = z;
            this.d = str;
            this.e = z2;
        }

        @Override // com.tianmu.biz.widget.r.a.d
        public void a() {
            this.f.a(this.f10769a, this.b, this.c, this.d, true, this.e);
        }

        @Override // com.tianmu.biz.widget.r.a.d
        public void b() {
            this.f.a(this.f10769a, this.b, this.c, this.d, false, this.e);
        }
    }

    private q() {
    }

    private void c() {
        this.b = System.currentTimeMillis();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004a -> B:14:0x0057). Please report as a decompilation issue!!! */
    public void a(Context context, com.tianmu.c.j.c cVar, String str, View view, boolean z) {
        if (context == null || cVar == null) {
            return;
        }
        boolean z2 = cVar.a0() || (!TextUtils.isEmpty(str) && str.contains(com.huawei.hms.ads.dynamicloader.b.b));
        try {
            a(cVar);
            if (a(cVar, view, z2)) {
                a(cVar, view.getRootView().getContext(), new b(this, context, cVar, z2, str, z));
            } else {
                a(context, cVar, z2, str, true, z);
            }
        } catch (Exception e) {
            e.printStackTrace();
            a(context, cVar, z2, str, true, z);
        }
    }

    public com.tianmu.c.j.c b(String str) {
        return this.f10767a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, com.tianmu.c.j.c cVar, boolean z, String str, boolean z2, boolean z3) {
        try {
            Intent intent = z3 ? z ? new Intent(context, (Class<?>) LandscapeAdDownloadDetailActivity.class) : new Intent(context, (Class<?>) LandscapeAdDetailActivity.class) : z ? new Intent(context, (Class<?>) AdDownloadDetailActivity.class) : new Intent(context, (Class<?>) AdDetailActivity.class);
            String a2 = f1.a();
            d.a().a(a2, cVar);
            intent.addFlags(268435456);
            intent.putExtra(AdDetailActivity.KEY_DETAIL_KEY, a2);
            intent.putExtra(AdDetailActivity.KEY_WEB_URL, str);
            intent.putExtra(AdDetailActivity.KEY_JUMPABLE, z2);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static q b() {
        if (d == null) {
            synchronized (q.class) {
                try {
                    if (d == null) {
                        d = new q();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void c(String str) {
        this.b = 0L;
        try {
            this.f10767a.remove(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private String b(com.tianmu.c.j.c cVar) {
        String appName = !TextUtils.isEmpty(cVar.getDeepLinkUrl()) ? cVar.getAppName() : (cVar.T() == null || TextUtils.isEmpty(cVar.T().a()) || !x.d().b()) ? null : "微信";
        return TextUtils.isEmpty(appName) ? "三方APP" : appName;
    }

    public void a(com.tianmu.c.j.c cVar) {
        if (cVar != null) {
            this.f10767a.put(cVar.E(), cVar);
        }
    }

    private void a(com.tianmu.c.j.c cVar, Context context, a.d dVar) {
        if (cVar == null || context == null) {
            return;
        }
        String b2 = b(cVar);
        com.tianmu.biz.widget.r.a aVar = new com.tianmu.biz.widget.r.a(context);
        aVar.a(String.format("请求跳转 %s", b2));
        aVar.a(dVar);
        aVar.show();
    }

    public boolean b(Context context, String str) {
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent();
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.setFlags(805339136);
            context.startActivity(intent);
            c();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(String str) {
    }

    public boolean a() {
        if (System.currentTimeMillis() - this.b <= 5000) {
            return false;
        }
        c();
        return true;
    }

    public boolean a(Activity activity, String str, String str2) {
        try {
            com.tianmu.c.j.c cVar = this.f10767a.get(str2);
            if (cVar != null) {
                cVar.k0();
            }
            Uri parse = Uri.parse(str);
            Intent intent = new Intent();
            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
            intent.setData(parse);
            intent.setFlags(805339136);
            activity.startActivityForResult(intent, 1009);
            c();
            this.c.postDelayed(new a(this, str2, cVar), 3000L);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Uri parse = Uri.parse(str);
                Intent intent = new Intent();
                intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                intent.setData(parse);
                intent.setFlags(805339136);
                context.startActivity(intent);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean a(com.tianmu.c.j.c cVar, View view, boolean z) {
        if (r.L().E() && view != null && view.getRootView() != null && cVar != null && !(view.getRootView().getContext() instanceof Application)) {
            if (z) {
                String L = cVar.L();
                if (!TextUtils.isEmpty(L) && com.tianmu.biz.utils.g.c(L) != null) {
                    return true;
                }
            } else if (!TextUtils.isEmpty(cVar.getDeepLinkUrl())) {
                return true;
            }
            if (cVar.T() != null && !TextUtils.isEmpty(cVar.T().a()) && x.d().b()) {
                return true;
            }
        }
        return false;
    }
}
