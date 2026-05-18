package com.igexin.c.a.d;

import com.igexin.c.a.d.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e<E extends f> {
    static final /* synthetic */ boolean h = true;
    private static final String i = "ScheduleQueue";

    /* renamed from: a, reason: collision with root package name */
    final transient ReentrantLock f5982a;
    final transient Condition b;
    final TreeSet<E> c;
    final AtomicInteger d;
    int e;
    g f;
    public final AtomicLong g;
    private long j;

    public e(Comparator<? super E> comparator, g gVar) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f5982a = reentrantLock;
        this.b = reentrantLock.newCondition();
        this.d = new AtomicInteger(0);
        this.g = new AtomicLong(-1L);
        this.c = new TreeSet<>(comparator);
        this.f = gVar;
    }

    private E b() {
        try {
            return this.c.first();
        } catch (NoSuchElementException unused) {
            return null;
        }
    }

    private E c() {
        E b = b();
        if (b == null) {
            return null;
        }
        if (this.c.remove(b)) {
            return b;
        }
        com.igexin.c.a.c.a.a(i, "Queue Poll Error@");
        return null;
    }

    /* JADX WARN: Finally extract failed */
    private E d() {
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            E b = b();
            if (b != null) {
                if (b.a(TimeUnit.MILLISECONDS) > 0) {
                    b.N |= 134217728;
                } else {
                    b.N &= 1090519038;
                }
                if (b.N >= 0) {
                    E c = c();
                    if (!h && c == null) {
                        throw new AssertionError();
                    }
                    if (!e()) {
                        this.b.signalAll();
                    }
                    reentrantLock.unlock();
                    return c;
                }
            }
            reentrantLock.unlock();
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    private boolean e() {
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            return this.c.isEmpty();
        } finally {
            reentrantLock.unlock();
        }
    }

    private void f() {
        this.c.clear();
    }

    public final int a(E e, long j, TimeUnit timeUnit) {
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            if (!this.c.contains(e)) {
                reentrantLock.unlock();
                return -1;
            }
            this.c.remove(e);
            e.w = System.currentTimeMillis() + TimeUnit.MILLISECONDS.convert(j, timeUnit);
            e.hashCode();
            e.a(TimeUnit.SECONDS);
            return a((e<E>) e) ? 1 : -2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final E a() throws InterruptedException {
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lockInterruptibly();
        while (true) {
            try {
                E b = b();
                if (b != null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long a2 = b.a(timeUnit);
                    boolean z = b.m || b.n;
                    if (a2 <= 0 || z) {
                        break;
                    }
                    b.hashCode();
                    TimeUnit.SECONDS.convert(a2, timeUnit);
                    this.g.set(b.w);
                    boolean z2 = this.f.D;
                    b.hashCode();
                    if (this.f.D) {
                        this.f.a(b.w);
                    }
                    this.b.awaitNanos(a2);
                } else {
                    this.d.set(1);
                    this.e = 0;
                    this.b.await();
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        E c = c();
        if (!h && c == null) {
            throw new AssertionError();
        }
        if (!e()) {
            this.b.signalAll();
        }
        if (this.j > 0) {
            System.currentTimeMillis();
        }
        this.g.set(-1L);
        reentrantLock.unlock();
        return c;
    }

    public final boolean b(E e) {
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            if (this.c.contains(e) && this.c.remove(e)) {
                return a((e<E>) e);
            }
            reentrantLock.unlock();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c(E e) {
        if (e == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            if (!this.c.contains(e) || !this.c.remove(e)) {
                return false;
            }
            e.hashCode();
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean a(E e) {
        if (e == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            E b = b();
            int i2 = this.e + 1;
            this.e = i2;
            e.x = i2;
            if (!this.c.add(e)) {
                e.x--;
                return false;
            }
            e.N = (e.N + 1) & 1090519038;
            if (b == null || this.c.comparator().compare(e, b) < 0) {
                this.b.signalAll();
            }
            return true;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            com.igexin.c.a.c.a.a("ScheduleQueue|offer|error", new Object[0]);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean a(Class cls) {
        if (cls == null) {
            return false;
        }
        ReentrantLock reentrantLock = this.f5982a;
        reentrantLock.lock();
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<E> it = this.c.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (next.getClass() == cls) {
                    arrayList.add(next);
                }
            }
            arrayList.size();
            this.c.removeAll(arrayList);
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
