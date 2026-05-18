package com.flyjingfish.android_aop_annotation.utils;

import com.flyjingfish.android_aop_annotation.base.BasePointCutCreator;
import com.flyjingfish.android_aop_annotation.base.MatchClassMethodCreator;
import com.flyjingfish.android_aop_annotation.base.OnBaseSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.utils.AndroidAopBeanUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\nJ\u0013\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u0005J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\nJ\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001J\u0016\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0001J\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/AndroidAopBeanUtils;", "", "()V", "mIgnoreOtherMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "mReturnKeyMap", "mReturnListenerMap", "", "Lcom/flyjingfish/android_aop_annotation/base/OnBaseSuspendReturnListener;", "mReturnObjectPool", "Lcom/flyjingfish/android_aop_annotation/utils/AutoCleaningObjectPool;", "", "addSuspendReturnListener", "", "key", "onSuspendReturnListener", "borrowReturnObject", "()[Ljava/lang/Object;", "getCutClassCreator", "Lcom/flyjingfish/android_aop_annotation/base/BasePointCutCreator;", "annotationName", "getMatchClassCreator", "Lcom/flyjingfish/android_aop_annotation/base/MatchClassMethodCreator;", "getSuspendReturnListeners", "isIgnoreOther", "releaseReturnObject", "o", "([Ljava/lang/Object;)Ljava/lang/Object;", "removeIgnoreOther", "removeReturnListener", "saveReturnKey", "key1", "key2", "setIgnoreOther", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class AndroidAopBeanUtils {

    @NotNull
    public static final AndroidAopBeanUtils INSTANCE = new AndroidAopBeanUtils();

    @NotNull
    private static final ConcurrentHashMap<Object, List<OnBaseSuspendReturnListener>> mReturnListenerMap = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<Object, Object> mReturnKeyMap = new ConcurrentHashMap<>();

    @NotNull
    private static final ConcurrentHashMap<String, Boolean> mIgnoreOtherMap = new ConcurrentHashMap<>();

    @NotNull
    private static final AutoCleaningObjectPool<Object[]> mReturnObjectPool = new AutoCleaningObjectPool<>(new Function0<Object[]>() { // from class: com.flyjingfish.android_aop_annotation.utils.AndroidAopBeanUtils$mReturnObjectPool$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Object[] invoke() {
            return new Object[1];
        }
    }, 10, 30000, 0, 8, null);

    private AndroidAopBeanUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List addSuspendReturnListener$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    public final void addSuspendReturnListener(@NotNull Object key, @NotNull OnBaseSuspendReturnListener onSuspendReturnListener) {
        List<OnBaseSuspendReturnListener> list;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        try {
            ConcurrentHashMap<Object, List<OnBaseSuspendReturnListener>> concurrentHashMap = mReturnListenerMap;
            final AndroidAopBeanUtils$addSuspendReturnListener$list$1 androidAopBeanUtils$addSuspendReturnListener$list$1 = new Function1<Object, List<OnBaseSuspendReturnListener>>() { // from class: com.flyjingfish.android_aop_annotation.utils.AndroidAopBeanUtils$addSuspendReturnListener$list$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<OnBaseSuspendReturnListener> invoke(@NotNull Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new ArrayList();
                }
            };
            list = concurrentHashMap.computeIfAbsent(key, new Function() { // from class: oO000o00
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    List addSuspendReturnListener$lambda$0;
                    addSuspendReturnListener$lambda$0 = AndroidAopBeanUtils.addSuspendReturnListener$lambda$0(Function1.this, obj);
                    return addSuspendReturnListener$lambda$0;
                }
            });
        } catch (Throwable unused) {
            ConcurrentHashMap<Object, List<OnBaseSuspendReturnListener>> concurrentHashMap2 = mReturnListenerMap;
            synchronized (concurrentHashMap2) {
                List<OnBaseSuspendReturnListener> list2 = concurrentHashMap2.get(key);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                    concurrentHashMap2.put(key, list2);
                }
                list = list2;
            }
        }
        Intrinsics.checkNotNullExpressionValue(list, "try {\n            mRetur…l\n            }\n        }");
        synchronized (list) {
            list.add(onSuspendReturnListener);
        }
    }

    @NotNull
    public final Object[] borrowReturnObject() {
        return mReturnObjectPool.borrow();
    }

    @Nullable
    public final BasePointCutCreator getCutClassCreator(@NotNull String annotationName) {
        Intrinsics.checkNotNullParameter(annotationName, "annotationName");
        return JoinAnnoCutUtils.getCutClassCreator(annotationName);
    }

    @Nullable
    public final MatchClassMethodCreator getMatchClassCreator(@NotNull String annotationName) {
        Intrinsics.checkNotNullParameter(annotationName, "annotationName");
        return JoinAnnoCutUtils.getMatchClassCreator(annotationName);
    }

    @Nullable
    public final List<OnBaseSuspendReturnListener> getSuspendReturnListeners(@Nullable Object key) {
        Object obj;
        if (key == null) {
            return null;
        }
        ConcurrentHashMap<Object, List<OnBaseSuspendReturnListener>> concurrentHashMap = mReturnListenerMap;
        List<OnBaseSuspendReturnListener> list = concurrentHashMap.get(key);
        return (list != null || (obj = mReturnKeyMap.get(key)) == null) ? list : concurrentHashMap.get(obj);
    }

    public final boolean isIgnoreOther(@NotNull OnBaseSuspendReturnListener onSuspendReturnListener) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = mIgnoreOtherMap;
        Boolean bool = concurrentHashMap.get(onSuspendReturnListener.toString());
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        boolean booleanValue = bool.booleanValue();
        concurrentHashMap.remove(onSuspendReturnListener.toString());
        return booleanValue;
    }

    @Nullable
    public final Object releaseReturnObject(@NotNull Object[] o) {
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o[0];
        o[0] = null;
        mReturnObjectPool.release(o);
        return obj;
    }

    public final void removeIgnoreOther(@NotNull OnBaseSuspendReturnListener onSuspendReturnListener) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        mIgnoreOtherMap.remove(onSuspendReturnListener.toString());
    }

    public final void removeReturnListener(@Nullable Object key) {
        if (key == null) {
            return;
        }
        ConcurrentHashMap<Object, Object> concurrentHashMap = mReturnKeyMap;
        Object obj = concurrentHashMap.get(key);
        ConcurrentHashMap<Object, List<OnBaseSuspendReturnListener>> concurrentHashMap2 = mReturnListenerMap;
        concurrentHashMap2.remove(key);
        if (obj != null) {
            concurrentHashMap2.remove(obj);
            concurrentHashMap.remove(obj);
        }
        concurrentHashMap.remove(key);
    }

    public final void saveReturnKey(@NotNull Object key1, @NotNull Object key2) {
        Intrinsics.checkNotNullParameter(key1, "key1");
        Intrinsics.checkNotNullParameter(key2, "key2");
        ConcurrentHashMap<Object, Object> concurrentHashMap = mReturnKeyMap;
        concurrentHashMap.put(key1, key2);
        concurrentHashMap.put(key2, key1);
    }

    public final void setIgnoreOther(@NotNull OnBaseSuspendReturnListener onSuspendReturnListener) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        mIgnoreOtherMap.put(onSuspendReturnListener.toString(), Boolean.TRUE);
    }
}
