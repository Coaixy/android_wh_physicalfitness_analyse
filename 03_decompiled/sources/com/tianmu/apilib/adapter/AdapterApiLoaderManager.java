package com.tianmu.apilib.adapter;

import com.tianmu.apilib.adapter.iiterface.IAdapterApiLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdapterApiLoaderManager {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final AdapterApiLoaderManager f10324a = new AdapterApiLoaderManager();
    }

    private AdapterApiLoaderManager() {
    }

    public static AdapterApiLoaderManager getInstance() {
        return b.f10324a;
    }

    public IAdapterApiLoader getAdapterApiLoader() {
        return com.tianmu.apilib.adapter.a.a.b();
    }
}
