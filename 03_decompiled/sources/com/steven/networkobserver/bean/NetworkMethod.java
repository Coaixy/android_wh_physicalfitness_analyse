package com.steven.networkobserver.bean;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\r\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/steven/networkobserver/bean/NetworkMethod;", "", "type", "Ljava/lang/Class;", "method", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "getMethod", "()Ljava/lang/reflect/Method;", "getType", "()Ljava/lang/Class;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "networkobserver_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class NetworkMethod {

    @NotNull
    private final Method method;

    @NotNull
    private final Class<?> type;

    public NetworkMethod(@NotNull Class<?> type, @NotNull Method method) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.type = type;
        this.method = method;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NetworkMethod copy$default(NetworkMethod networkMethod, Class cls, Method method, int i, Object obj) {
        if ((i & 1) != 0) {
            cls = networkMethod.type;
        }
        if ((i & 2) != 0) {
            method = networkMethod.method;
        }
        return networkMethod.copy(cls, method);
    }

    @NotNull
    public final Class<?> component1() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Method getMethod() {
        return this.method;
    }

    @NotNull
    public final NetworkMethod copy(@NotNull Class<?> type, @NotNull Method method) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(method, "method");
        return new NetworkMethod(type, method);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkMethod)) {
            return false;
        }
        NetworkMethod networkMethod = (NetworkMethod) other;
        return Intrinsics.areEqual(this.type, networkMethod.type) && Intrinsics.areEqual(this.method, networkMethod.method);
    }

    @NotNull
    public final Method getMethod() {
        return this.method;
    }

    @NotNull
    public final Class<?> getType() {
        return this.type;
    }

    public int hashCode() {
        Class<?> cls = this.type;
        int hashCode = (cls != null ? cls.hashCode() : 0) * 31;
        Method method = this.method;
        return hashCode + (method != null ? method.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NetworkMethod(type=" + this.type + ", method=" + this.method + ")";
    }
}
