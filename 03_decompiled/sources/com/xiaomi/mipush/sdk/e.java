package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.gl;
import com.xiaomi.push.service.ah;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements AbstractPushManager {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f11813a;

    /* renamed from: a, reason: collision with other field name */
    private Context f90a;

    /* renamed from: a, reason: collision with other field name */
    private PushConfiguration f91a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f93a = false;

    /* renamed from: a, reason: collision with other field name */
    private Map<d, AbstractPushManager> f92a = new HashMap();

    /* renamed from: com.xiaomi.mipush.sdk.e$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11815a;

        static {
            int[] iArr = new int[d.values().length];
            f11815a = iArr;
            try {
                iArr[d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11815a[d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11815a[d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11815a[d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private e(Context context) {
        this.f90a = context.getApplicationContext();
    }

    public boolean b(d dVar) {
        int i = AnonymousClass2.f11815a[dVar.ordinal()];
        boolean z = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f91a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        }
        if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f91a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        }
        if (i == 3) {
            PushConfiguration pushConfiguration3 = this.f91a;
            if (pushConfiguration3 != null) {
                z = pushConfiguration3.getOpenCOSPush();
            }
        } else if (i != 4) {
            return false;
        }
        PushConfiguration pushConfiguration4 = this.f91a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : z;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : assemble push register");
        if (this.f92a.size() <= 0) {
            a();
        }
        if (this.f92a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f92a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            f.m178a(this.f90a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        com.xiaomi.channel.commonutils.logger.b.m131a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f92a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f92a.clear();
    }

    public AbstractPushManager a(d dVar) {
        return this.f92a.get(dVar);
    }

    public static e a(Context context) {
        if (f11813a == null) {
            synchronized (e.class) {
                try {
                    if (f11813a == null) {
                        f11813a = new e(context);
                    }
                } finally {
                }
            }
        }
        return f11813a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a() {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.e.a():void");
    }

    public void a(PushConfiguration pushConfiguration) {
        this.f91a = pushConfiguration;
        this.f93a = ah.a(this.f90a).a(gl.AggregatePushSwitch.a(), true);
        if (this.f91a.getOpenHmsPush() || this.f91a.getOpenFCMPush() || this.f91a.getOpenCOSPush() || this.f91a.getOpenFTOSPush()) {
            ah.a(this.f90a).a(new ah.a(101, "assemblePush") { // from class: com.xiaomi.mipush.sdk.e.1
                @Override // com.xiaomi.push.service.ah.a
                public void onCallback() {
                    boolean a2 = ah.a(e.this.f90a).a(gl.AggregatePushSwitch.a(), true);
                    if (e.this.f93a != a2) {
                        e.this.f93a = a2;
                        f.b(e.this.f90a);
                    }
                }
            });
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m175a(d dVar) {
        this.f92a.remove(dVar);
    }

    public void a(d dVar, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f92a.containsKey(dVar)) {
                this.f92a.remove(dVar);
            }
            this.f92a.put(dVar, abstractPushManager);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m176a(d dVar) {
        return this.f92a.containsKey(dVar);
    }
}
