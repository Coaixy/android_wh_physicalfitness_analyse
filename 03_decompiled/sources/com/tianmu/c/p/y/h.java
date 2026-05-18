package com.tianmu.c.p.y;

import java.io.PrintStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private static volatile h b;

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, b> f10787a = new ConcurrentHashMap();

    private h() {
        System.out.println("TaskQueueManager initialized as singleton");
    }

    public static h a() {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    private void a(String str) {
        b bVar = this.f10787a.get(str);
        if (bVar == null || bVar.a() != 0 || bVar.b()) {
            return;
        }
        synchronized (this.f10787a) {
            try {
                b bVar2 = this.f10787a.get(str);
                if (bVar2 != null && bVar2.a() == 0 && !bVar2.b()) {
                    bVar2.c();
                    this.f10787a.remove(str);
                    System.out.println("Cleaned up empty queue for key: " + str);
                }
            } finally {
            }
        }
    }

    public void a(String str, String str2, a aVar, d dVar) {
        if (str == null || str2 == null || aVar == null) {
            throw new IllegalArgumentException("Key, taskId and asyncTask cannot be null");
        }
        c cVar = new c(str, str2, aVar, dVar);
        b bVar = this.f10787a.get(str);
        if (bVar == null) {
            synchronized (this.f10787a) {
                try {
                    bVar = this.f10787a.get(str);
                    if (bVar == null) {
                        bVar = new b(str, this);
                        this.f10787a.put(str, bVar);
                    }
                } finally {
                }
            }
        }
        bVar.a(cVar);
    }

    public void a(String str, String str2, boolean z, Object obj, Throwable th) {
        PrintStream printStream;
        String str3;
        if (z) {
            printStream = System.out;
            str3 = "Async task completed - Key: " + str + ", Task: " + str2 + ", Result: " + obj;
        } else {
            printStream = System.err;
            str3 = "Async task failed - Key: " + str + ", Task: " + str2 + ", Error: " + th.getMessage();
        }
        printStream.println(str3);
        a(str);
    }
}
