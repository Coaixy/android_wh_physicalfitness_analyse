package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.af;
import com.xiaomi.push.bx;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bo {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bo f12080a;

    /* renamed from: a, reason: collision with other field name */
    private Context f189a;

    /* renamed from: a, reason: collision with other field name */
    private by f191a;

    /* renamed from: a, reason: collision with other field name */
    private bz f192a;
    private String e;
    private String f;

    /* renamed from: a, reason: collision with other field name */
    private final String f193a = "push_stat_sp";

    /* renamed from: b, reason: collision with other field name */
    private final String f194b = "upload_time";

    /* renamed from: c, reason: collision with other field name */
    private final String f195c = "delete_time";
    private final String d = "check_time";

    /* renamed from: a, reason: collision with other field name */
    private af.a f190a = new af.a() { // from class: com.xiaomi.push.bo.1
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo266a() {
            return "10052";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== mUploadJob");
            if (bo.this.f192a != null) {
                bo.this.f192a.a(bo.this.f189a);
                bo.this.b("upload_time");
            }
        }
    };
    private af.a b = new af.a() { // from class: com.xiaomi.push.bo.2
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo266a() {
            return "10054";
        }

        @Override // java.lang.Runnable
        public void run() {
            com.xiaomi.channel.commonutils.logger.b.c("exec== DbSizeControlJob");
            bx.a(bo.this.f189a).a(new bq(bo.this.c(), new WeakReference(bo.this.f189a)));
            bo.this.b("check_time");
        }
    };
    private af.a c = new af.a() { // from class: com.xiaomi.push.bo.3
        @Override // com.xiaomi.push.af.a
        /* renamed from: a */
        public String mo266a() {
            return "10053";
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bo.this.f192a != null) {
                bo.this.f192a.b(bo.this.f189a);
                bo.this.b("delete_time");
            }
        }
    };

    private bo(Context context) {
        this.f189a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f189a.getDatabasePath(bp.f197a).getAbsolutePath();
    }

    public String b() {
        return this.f;
    }

    public static bo a(Context context) {
        if (f12080a == null) {
            synchronized (bo.class) {
                try {
                    if (f12080a == null) {
                        f12080a = new bo(context);
                    }
                } finally {
                }
            }
        }
        return f12080a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        SharedPreferences.Editor edit = this.f189a.getSharedPreferences("push_stat_sp", 0).edit();
        edit.putLong(str, System.currentTimeMillis());
        p.a(edit);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m274a() {
        return this.e;
    }

    public void a(bx.a aVar) {
        bx.a(this.f189a).a(aVar);
    }

    public void a(gk gkVar) {
        if (a() && com.xiaomi.push.service.az.a(gkVar.e())) {
            a(bu.a(this.f189a, c(), gkVar));
        }
    }

    public void a(String str) {
        if (a() && !TextUtils.isEmpty(str)) {
            a(ca.a(this.f189a, str));
        }
    }

    public void a(String str, String str2, Boolean bool) {
        if (this.f191a != null) {
            if (bool.booleanValue()) {
                this.f191a.a(this.f189a, str2, str);
            } else {
                this.f191a.b(this.f189a, str2, str);
            }
        }
    }

    private boolean a() {
        return com.xiaomi.push.service.ah.a(this.f189a).a(gl.StatDataSwitch.a(), true);
    }
}
