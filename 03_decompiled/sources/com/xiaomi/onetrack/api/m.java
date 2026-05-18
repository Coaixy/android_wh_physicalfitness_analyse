package com.xiaomi.onetrack.api;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.CrashAnalysis;
import com.xiaomi.onetrack.OnMainThreadException;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;
import com.xiaomi.onetrack.util.DeviceUtil;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11903a = ijiami_1011.s.s.s.d(new byte[]{45, 90, 6, 103, 74, 3, 2, 14, 123, 93, 71}, "b4c38b");
    private static ExecutorService c;
    private j b;
    private Context d;
    private k e;
    private Configuration f;
    private OneTrack.ICommonPropertyProvider g;
    private OneTrack.IEventHook h;
    private com.xiaomi.onetrack.util.v i;
    private boolean j = false;

    public m(Context context, Configuration configuration) {
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.f = configuration;
        c(applicationContext);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 89, 87, 96, 70, 82, 2, 14, 123, 93, 71, 70, 89, 89, 91, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 9, 65}, "072443"));
        sb.append(configuration.toString());
        ijiami_1011.s.s.s.d(new byte[]{41, 10, 6, 48, 71, 0, 2, 14, 123, 93, 71}, "fdcd5a");
        ijiami_1011.s.s.s.d(new byte[]{124, 92, 6, 50, SignedBytes.MAX_POWER_OF_TWO, 87, 2, 14, 123, 93, 71}, "32cf26");
        ijiami_1011.s.s.s.d(new byte[]{119, 8, 81, 102, SignedBytes.MAX_POWER_OF_TWO, 82, 2, 14, 123, 93, 71, 70, 75, 2, 95, Ascii.DC2, 68, 86, 19, 69, 8, 16, 5, 72, 9, 72, 6}, "8f4223");
        com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{41, 15, 3, 54, Ascii.ETB, 4, 2, 14, 123, 93, 71}, "fafbee"), ijiami_1011.s.s.s.d(new byte[]{33, SignedBytes.MAX_POWER_OF_TWO, 11, 95, 82, 37, 14, 11, 84, 89, 80, 72, 45, 90, 43, 94, 83, 15, 91, 17, SignedBytes.MAX_POWER_OF_TWO, 69, 82}, "c5b36f"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject f(String str) {
        try {
            OneTrack.ICommonPropertyProvider iCommonPropertyProvider = this.g;
            JSONObject a2 = com.xiaomi.onetrack.util.r.a(iCommonPropertyProvider != null ? iCommonPropertyProvider.getDynamicProperty(str) : null, false);
            String a3 = com.xiaomi.onetrack.util.k.a(com.xiaomi.onetrack.util.r.a(this.f));
            return com.xiaomi.onetrack.util.r.a(a2, !TextUtils.isEmpty(a3) ? new JSONObject(a3) : null);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{85, 93, 17, 112, 87, 91, 12, 10, 92, 96, 69, 9, 66, 93, Ascii.ETB, 71, 65, 12, 65}, "28e386") + e.toString());
            return null;
        }
    }

    private static boolean i() {
        int i;
        try {
            i = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(ijiami_1011.s.s.s.d(new byte[]{86, 11, 92, Ascii.US, 95, 13, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 89, Ascii.GS, 69, 88, 81, Ascii.ETB}, "5d112d"), 0).versionCode;
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{93, 70, 98, 65, 65, 65, 14, Ascii.ETB, 70, 117, 90, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 76, 116, 66, 84, 95, Ascii.NAK, 69, 87, 66, 69, 9, 70, 15}, "451411") + th.getMessage());
        }
        if (i >= 2020062900) {
            return true;
        }
        com.xiaomi.onetrack.util.p.a(f11903a, ijiami_1011.s.s.s.d(new byte[]{65, 76, 74, 77, 87, 15, 65, 4, 92, 81, 91, Ascii.US, 70, 92, 90, 74, Ascii.DC2, Ascii.DC4, 4, Ascii.ETB, 65, 89, 88, 8, 8, Ascii.NAK}, "25992b") + i);
        return false;
    }

    private boolean j() {
        try {
            if (TextUtils.isEmpty(this.f.getAdEventAppId()) || OneTrack.isUseSystemNetTrafficOnly()) {
                return true;
            }
            int i = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(ijiami_1011.s.s.s.d(new byte[]{81, 94, 93, 79, 88, 15, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 94, 72, 68, 8, 86, Ascii.NAK}, "210a5f"), 0).versionCode;
            com.xiaomi.onetrack.util.p.a(f11903a, ijiami_1011.s.s.s.d(new byte[]{71, Ascii.FS, 67, Ascii.NAK, 80, 90, 65, 4, 92, 81, 91, Ascii.US, SignedBytes.MAX_POWER_OF_TWO, 12, 83, Ascii.DC2, Ascii.NAK, 65, 4, Ascii.ETB, 65, 89, 88, 8, 14, 69}, "4e0a57") + i);
            return i >= 2022042900;
        } catch (Throwable th) {
            com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{90, 66, 99, 16, 69, 66, 14, Ascii.ETB, 70, 113, 83, 43, 92, 95, 89, 17, 90, SignedBytes.MAX_POWER_OF_TWO, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 9}, "310e52") + th.getMessage());
            return true;
        }
    }

    private void k() {
        c.execute(new ac(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (com.xiaomi.onetrack.c.i.d()) {
            c.execute(new ad(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            if (this.f.getMode() != OneTrack.Mode.APP) {
                return;
            }
            long d = com.xiaomi.onetrack.f.a.d();
            String a2 = a(d, com.xiaomi.onetrack.f.a.c());
            String A = com.xiaomi.onetrack.util.aa.A();
            if (TextUtils.isEmpty(A)) {
                com.xiaomi.onetrack.util.aa.j(a2);
                return;
            }
            JSONObject jSONObject = new JSONObject(A);
            long optLong = jSONObject.optLong(ijiami_1011.s.s.s.d(new byte[]{91, 4, 17, SignedBytes.MAX_POWER_OF_TWO, 58, 70, 4, Ascii.ETB, 109, 83, 88, 2, 82}, "7eb4e0"));
            String optString = jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{92, 83, 68, 76, 103, Ascii.DC2, 4, Ascii.ETB, 109, 94, 86, 11, 85}, "02788d"));
            if (optLong != d) {
                com.xiaomi.onetrack.util.aa.j(a2);
                this.b.a(ijiami_1011.s.s.s.d(new byte[]{9, 89, 93, Ascii.DC2, 19, 4, 2, 14, 109, 69, 71, 1, Ascii.DC4, 86, 92, 3}, "f78fae"), h.a(optLong, optString, d, com.xiaomi.onetrack.f.a.f(), this.f, this.h, this.i, this.j));
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{77, 17, 5, 0, 93, 52, 17, 2, SignedBytes.MAX_POWER_OF_TWO, 81, 83, 3, 124, Ascii.NAK, 1, 13, 66, 65, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 92, Ascii.EM}, "9cdc6a") + e.toString());
        }
    }

    public void c() {
        DeviceUtil.e();
    }

    private String a(long j, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{94, 85, 69, SignedBytes.MAX_POWER_OF_TWO, 103, Ascii.DC4, 4, Ascii.ETB, 109, 94, 86, 11, 87}, "24648b"), str);
        jSONObject.put(ijiami_1011.s.s.s.d(new byte[]{10, 89, 17, 16, 104, Ascii.NAK, 4, Ascii.ETB, 109, 83, 88, 2, 3}, "f8bd7c"), j);
        return jSONObject.toString();
    }

    private void c(Context context) {
        j amVar;
        com.xiaomi.onetrack.util.p.a();
        com.xiaomi.onetrack.util.q.a(this.f.isInternational(), this.f.getRegion(), this.f.getMode());
        if (c == null) {
            c = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        this.i = new com.xiaomi.onetrack.util.v(this.f);
        if (com.xiaomi.onetrack.util.q.a() && g() && e()) {
            com.xiaomi.onetrack.util.o.a().a(Boolean.TRUE);
            amVar = new ao(this.f, this.i);
        } else {
            com.xiaomi.onetrack.util.o.a().a(Boolean.FALSE);
            amVar = new am(context, this.f, this.i);
        }
        this.b = amVar;
        if (this.f.getMode() == OneTrack.Mode.APP) {
            com.xiaomi.onetrack.util.q.a(this.f.isOverrideMiuiRegionSetting());
            d(context);
            if (this.f.isExceptionCatcherEnable()) {
                CrashAnalysis.start(context, this);
                if (!CrashAnalysis.isSupport()) {
                    k kVar = new k();
                    this.e = kVar;
                    kVar.a();
                }
            }
        }
        c.execute(new n(this));
    }

    private void d(Context context) {
        ((Application) context).registerActivityLifecycleCallbacks(new r(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z) {
        c.execute(new v(this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        c.execute(new s(this));
    }

    private boolean g() {
        if (com.xiaomi.onetrack.util.p.f12021a) {
            com.xiaomi.onetrack.util.p.a(f11903a, ijiami_1011.s.s.s.d(new byte[]{3, 88, 85, 80, 95, 85, 91}, "f64230") + h() + ijiami_1011.s.s.s.d(new byte[]{67, 10, Ascii.DC2, 101, 67, 68, 17, 10, SignedBytes.MAX_POWER_OF_TWO, 68, 114, 11, 19, Ascii.ETB, Ascii.CAN, 115, SignedBytes.MAX_POWER_OF_TWO, 81, 15, 17, 8, 16}, "cca664") + i() + ijiami_1011.s.s.s.d(new byte[]{106, 11, 65, 55, 16, 68, 17, 10, SignedBytes.MAX_POWER_OF_TWO, 68, 118, 2, 120, 13, 92, 13, 17, 91, 19, 77, Ascii.ESC, 10}, "5b2de4") + j());
        }
        return h() && i() && j();
    }

    private boolean h() {
        int componentEnabledSetting;
        try {
            componentEnabledSetting = com.xiaomi.onetrack.f.a.b().getPackageManager().getComponentEnabledSetting(new ComponentName(ijiami_1011.s.s.s.d(new byte[]{85, 13, 85, 72, 95, 89, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 90, Ascii.ESC, 76, 15, 81, 67}, "6b8f20"), ijiami_1011.s.s.s.d(new byte[]{1, 90, 11, 26, 88, 80, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 14, 76, Ascii.DC2, 93, 86, 74, 79, 10, 92, 85, 67, Ascii.DC4, 3, 86, 13, 26, 122, 87, 4, 49, SignedBytes.MAX_POWER_OF_TWO, 81, 84, 13, 49, 80, Ascii.DC4, 66, 92, 90, 4}, "b5f459")));
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{81, 13, 2, 86, 13, 0, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 14}, "4cc4ae") + e.toString());
        }
        return componentEnabledSetting == 1 || componentEnabledSetting == 0;
    }

    public String b() {
        if (com.xiaomi.onetrack.util.w.a()) {
            throw new OnMainThreadException(ijiami_1011.s.s.s.d(new byte[]{113, 86, 12, Ascii.DC2, 71, 16, 2, 4, 94, 92, Ascii.ETB, Ascii.DC2, 90, 94, 17, Ascii.NAK, 94, 85, Ascii.NAK, 13, 93, 84, Ascii.ETB, 9, 92, Ascii.ETB, 15, 84, 90, 94, 65, 17, 90, 66, 82, 7, 86}, "27b530"));
        }
        return com.xiaomi.onetrack.util.o.a().b();
    }

    private boolean e() {
        if (this.f.isOverrideMiuiRegionSetting()) {
            return TextUtils.equals(com.xiaomi.onetrack.util.q.j(), this.f.getRegion());
        }
        return true;
    }

    public String a(Context context) {
        if (com.xiaomi.onetrack.util.w.a()) {
            throw new OnMainThreadException(ijiami_1011.s.s.s.d(new byte[]{117, 87, 87, 19, 17, Ascii.NAK, 2, 4, 94, 92, Ascii.ETB, Ascii.DC2, 94, 95, 74, Ascii.DC4, 8, 80, Ascii.NAK, 13, 93, 84, Ascii.ETB, 9, 88, Ascii.SYN, 84, 85, 12, 91, 65, 17, 90, 66, 82, 7, 82}, "6694e5"));
        }
        return DeviceUtil.j(context);
    }

    public String b(Context context) {
        if (com.xiaomi.onetrack.util.w.a()) {
            throw new OnMainThreadException(ijiami_1011.s.s.s.d(new byte[]{112, 83, 86, 70, 69, 68, 2, 4, 94, 92, Ascii.ETB, Ascii.DC2, 91, 91, 75, 65, 92, 1, Ascii.NAK, 13, 93, 84, Ascii.ETB, 9, 93, Ascii.DC2, 85, 0, 88, 10, 65, 17, 90, 66, 82, 7, 87}, "328a1d"));
        }
        return DeviceUtil.k(context);
    }

    public void d(boolean z) {
        com.xiaomi.onetrack.util.oaid.a.a().a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str) {
        if (ijiami_1011.s.s.s.d(new byte[]{94, 10, 92, 67, 70, 84, 2, 14, 109, 84, 86, 19}, "1d9745").equals(str) || ijiami_1011.s.s.s.d(new byte[]{19, 89, 84, 79}, "e018b8").equals(str) || ijiami_1011.s.s.s.d(new byte[]{13, Ascii.ETB, 108, 94, 11, 2, 8, 11}, "bc32de").equals(str) || ijiami_1011.s.s.s.d(new byte[]{89, 71, 58, 84, 10, 80, 14, 16, 70}, "63e8e7").equals(str)) {
            return false;
        }
        boolean a2 = com.xiaomi.onetrack.util.r.a(str);
        if (!a2) {
            com.xiaomi.onetrack.util.p.b(f11903a, String.format(ijiami_1011.s.s.s.d(new byte[]{42, 15, 66, 87, 13, 88, 5, 69, 87, 70, 82, 8, Ascii.ETB, 15, 85, 91, 4, 11, 65, SignedBytes.MAX_POWER_OF_TWO, 65, Ascii.RS, Ascii.ETB, 35, Ascii.NAK, 4, 90, 66, 15, 80, 12, 0, Ascii.DC2, 83, 86, 8, 67, 14, 90, 90, Ascii.CAN, 17, 2, 10, 92, 67, 94, Ascii.NAK, Ascii.ETB, 65, 91, 80, 65, 95, Ascii.DC4, 8, 80, 85, 69, Ascii.NAK, 79, 65, 88, 83, Ascii.NAK, 69, 4, Ascii.ETB, 65, Ascii.FS, Ascii.ETB, 19, 13, 5, 81, 68, Ascii.DC2, 82, 14, Ascii.ETB, 87, 67, Ascii.ETB, 74, 2, 15, 80, Ascii.SYN, 2, 80, 15, 69, 92, 95, 67, 70, 16, Ascii.NAK, 85, 68, Ascii.NAK, 17, Ascii.SYN, 12, 70, 88, Ascii.ETB, 7, 67, 15, 65, 91, 3, 84, 19, 69, 93, 66, Ascii.ETB, 68, 12, 15, 81, 66, 19, 80, 2, 14, 109, Ascii.DC2, Ascii.ETB, 9, 17, 65, Ascii.SYN, 89, Ascii.NAK, 110, 67}, "ca46a1"), str));
        }
        return !a2;
    }

    public String a(Intent intent) {
        if (com.xiaomi.onetrack.util.w.a()) {
            throw new OnMainThreadException(ijiami_1011.s.s.s.d(new byte[]{37, 4, 13, Ascii.NAK, 77, Ascii.NAK, 2, 4, 94, 92, Ascii.ETB, Ascii.DC2, 14, 12, 16, Ascii.DC2, 84, 80, Ascii.NAK, 13, 93, 84, Ascii.ETB, 9, 8, 69, 14, 83, 80, 91, 65, 17, 90, 66, 82, 7, 2}, "fec295"));
        }
        if (intent != null && a.a().c()) {
            return a.a().a(intent);
        }
        com.xiaomi.onetrack.util.p.b(f11903a, ijiami_1011.s.s.s.d(new byte[]{122, 87, SignedBytes.MAX_POWER_OF_TWO, 70, 89, 91, 13, 10, 69, 85, 83, 70, SignedBytes.MAX_POWER_OF_TWO, 87, Ascii.DC4, 5, 89, 91, 13, 73, 91, 94, 67, 3, 90, 76, Ascii.DC4, 15, 75, Ascii.ETB, 15, 16, 94, 92, Ascii.ETB, 9, 70, Ascii.CAN, 122, 9, 76, Ascii.ETB, Ascii.DC2, Ascii.NAK, 87, 83, 94, 0, 77, Ascii.CAN, SignedBytes.MAX_POWER_OF_TWO, 14, 93, Ascii.ETB, 17, 4, 81, 91, 86, 1, 81, Ascii.CAN, 90, 7, 85, 82}, "484f87"));
        return "";
    }

    public void c(String str) {
        c.execute(new aa(this, str));
    }

    public boolean d() {
        return DeviceUtil.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d(String str) {
        boolean a2 = com.xiaomi.onetrack.util.r.a(str);
        if (!a2) {
            com.xiaomi.onetrack.util.p.b(f11903a, String.format(ijiami_1011.s.s.s.d(new byte[]{113, 10, 66, 80, 95, 12, 5, 69, 87, 70, 82, 8, 76, 10, 85, 92, 86, 95, 65, SignedBytes.MAX_POWER_OF_TWO, 65, Ascii.RS, Ascii.ETB, 35, 78, 1, 90, 69, 93, 4, 12, 0, Ascii.DC2, 83, 86, 8, Ascii.CAN, 11, 90, 93, 74, 69, 2, 10, 92, 67, 94, Ascii.NAK, 76, 68, 91, 87, 19, 11, Ascii.DC4, 8, 80, 85, 69, Ascii.NAK, Ascii.DC4, 68, 88, 84, 71, 17, 4, Ascii.ETB, 65, Ascii.FS, Ascii.ETB, 19, 86, 0, 81, 67, SignedBytes.MAX_POWER_OF_TWO, 6, 14, Ascii.ETB, 87, 67, Ascii.ETB, 74, 89, 10, 80, 17, 80, 4, 15, 69, 92, 95, 67, 70, 75, 16, 85, 67, 71, 69, Ascii.SYN, 12, 70, 88, Ascii.ETB, 7, Ascii.CAN, 10, 65, 92, 81, 0, 19, 69, 93, 66, Ascii.ETB, 68, 87, 10, 81, 69, 65, 4, 2, 14, 109, Ascii.DC2, Ascii.ETB, 9, 74, 68, Ascii.SYN, 94, 71, 58, 67}, "8d413e"), str));
        }
        return !a2;
    }

    public void a() {
        c.execute(new x(this));
    }

    public void b(String str) {
        c.execute(new z(this, str));
    }

    public void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        c.execute(new w(this, map));
    }

    public void a(OneTrack.ICommonPropertyProvider iCommonPropertyProvider) {
        this.g = iCommonPropertyProvider;
    }

    public void b(Map<String, ? extends Number> map) {
        c.execute(new o(this, map));
    }

    public void c(boolean z) {
        this.j = z;
    }

    public void a(OneTrack.IEventHook iEventHook) {
        this.h = iEventHook;
        this.i.a(iEventHook);
    }

    public void b(boolean z) {
        if (this.f.isUseCustomPrivacyPolicy()) {
            c.execute(new ae(this, z));
        }
    }

    public void a(ServiceQualityEvent serviceQualityEvent) {
        if (serviceQualityEvent == null) {
            return;
        }
        c.execute(new ab(this, serviceQualityEvent));
    }

    public void a(String str) {
        c.execute(new ah(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j) {
        c.execute(new u(this, str, j));
    }

    public void a(String str, OneTrack.UserIdType userIdType, Map<String, Object> map, boolean z) {
        c.execute(new al(this, str, userIdType, z, map));
    }

    public void a(String str, Number number) {
        c.execute(new p(this, str, number));
    }

    public void a(String str, Object obj) {
        c.execute(new ak(this, obj, str));
    }

    public void a(String str, String str2, String str3, String str4, String str5, long j) {
        c.execute(new ai(this, str, str2, str3, str5, str4, j));
    }

    public void a(String str, String str2, Map<String, Object> map) {
        c.execute(new y(this, str2, map, str));
    }

    public void a(String str, Map<String, Object> map) {
        c.execute(new af(this, str, map));
    }

    public void a(String str, Map<String, Object> map, List<String> list) {
        c.execute(new ag(this, str, map, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z) {
        c.execute(new t(this, str, z));
    }

    public void a(Map<String, Object> map) {
        c.execute(new aj(this, map));
    }

    public void a(Map<String, Object> map, boolean z) {
        c.execute(new q(this, z, map));
    }

    public void a(boolean z) {
        com.xiaomi.onetrack.util.p.f12021a = z;
    }
}
