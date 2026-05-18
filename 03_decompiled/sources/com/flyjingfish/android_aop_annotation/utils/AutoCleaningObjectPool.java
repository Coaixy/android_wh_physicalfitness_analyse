package com.flyjingfish.android_aop_annotation.utils;

import androidx.exifinterface.media.ExifInterface;
import com.flyjingfish.android_aop_annotation.utils.AutoCleaningObjectPool;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0017B1\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u0006\u0010\u0010\u001a\u00020\u0006J\u000b\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool;", ExifInterface.GPS_DIRECTION_TRUE, "", "creator", "Lkotlin/Function0;", "maxCacheSize", "", "maxIdleTimeMillis", "", "cleanIntervalMillis", "(Lkotlin/jvm/functions/Function0;IJJ)V", "cachedCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "pool", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool$Wrapper;", "availableCount", "borrow", "()Ljava/lang/Object;", "release", "", "obj", "(Ljava/lang/Object;)V", "Wrapper", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoCleaningObjectPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCleaningObjectPool.kt\ncom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class AutoCleaningObjectPool<T> {

    @NotNull
    private final AtomicInteger cachedCount;
    private final long cleanIntervalMillis;

    @NotNull
    private final Function0<T> creator;
    private final int maxCacheSize;
    private final long maxIdleTimeMillis;

    @NotNull
    private final ConcurrentLinkedQueue<Wrapper<T>> pool;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000e\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool$Wrapper;", ExifInterface.GPS_DIRECTION_TRUE, "", "obj", "lastUsed", "", "(Ljava/lang/Object;J)V", "getLastUsed", "()J", "setLastUsed", "(J)V", "getObj", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;J)Lcom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool$Wrapper;", "equals", "", "other", "hashCode", "", "toString", "", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Wrapper<T> {
        private long lastUsed;
        private final T obj;

        public Wrapper(T t, long j) {
            this.obj = t;
            this.lastUsed = j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Wrapper copy$default(Wrapper wrapper, Object obj, long j, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = wrapper.obj;
            }
            if ((i & 2) != 0) {
                j = wrapper.lastUsed;
            }
            return wrapper.copy(obj, j);
        }

        public final T component1() {
            return this.obj;
        }

        /* renamed from: component2, reason: from getter */
        public final long getLastUsed() {
            return this.lastUsed;
        }

        @NotNull
        public final Wrapper<T> copy(T obj, long lastUsed) {
            return new Wrapper<>(obj, lastUsed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Wrapper)) {
                return false;
            }
            Wrapper wrapper = (Wrapper) other;
            return Intrinsics.areEqual(this.obj, wrapper.obj) && this.lastUsed == wrapper.lastUsed;
        }

        public final long getLastUsed() {
            return this.lastUsed;
        }

        public final T getObj() {
            return this.obj;
        }

        public int hashCode() {
            T t = this.obj;
            return ((t == null ? 0 : t.hashCode()) * 31) + Long.hashCode(this.lastUsed);
        }

        public final void setLastUsed(long j) {
            this.lastUsed = j;
        }

        @NotNull
        public String toString() {
            return "Wrapper(obj=" + this.obj + ", lastUsed=" + this.lastUsed + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AutoCleaningObjectPool(@NotNull Function0<? extends T> creator, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.creator = creator;
        this.maxCacheSize = i;
        this.maxIdleTimeMillis = j;
        this.cleanIntervalMillis = j2;
        this.pool = new ConcurrentLinkedQueue<>();
        this.cachedCount = new AtomicInteger(0);
        Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: oOOOOo0O
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread _init_$lambda$1;
                _init_$lambda$1 = AutoCleaningObjectPool._init_$lambda$1(runnable);
                return _init_$lambda$1;
            }
        }).scheduleAtFixedRate(new Runnable() { // from class: oOOo0000
            @Override // java.lang.Runnable
            public final void run() {
                AutoCleaningObjectPool._init_$lambda$2(AutoCleaningObjectPool.this);
            }
        }, j2, j2, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread _init_$lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "ObjectPool-Cleaner");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(AutoCleaningObjectPool this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<Wrapper<T>> it = this$0.pool.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "pool.iterator()");
        while (it.hasNext()) {
            if (currentTimeMillis - it.next().getLastUsed() > this$0.maxIdleTimeMillis) {
                it.remove();
                this$0.cachedCount.decrementAndGet();
            }
        }
    }

    public final int availableCount() {
        return this.cachedCount.get();
    }

    public final T borrow() {
        Wrapper<T> poll = this.pool.poll();
        if (poll == null) {
            return this.creator.invoke();
        }
        this.cachedCount.decrementAndGet();
        return poll.getObj();
    }

    public final void release(T obj) {
        if (this.cachedCount.get() < this.maxCacheSize) {
            this.pool.offer(new Wrapper<>(obj, System.currentTimeMillis()));
            this.cachedCount.incrementAndGet();
        }
    }

    public /* synthetic */ AutoCleaningObjectPool(Function0 function0, int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i2 & 2) != 0 ? Integer.MAX_VALUE : i, (i2 & 4) != 0 ? 30000L : j, (i2 & 8) != 0 ? 10000L : j2);
    }
}
