package com.tianmu.e.r.q.b0;

import com.tianmu.e.w.k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, a> f10913a = new HashMap();
    private final b b = new b();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Lock f10914a = new ReentrantLock();
        int b;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue<a> f10915a = new ArrayDeque();

        public a a() {
            a poll;
            synchronized (this.f10915a) {
                poll = this.f10915a.poll();
            }
            return poll == null ? new a() : poll;
        }

        public void a(a aVar) {
            synchronized (this.f10915a) {
                try {
                    if (this.f10915a.size() < 10) {
                        this.f10915a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = this.f10913a.get(str);
                if (aVar == null) {
                    aVar = this.b.a();
                    this.f10913a.put(str, aVar);
                }
                aVar.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f10914a.lock();
    }

    public void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) k.a(this.f10913a.get(str));
                int i = aVar.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.b);
                }
                int i2 = i - 1;
                aVar.b = i2;
                if (i2 == 0) {
                    a remove = this.f10913a.remove(str);
                    if (!remove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                    this.b.a(remove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f10914a.unlock();
    }
}
