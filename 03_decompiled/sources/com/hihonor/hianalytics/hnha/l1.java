package com.hihonor.hianalytics.hnha;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.Calendar;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f5098a = false;
    private volatile long b = 0;
    private a c = null;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f5099a = UUID.randomUUID().toString().replace("-", "");
        boolean b;
        private long c;

        public a(long j) {
            this.f5099a += BundleUtil.UNDERLINE_TAG + j;
            this.c = j;
            this.b = true;
            l1.this.f5098a = false;
        }

        private void a(long j) {
            j2.c("SessionWrapper", "getNewSession() session is flush!");
            String uuid = UUID.randomUUID().toString();
            this.f5099a = uuid;
            this.f5099a = uuid.replace("-", "");
            this.f5099a += BundleUtil.UNDERLINE_TAG + j;
            this.c = j;
            this.b = true;
        }

        public void b(long j) {
            if (l1.this.f5098a) {
                l1.this.f5098a = false;
                a(j);
            } else if (b(this.c, j) || a(this.c, j)) {
                a(j);
            } else {
                this.c = j;
                this.b = false;
            }
        }

        private boolean a(long j, long j2) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j2);
            return (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) ? false : true;
        }

        private boolean b(long j, long j2) {
            return j2 - j >= 1800000;
        }
    }

    public void a() {
        this.c = null;
        this.b = 0L;
        this.f5098a = false;
    }

    public String b() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.f5099a;
        }
        j2.g("SessionWrapper", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public synchronized void c(long j) {
        this.f5098a = true;
        this.b = j;
    }

    public synchronized void a(long j) {
        if (this.b == 0) {
            j2.g("SessionWrapper", "OnBackground() need to be called before!");
        } else {
            this.f5098a = j - this.b > 30000;
            this.b = 0L;
        }
    }

    public void b(long j) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.b(j);
        } else {
            j2.c("SessionWrapper", "Session is first flush");
            this.c = new a(j);
        }
    }

    public boolean c() {
        a aVar = this.c;
        if (aVar != null) {
            return aVar.b;
        }
        j2.g("SessionWrapper", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }
}
