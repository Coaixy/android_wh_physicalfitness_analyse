package com.opos.mobad.cmn.func.b;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.cdo.oaps.ad.wrapper.download.RedirectReqWrapper;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.hihonor.adsdk.base.net.d;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.oplus.instant.router.callback.Callback;
import com.opos.mobad.cmn.func.adhandler.a;
import com.opos.mobad.cmn.service.pkginstall.c;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.model.data.MaterialFileData;
import com.opos.mobad.service.d.a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile com.opos.cmn.an.e.d.a f8167a;
    private static WeakReference<c.b> d;
    private static final byte[] b = new byte[0];
    private static final byte[] c = new byte[0];
    private static final String e = com.opos.cmn.an.b.b.a("aGV5dGFwX3VuaW9uX3Rva2Vu");

    /* renamed from: com.opos.mobad.cmn.func.b.g$1, reason: invalid class name */
    public static class AnonymousClass1 implements a.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f8168a;
        final /* synthetic */ View b;
        private com.opos.cmn.module.ui.b.a c;

        public AnonymousClass1(Context context, View view) {
            this.f8168a = context;
            this.b = view;
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.c
        public void a() {
            com.opos.cmn.module.ui.b.a aVar = this.c;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.c
        public void a(final a.b bVar) {
            com.opos.mobad.service.c.c(new Runnable() { // from class: com.opos.mobad.cmn.func.b.g.1.1
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    anonymousClass1.c = g.c(anonymousClass1.f8168a, anonymousClass1.b);
                    if (AnonymousClass1.this.c == null) {
                        bVar.a();
                    } else {
                        AnonymousClass1.this.c.a("当前为非Wi-Fi环境，\n是否继续下载？", c.g1.hnadsa, "取消", new com.opos.cmn.module.ui.b.d.a() { // from class: com.opos.mobad.cmn.func.b.g.1.1.1
                            @Override // com.opos.cmn.module.ui.b.d.a
                            public void a(View view, int[] iArr) {
                                bVar.a();
                                AnonymousClass1.this.c.a();
                            }

                            @Override // com.opos.cmn.module.ui.b.d.a
                            public void b(View view, int[] iArr) {
                                bVar.b();
                                AnonymousClass1.this.c.a();
                            }
                        });
                    }
                }
            });
        }
    }

    /* renamed from: com.opos.mobad.cmn.func.b.g$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8171a;

        static {
            int[] iArr = new int[a.values().length];
            f8171a = iArr;
            try {
                iArr[a.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8171a[a.OUT_COUPONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8171a[a.FLOAT_LAYER_INTERSTITIAL_RETAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8171a[a.SHAKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8171a[a.LIGHT_INTERACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8171a[a.CLICK_BT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8171a[a.NON_CLICK_BT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8171a[a.FLOAT_LAYER_CLICK_BT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8171a[a.FLOAT_LAYER_NON_CLICK_BT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public static int a(Context context) {
        if (context != null) {
            String e2 = com.opos.cmn.an.h.e.a.e(context);
            e2.hashCode();
            switch (e2) {
                case "telecom":
                    return 2;
                case "mobile":
                    return 1;
                case "unicom":
                    return 3;
            }
        }
        return 0;
    }

    public static int b(String str) {
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                return 0;
            }
            return a(new File(str));
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            return 0;
        }
    }

    private static int c(Context context) {
        com.opos.cmn.an.h.f.a.k(context);
        if (f(context) || e(context)) {
            return 1872;
        }
        return g(context) ? 1752 : 1512;
    }

    public static long d(Context context, String str) {
        long j = 0;
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str)) {
                    j = h(context).a(str, 0L);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getRewardTime pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",timestamp=");
        sb.append(j);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return j;
    }

    public static int e() {
        return GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
    }

    public static String f() {
        return "opos_mobad_v810004_2025_04_01_release";
    }

    public static int g() {
        return 810004;
    }

    private static com.opos.cmn.an.e.d.a h(Context context) {
        com.opos.cmn.an.e.d.a aVar = f8167a;
        if (aVar == null) {
            synchronized (b) {
                try {
                    aVar = f8167a;
                    if (aVar == null) {
                        aVar = new com.opos.cmn.an.e.d.a(context, "mobad.reward.prefs", 0);
                        f8167a = aVar;
                    }
                } finally {
                }
            }
        }
        return aVar;
    }

    public static c.b i() {
        c.b bVar = null;
        try {
            WeakReference<c.b> weakReference = d;
            if (weakReference != null && weakReference.get() != null) {
                bVar = d.get();
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getCacheInterBaseAd=");
        sb.append(bVar != null ? bVar : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return bVar;
    }

    public static boolean j() {
        return Build.VERSION.SDK_INT <= 29;
    }

    public static int a(File file) {
        File[] listFiles;
        int i = 0;
        if (file != null) {
            try {
                if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    i = listFiles.length;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getFolderFilesCount folderFile=");
        sb.append(file != null ? file.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",count=");
        sb.append(i);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return i;
    }

    public static final int c(String str) {
        int i = -1;
        try {
            if (!com.opos.cmn.an.d.a.a(str)) {
                i = str.lastIndexOf(e);
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
        com.opos.cmn.an.f.a.b("Utils", "getJsSignParamIndex=" + i);
        return i;
    }

    private static String d(Context context) {
        String str;
        ComponentName componentName;
        try {
            componentName = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1).get(0).topActivity;
            str = componentName.getClassName();
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getCurrentActivityName=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return str;
    }

    public static void e(Context context, String str) {
        if (context != null) {
            try {
                if (com.opos.cmn.an.d.a.a(str)) {
                    return;
                }
                h(context).a(str);
                com.opos.cmn.an.f.a.b("Utils", "removeRewardTime pkgName=" + str);
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
    }

    private static boolean f(Context context) {
        boolean z = 2.1111112f == com.opos.cmn.an.h.f.a.k(context);
        com.opos.cmn.an.f.a.b("Utils", "isShapedScreenAspectRatio=" + z);
        return z;
    }

    private static boolean g(Context context) {
        float k = com.opos.cmn.an.h.f.a.k(context);
        boolean z = 2.0f == k || 2.0370371f == k;
        com.opos.cmn.an.f.a.b("Utils", "isFullScreenAspectRatio=" + z);
        return z;
    }

    public static String h() {
        String str;
        try {
            str = System.getProperty("http.agent");
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getUserAgent=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return str;
    }

    private static Activity a(View view) {
        if (view != null) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                com.opos.cmn.an.f.a.b("Utils", "context instanceof ContextWrapper");
                if (context instanceof Activity) {
                    com.opos.cmn.an.f.a.b("Utils", "context instanceof Activity");
                    return (Activity) context;
                }
            }
        }
        com.opos.cmn.an.f.a.b("Utils", "getActivity = null");
        return null;
    }

    public static a.c b(Activity activity) {
        return a(activity, (View) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.opos.cmn.module.ui.b.a c(Context context, View view) {
        Activity a2 = context instanceof Activity ? (Activity) context : view != null ? a(view.getRootView().findViewById(R.id.content)) : null;
        if (a2 == null) {
            return null;
        }
        return new com.opos.cmn.module.ui.b.a(a2);
    }

    private static final String d(String str) {
        try {
            int c2 = c(str);
            if (-1 != c2) {
                str = str.substring(0, c2 - 1);
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
        com.opos.cmn.an.f.a.b("Utils", "result=" + str);
        return str;
    }

    private static boolean e(Context context) {
        boolean z = 2.1666667f <= com.opos.cmn.an.h.f.a.k(context);
        com.opos.cmn.an.f.a.b("Utils", "isCurvedScreenAspectRatio=" + z);
        return z;
    }

    public static boolean f(Context context, String str) {
        boolean z = false;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
                String a2 = com.opos.cmn.biz.a.c.a(context);
                com.opos.cmn.an.f.a.b("Utils", "getMarketName=" + a2);
                if (!g(context, a2)) {
                    com.opos.cmn.an.f.a.a("Utils", " unsupport Market");
                    return false;
                }
                intent.setPackage(a2);
                if (context instanceof Activity) {
                    ((Activity) context).startActivity(intent);
                } else {
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                }
                z = true;
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        com.opos.cmn.an.f.a.a("Utils", "executeDeeplinkDownloadApp result = " + z);
        return z;
    }

    private static boolean g(Context context, String str) {
        boolean z = false;
        if (context != null) {
            try {
                if (com.opos.cmn.an.h.d.a.d(context, str)) {
                    if (h(context, str)) {
                        z = true;
                    }
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        com.opos.cmn.an.f.a.b("Utils", "supportMarket=" + z);
        return z;
    }

    private static boolean h(Context context, String str) {
        boolean z = false;
        try {
            if (com.opos.cmn.an.h.d.a.h(context, str) != null) {
                if (com.opos.cmn.an.h.d.a.h(context, str).enabled) {
                    z = true;
                }
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
        com.opos.cmn.an.f.a.b("Utils", "isPkgEnabled=" + z);
        return z;
    }

    public static final ActivityInfo a(Context context, Class cls) {
        if (context == null || cls == null) {
            return null;
        }
        try {
            return context.getPackageManager().getActivityInfo(new ComponentName(context, (Class<?>) cls), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            com.opos.cmn.an.f.a.c("Utils", "", e2);
            return null;
        }
    }

    private static String b(Context context, String str, int[] iArr, long j) {
        char c2;
        StringBuilder sb;
        StringBuilder sb2;
        String str2 = null;
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str)) {
                    switch (str.hashCode()) {
                        case -1001078227:
                            if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                                c2 = '\r';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 99:
                            if (str.equals("c")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 104:
                            if (str.equals("h")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 109:
                            if (str.equals("m")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case AdEventType.AD_MINI_APP /* 119 */:
                            if (str.equals(IAdInterListener.AdReqParam.WIDTH)) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3125:
                            if (str.equals(com.alipay.sdk.sys.a.k)) {
                                c2 = '\b';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3138:
                            if (str.equals("bd")) {
                                c2 = 19;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3166:
                            if (str.equals(com.igexin.push.core.b.ab)) {
                                c2 = '\n';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3185:
                            if (str.equals(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT)) {
                                c2 = 14;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3220:
                            if (str.equals("dx")) {
                                c2 = 15;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3221:
                            if (str.equals("dy")) {
                                c2 = 16;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3526:
                            if (str.equals("nt")) {
                                c2 = '\t';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3556:
                            if (str.equals("os")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3559:
                            if (str.equals("ov")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3636:
                            if (str.equals(RedirectReqWrapper.KEY_REFER)) {
                                c2 = '\f';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3724:
                            if (str.equals("ua")) {
                                c2 = 11;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3747:
                            if (str.equals("ux")) {
                                c2 = 17;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 3748:
                            if (str.equals("uy")) {
                                c2 = 18;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 106905:
                            if (str.equals("lan")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 111052:
                            if (str.equals("pkg")) {
                                c2 = 7;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            str2 = "android";
                            break;
                        case 1:
                            str2 = com.opos.cmn.an.c.c.c();
                            break;
                        case 2:
                            str2 = com.opos.cmn.an.c.c.a();
                            break;
                        case 3:
                            str2 = com.opos.cmn.an.c.b.a();
                            break;
                        case 4:
                            str2 = com.opos.cmn.an.c.b.b();
                            break;
                        case 5:
                            sb = new StringBuilder();
                            sb.append(com.opos.cmn.an.h.f.a.b(context));
                            sb.append("");
                            str2 = sb.toString();
                            break;
                        case 6:
                            sb = new StringBuilder();
                            sb.append(com.opos.cmn.an.h.f.a.c(context));
                            sb.append("");
                            str2 = sb.toString();
                            break;
                        case 7:
                            str2 = context.getPackageName();
                            break;
                        case '\b':
                            str2 = com.opos.cmn.an.h.d.a.c(context, context.getPackageName());
                            break;
                        case '\t':
                            str2 = com.opos.cmn.an.h.c.a.h(context);
                            break;
                        case '\n':
                            sb = new StringBuilder();
                            sb.append(a(context));
                            sb.append("");
                            str2 = sb.toString();
                            break;
                        case 11:
                            str2 = h();
                            break;
                        case '\f':
                        case 14:
                            str2 = "";
                            break;
                        case '\r':
                            sb2 = new StringBuilder();
                            sb2.append(j);
                            sb2.append("");
                            str2 = sb2.toString();
                            break;
                        case 15:
                            if (iArr != null && iArr.length == 4) {
                                sb2 = new StringBuilder();
                                sb2.append(iArr[0]);
                                sb2.append("");
                                str2 = sb2.toString();
                                break;
                            }
                            str2 = "-999";
                            break;
                        case 16:
                            if (iArr != null && iArr.length == 4) {
                                sb2 = new StringBuilder();
                                sb2.append(iArr[1]);
                                sb2.append("");
                                str2 = sb2.toString();
                                break;
                            }
                            str2 = "-999";
                            break;
                        case 17:
                            if (iArr != null && iArr.length == 4) {
                                sb2 = new StringBuilder();
                                sb2.append(iArr[2]);
                                sb2.append("");
                                str2 = sb2.toString();
                                break;
                            }
                            str2 = "-999";
                            break;
                        case 18:
                            if (iArr != null && iArr.length == 4) {
                                sb2 = new StringBuilder();
                                sb2.append(iArr[3]);
                                sb2.append("");
                                str2 = sb2.toString();
                                break;
                            }
                            str2 = "-999";
                            break;
                        case 19:
                            str2 = com.opos.cmn.an.c.a.a(context);
                            break;
                    }
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("key=");
        String str3 = com.igexin.push.core.b.m;
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb3.append(str);
        sb3.append(",value=");
        if (str2 != null) {
            str3 = str2;
        }
        sb3.append(str3);
        com.opos.cmn.an.f.a.b("Utils", sb3.toString());
        return str2 != null ? str2 : "";
    }

    private static String c(Activity activity) {
        String str;
        try {
            str = activity.getClass().getName();
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            str = "";
        }
        com.opos.cmn.an.f.a.b("Utils", "getActivityClassName=" + str);
        return str;
    }

    public static boolean d() {
        String str;
        if (!c()) {
            str = "sdk not support android sdk version <19";
        } else {
            if (b()) {
                return true;
            }
            str = "init sdk failed!do nothing.";
        }
        com.opos.cmn.an.f.a.d("Utils", str);
        return false;
    }

    public static a.c a(Context context, View view) {
        return new AnonymousClass1(context, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Map<String, Long> b(Context context) {
        Map map = null;
        map = null;
        if (context != null) {
            try {
                map = h(context).a();
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getAllRewardTime size=");
        sb.append(map != null ? Integer.valueOf(map.size()) : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        return map;
    }

    public static String c(Context context, String str) {
        String str2;
        String str3 = "";
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str)) {
                    str2 = com.opos.cmn.an.h.d.a.g(context, str);
                    try {
                        if (!com.opos.cmn.an.d.a.a(str2) && str2.length() > 0) {
                            int indexOf = str2.indexOf("(");
                            int indexOf2 = str2.indexOf(")");
                            com.opos.cmn.an.f.a.b("Utils", "english first=" + indexOf + ",english last=" + indexOf2);
                            if (-1 == indexOf || -1 == indexOf2) {
                                indexOf = str2.indexOf("（");
                                indexOf2 = str2.indexOf("）");
                                com.opos.cmn.an.f.a.b("Utils", "chinese first=" + indexOf + ",chinese last=" + indexOf2);
                            }
                            if (-1 != indexOf && -1 != indexOf2 && indexOf2 > indexOf) {
                                str2 = str2.substring(0, indexOf) + str2.substring(indexOf2 + 1, str2.length());
                            }
                            int indexOf3 = str2.indexOf("-");
                            com.opos.cmn.an.f.a.b("Utils", "english - =" + indexOf3);
                            if (-1 == indexOf3) {
                                indexOf3 = str2.indexOf("—");
                                com.opos.cmn.an.f.a.b("Utils", "chinese — =" + indexOf3);
                            }
                            if (-1 != indexOf3) {
                                str3 = str2.substring(0, indexOf3);
                            }
                        }
                        str3 = str2;
                    } catch (Exception e2) {
                        e = e2;
                        com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e);
                        com.opos.cmn.an.f.a.b("Utils", "getAppDefaultTitle=" + str2);
                        return str2;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                str2 = "";
            }
        }
        str2 = str3;
        com.opos.cmn.an.f.a.b("Utils", "getAppDefaultTitle=" + str2);
        return str2;
    }

    public static com.opos.mobad.model.c.c a(com.opos.mobad.b bVar, String str, int i, String str2, List<String> list) {
        return a(bVar, str, i, str2, (List<String>) null, false);
    }

    public static boolean b() {
        return b.b;
    }

    public static boolean c() {
        return com.opos.cmn.an.c.c.b() >= 19;
    }

    public static com.opos.mobad.model.c.c a(com.opos.mobad.b bVar, String str, int i, String str2, List<String> list, boolean z) {
        if (bVar == null || com.opos.cmn.an.d.a.a(str)) {
            return null;
        }
        com.opos.mobad.model.c.c cVar = new com.opos.mobad.model.c.c();
        cVar.b(str);
        cVar.c(i);
        int[] a2 = a(bVar.b(), i);
        cVar.d(a2[1]);
        cVar.e(a2[0]);
        cVar.a(str2);
        cVar.b(e());
        cVar.c(bVar.g().c());
        cVar.e(bVar.g().b());
        cVar.d(bVar.g().a());
        cVar.a(list);
        cVar.a(z);
        cVar.g(bVar.g().d());
        cVar.h(bVar.g().e());
        cVar.i(bVar.g().f());
        return cVar;
    }

    public static boolean b(Context context, Class cls) {
        ActivityInfo a2 = a(context, cls);
        if (a2 == null) {
            return false;
        }
        com.opos.cmn.an.f.a.b("Utils", "is standard launch mode" + a2.launchMode);
        return a2.launchMode == 0;
    }

    public static MaterialFileData a(AdItemData adItemData) {
        List<MaterialData> i;
        MaterialData materialData;
        List<MaterialFileData> D;
        if (adItemData == null || (i = adItemData.i()) == null || i.size() <= 0 || (materialData = i.get(0)) == null || (D = materialData.D()) == null || D.size() <= 0) {
            return null;
        }
        return D.get(0);
    }

    public static boolean b(Context context, String str) {
        boolean z = false;
        if (context != null && !com.opos.cmn.an.d.a.a(str)) {
            try {
                Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setComponent(null);
                intent.addFlags(268435456);
                if (com.opos.cmn.an.h.d.a.a(context, intent)) {
                    context.startActivity(intent);
                    z = true;
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchAppDetailPage url=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append("result=");
        sb.append(z);
        com.opos.cmn.an.f.a.a("Utils", sb.toString());
        return z;
    }

    public static String a(Context context, String str, int[] iArr, long j) {
        int indexOf;
        StringBuilder sb = new StringBuilder();
        sb.append("handleMacroInMonitorLinkUrl before=");
        sb.append(str != null ? str : com.igexin.push.core.b.m);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
        if (context != null && !com.opos.cmn.an.d.a.a(str) && str.length() > 0) {
            int indexOf2 = str.indexOf("$");
            StringBuilder sb2 = new StringBuilder();
            if (-1 != indexOf2) {
                int i = 0;
                sb2.append(str.substring(0, indexOf2));
                String substring = str.substring(indexOf2);
                do {
                    int i2 = i + 1;
                    indexOf = substring.indexOf("$", i2);
                    if (-1 != indexOf) {
                        String b2 = b(context, substring.substring(i2, indexOf), iArr, j);
                        if (com.opos.cmn.an.d.a.a(b2)) {
                            b2 = substring.substring(i, indexOf + 1);
                        }
                        sb2.append(b2);
                        int i3 = indexOf + 1;
                        i = substring.indexOf("$", i3);
                        sb2.append((-1 == i || i < indexOf) ? substring.substring(i3) : substring.substring(i3, i));
                    } else {
                        sb2.append(substring);
                    }
                    if (-1 == i) {
                        break;
                    }
                } while (-1 != indexOf);
                str = sb2.toString();
            }
        }
        com.opos.cmn.an.f.a.b("Utils", "handleMacroInMonitorLinkUrl after=" + str);
        return str;
    }

    public static final String a(String str, String str2, String str3, String str4) {
        String str5 = "";
        if (!com.opos.cmn.an.d.a.a(str3)) {
            try {
                String d2 = d(str3);
                a.C0965a l = com.opos.mobad.service.d.a.a().l();
                String str6 = l != null ? l.f8685a : "";
                StringBuilder sb = new StringBuilder();
                sb.append(str6);
                sb.append(com.opos.cmn.an.b.d.a(d2));
                sb.append(str4);
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                str5 = com.opos.cmn.an.b.c.a(sb.toString());
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        com.opos.cmn.an.f.a.b("Utils", "jsSign=" + str5);
        return str5;
    }

    public static void a() {
        b.b = true;
        com.opos.cmn.an.f.a.b("Utils", "setSdkInitSuccess");
    }

    public static void a(Context context, String str, long j) {
        if (context != null) {
            try {
                if (com.opos.cmn.an.d.a.a(str)) {
                    return;
                }
                h(context).a(str, Long.valueOf(j));
                com.opos.cmn.an.f.a.b("Utils", "putRewardTime pkgName=" + str + ",timestamp=" + j);
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3, Callback callback, String str4) {
        try {
            c.a(context, str, str2, str3, callback, d.a.hnadsb, str4);
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4) {
        c.a(context, str, str2, str3, d.a.hnadsb, str4);
    }

    public static void a(c.b bVar) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("setCacheInterBaseAd=");
            sb.append(bVar != null ? bVar : com.igexin.push.core.b.m);
            com.opos.cmn.an.f.a.b("Utils", sb.toString());
            if (bVar != null) {
                d = new WeakReference<>(bVar);
            }
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
    }

    public static void a(String str) {
        b.f8135a = str;
        StringBuilder sb = new StringBuilder();
        sb.append("setAppId=");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        com.opos.cmn.an.f.a.b("Utils", sb.toString());
    }

    public static void a(boolean z) {
        b.e = z;
    }

    private static boolean a(int i) {
        if (i == 1 || i == 5 || i == 7 || i == 8) {
            return true;
        }
        com.opos.cmn.an.f.a.b("Utils", "isLinkType result:false");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (c(r4).equals(d(r4)) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.app.Activity r4) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "Utils"
            r2 = 0
            if (r4 == 0) goto L27
            java.lang.String r3 = d(r4)     // Catch: java.lang.Exception -> L20
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Exception -> L20
            if (r3 != 0) goto L22
            java.lang.String r3 = c(r4)     // Catch: java.lang.Exception -> L20
            java.lang.String r4 = d(r4)     // Catch: java.lang.Exception -> L20
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> L20
            if (r4 == 0) goto L27
            goto L22
        L20:
            r4 = move-exception
            goto L24
        L22:
            r2 = 1
            goto L27
        L24:
            com.opos.cmn.an.f.a.a(r1, r0, r4)
        L27:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "isCurrentActivity="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            com.opos.cmn.an.f.a.b(r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.g.a(android.app.Activity):boolean");
    }

    public static boolean a(Context context, String str) {
        boolean z = false;
        if (context != null) {
            try {
                if (!com.opos.cmn.an.d.a.a(str) && com.opos.cmn.an.h.d.a.d(context, str)) {
                    z = com.opos.cmn.an.h.d.a.e(context, str);
                }
            } catch (Exception e2) {
                com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("launchAppHomePage pkgName=");
        if (str == null) {
            str = com.igexin.push.core.b.m;
        }
        sb.append(str);
        sb.append(",result=");
        sb.append(z);
        com.opos.cmn.an.f.a.a("Utils", sb.toString());
        return z;
    }

    public static boolean a(com.opos.mobad.b bVar) {
        com.opos.cmn.an.f.a.b("Utils", "sWifiRemindAtCellular before=" + b.e);
        boolean z = true;
        try {
        } catch (Exception e2) {
            com.opos.cmn.an.f.a.a("Utils", "", (Throwable) e2);
        }
        if (b.e) {
            if (!bVar.n().e()) {
                b.e = false;
            }
            com.opos.cmn.an.f.a.b("Utils", "sWifiRemindAtCellular=" + z);
            return z;
        }
        z = false;
        com.opos.cmn.an.f.a.b("Utils", "sWifiRemindAtCellular=" + z);
        return z;
    }

    public static boolean a(com.opos.mobad.b bVar, AdItemData adItemData, a aVar) {
        return a(adItemData, aVar) && !"WIFI".equalsIgnoreCase(com.opos.cmn.an.h.c.a.f(bVar.b())) && a(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.opos.mobad.b r12, com.opos.mobad.model.data.AdItemData r13, com.opos.mobad.model.data.MaterialData r14, int[] r15) {
        /*
            java.lang.String r0 = "Utils"
            r1 = 0
            if (r12 == 0) goto L88
            if (r13 == 0) goto L88
            if (r14 == 0) goto L88
            java.lang.String r2 = r14.q()
            java.lang.String r14 = r14.i()
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L3b
            r4 = 1
            if (r3 != 0) goto L3d
            android.content.Context r3 = r12.b()     // Catch: java.lang.Exception -> L3b
            boolean r3 = b(r3, r2)     // Catch: java.lang.Exception -> L3b
            if (r3 == 0) goto L3d
            java.lang.String r6 = r13.g()     // Catch: java.lang.Exception -> L3b
            java.util.List r3 = r13.i()     // Catch: java.lang.Exception -> L3b
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Exception -> L3b
            r8 = r3
            com.opos.mobad.model.data.MaterialData r8 = (com.opos.mobad.model.data.MaterialData) r8     // Catch: java.lang.Exception -> L3b
            r9 = 1
            r11 = 0
            r5 = r12
            r7 = r13
            r10 = r15
            com.opos.mobad.cmn.func.b.e.c(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L3b
        L39:
            r1 = r4
            goto L5a
        L3b:
            r12 = move-exception
            goto L55
        L3d:
            android.content.Context r3 = r12.b()     // Catch: java.lang.Exception -> L3b
            boolean r3 = a(r3, r14)     // Catch: java.lang.Exception -> L3b
            if (r3 == 0) goto L5a
            java.util.List r3 = r13.i()     // Catch: java.lang.Exception -> L3b
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Exception -> L3b
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3     // Catch: java.lang.Exception -> L3b
            com.opos.mobad.cmn.func.b.e.a(r12, r13, r3, r4, r15)     // Catch: java.lang.Exception -> L3b
            goto L39
        L55:
            java.lang.String r13 = ""
            com.opos.cmn.an.f.a.a(r0, r13, r12)
        L5a:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "launchAppPage url="
            r12.append(r13)
            java.lang.String r13 = "null"
            if (r2 == 0) goto L69
            goto L6a
        L69:
            r2 = r13
        L6a:
            r12.append(r2)
            java.lang.String r15 = ",pkgName="
            r12.append(r15)
            if (r14 == 0) goto L75
            goto L76
        L75:
            r14 = r13
        L76:
            r12.append(r14)
            java.lang.String r13 = ",result="
            r12.append(r13)
            r12.append(r1)
            java.lang.String r12 = r12.toString()
            com.opos.cmn.an.f.a.a(r0, r12)
        L88:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.g.a(com.opos.mobad.b, com.opos.mobad.model.data.AdItemData, com.opos.mobad.model.data.MaterialData, int[]):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (2 == r3.i().get(0).I()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
    
        if (2 == r3.i().get(0).I()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (2 == r3.i().get(0).I()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        if (2 == r3.i().get(0).I()) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c6, code lost:
    
        if (2 == r3.i().get(0).I()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.opos.mobad.model.data.AdItemData r3, com.opos.mobad.cmn.func.b.a r4) {
        /*
            r0 = 0
            if (r3 == 0) goto Lca
            java.util.List r1 = r3.i()
            if (r1 == 0) goto Lca
            java.util.List r1 = r3.i()
            int r1 = r1.size()
            if (r1 <= 0) goto Lca
            int[] r1 = com.opos.mobad.cmn.func.b.g.AnonymousClass2.f8171a
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 1
            r2 = 2
            switch(r4) {
                case 1: goto La8;
                case 2: goto L87;
                case 3: goto L87;
                case 4: goto L87;
                case 5: goto L87;
                case 6: goto L87;
                case 7: goto L66;
                case 8: goto L45;
                case 9: goto L22;
                default: goto L20;
            }
        L20:
            goto Lca
        L22:
            java.util.List r4 = r3.i()
            java.lang.Object r4 = r4.get(r0)
            com.opos.mobad.model.data.MaterialData r4 = (com.opos.mobad.model.data.MaterialData) r4
            int r4 = r4.T()
            if (r2 != r4) goto Lca
            java.util.List r3 = r3.i()
            java.lang.Object r3 = r3.get(r0)
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3
            int r3 = r3.I()
            if (r2 != r3) goto Lca
        L42:
            r0 = r1
            goto Lca
        L45:
            java.util.List r4 = r3.i()
            java.lang.Object r4 = r4.get(r0)
            com.opos.mobad.model.data.MaterialData r4 = (com.opos.mobad.model.data.MaterialData) r4
            int r4 = r4.S()
            if (r2 != r4) goto Lca
            java.util.List r3 = r3.i()
            java.lang.Object r3 = r3.get(r0)
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3
            int r3 = r3.I()
            if (r2 != r3) goto Lca
            goto L42
        L66:
            java.util.List r4 = r3.i()
            java.lang.Object r4 = r4.get(r0)
            com.opos.mobad.model.data.MaterialData r4 = (com.opos.mobad.model.data.MaterialData) r4
            int r4 = r4.G()
            if (r2 != r4) goto Lca
            java.util.List r3 = r3.i()
            java.lang.Object r3 = r3.get(r0)
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3
            int r3 = r3.I()
            if (r2 != r3) goto Lca
            goto L42
        L87:
            java.util.List r4 = r3.i()
            java.lang.Object r4 = r4.get(r0)
            com.opos.mobad.model.data.MaterialData r4 = (com.opos.mobad.model.data.MaterialData) r4
            int r4 = r4.d()
            if (r2 != r4) goto Lca
            java.util.List r3 = r3.i()
            java.lang.Object r3 = r3.get(r0)
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3
            int r3 = r3.I()
            if (r2 != r3) goto Lca
            goto L42
        La8:
            java.util.List r4 = r3.i()
            java.lang.Object r4 = r4.get(r0)
            com.opos.mobad.model.data.MaterialData r4 = (com.opos.mobad.model.data.MaterialData) r4
            int r4 = r4.H()
            if (r2 != r4) goto Lca
            java.util.List r3 = r3.i()
            java.lang.Object r3 = r3.get(r0)
            com.opos.mobad.model.data.MaterialData r3 = (com.opos.mobad.model.data.MaterialData) r3
            int r3 = r3.I()
            if (r2 != r3) goto Lca
            goto L42
        Lca:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "isDownloaderTypeAd="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "Utils"
            com.opos.cmn.an.f.a.b(r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.g.a(com.opos.mobad.model.data.AdItemData, com.opos.mobad.cmn.func.b.a):boolean");
    }

    public static boolean a(AdItemData adItemData, MaterialData materialData) {
        if (adItemData != null && adItemData.F() == 1) {
            return true;
        }
        if (materialData == null) {
            return false;
        }
        String p = materialData.p();
        if (!TextUtils.isEmpty(p)) {
            try {
                String optString = new JSONObject(p).optString("adCat");
                if (!TextUtils.isEmpty(optString)) {
                    if ("3".equals(optString)) {
                        return true;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return a(materialData.d()) || a(materialData.H()) || a(materialData.G());
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002c, code lost:
    
        if (2 == r5.I()) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.opos.mobad.model.data.MaterialData r5) {
        /*
            java.lang.String r0 = "Utils"
            r1 = 0
            if (r5 == 0) goto L35
            int r2 = r5.G()     // Catch: java.lang.Exception -> L14
            r3 = 2
            r4 = 3
            if (r4 != r2) goto L16
            int r2 = r5.I()     // Catch: java.lang.Exception -> L14
            if (r3 == r2) goto L2e
            goto L16
        L14:
            r5 = move-exception
            goto L30
        L16:
            int r2 = r5.H()     // Catch: java.lang.Exception -> L14
            if (r4 != r2) goto L22
            int r2 = r5.I()     // Catch: java.lang.Exception -> L14
            if (r3 == r2) goto L2e
        L22:
            int r2 = r5.d()     // Catch: java.lang.Exception -> L14
            if (r4 != r2) goto L35
            int r5 = r5.I()     // Catch: java.lang.Exception -> L14
            if (r3 != r5) goto L35
        L2e:
            r1 = 1
            goto L35
        L30:
            java.lang.String r2 = ""
            com.opos.cmn.an.f.a.a(r0, r2, r5)
        L35:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r2 = "isMiddleDownloader result:"
            r5.append(r2)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            com.opos.cmn.an.f.a.b(r0, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.g.a(com.opos.mobad.model.data.MaterialData):boolean");
    }

    public static boolean a(Map<String, String> map) {
        return map != null && map.containsKey("isVisibleRect") && map.containsKey("isAttached");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r6 != 6) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int[] a(android.content.Context r5, int r6) {
        /*
            r0 = 2
            int[] r1 = new int[r0]
            r2 = 0
            r1[r2] = r2
            r3 = 1
            r1[r3] = r2
            r4 = 1080(0x438, float:1.513E-42)
            if (r6 == r3) goto L38
            if (r6 == r0) goto L2f
            r0 = 3
            if (r6 == r0) goto L26
            r0 = 5
            if (r6 == r0) goto L19
            r0 = 6
            if (r6 == r0) goto L26
            goto L3e
        L19:
            int r6 = com.opos.cmn.an.h.f.a.b(r5)
            r1[r2] = r6
            int r5 = com.opos.cmn.an.h.f.a.c(r5)
            r1[r3] = r5
            goto L3e
        L26:
            r1[r2] = r4
            int r5 = c(r5)
            r1[r3] = r5
            goto L3e
        L2f:
            r5 = 720(0x2d0, float:1.009E-42)
            r1[r2] = r5
            r5 = 600(0x258, float:8.41E-43)
            r1[r3] = r5
            goto L3e
        L38:
            r1[r2] = r4
            r5 = 171(0xab, float:2.4E-43)
            r1[r3] = r5
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.g.a(android.content.Context, int):int[]");
    }
}
