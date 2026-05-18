package com.xiaomi.push.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.eh;
import com.xiaomi.push.ei;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class at {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, c> f12367a = new ConcurrentHashMap<>();

    public static class a extends XMPushService.j {
        public a() {
            super(17);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "RecordTimeManager clear";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo462a() {
            at.a().m788a();
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final at f12368a = new at();
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        long f12369a;
        long b;
        long c;
        long d;

        private c() {
        }

        public long a() {
            long j = this.c;
            long j2 = this.b;
            if (j > j2) {
                return j - j2;
            }
            return 0L;
        }

        public long b() {
            long j = this.d;
            long j2 = this.c;
            if (j > j2) {
                return j - j2;
            }
            return 0L;
        }
    }

    public static at a() {
        return b.f12368a;
    }

    public void b(String str, long j) {
        c remove = this.f12367a.remove(str);
        if (remove != null) {
            remove.d = j;
            a(str, remove);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m788a() {
        if (this.f12367a.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, c>> it = this.f12367a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, c> next = it.next();
            if (next != null && next.getValue() != null) {
                c value = next.getValue();
                if (Math.abs(SystemClock.elapsedRealtime() - value.b) > 10000) {
                    a(next.getKey(), value);
                }
            }
            it.remove();
        }
    }

    public void a(String str, long j) {
        c cVar = this.f12367a.get(str);
        if (cVar != null) {
            cVar.c = j;
        }
    }

    public void a(String str, long j, long j2) {
        c cVar = new c();
        cVar.f12369a = j2;
        cVar.b = j;
        this.f12367a.put(str, cVar);
    }

    private void a(String str, c cVar) {
        if (TextUtils.isEmpty(str) || cVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("xmsfVC", Long.valueOf(cVar.f12369a));
        hashMap.put("packetId", str);
        hashMap.put("pTime", Long.valueOf(cVar.a()));
        hashMap.put("bTime", Long.valueOf(cVar.b()));
        ei.a().a(new eh("msg_process_time", hashMap));
    }
}
