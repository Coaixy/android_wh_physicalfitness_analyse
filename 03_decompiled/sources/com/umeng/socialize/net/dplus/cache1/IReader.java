package com.umeng.socialize.net.dplus.cache1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class IReader<T> {

    /* renamed from: a, reason: collision with root package name */
    private String f11546a;
    public T result;

    public IReader(String str) {
        this.f11546a = str;
    }

    public static double formatSize(long j) {
        return (j / 1024.0d) / 1024.0d;
    }

    public abstract void create(String str);

    public String getLogFileName() {
        return this.f11546a;
    }
}
