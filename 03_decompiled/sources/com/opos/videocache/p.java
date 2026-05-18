package com.opos.videocache;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class p extends ProxySelector {

    /* renamed from: a, reason: collision with root package name */
    private static final List<Proxy> f9773a = Arrays.asList(Proxy.NO_PROXY);
    private final ProxySelector b;
    private final String c;
    private final int d;

    public p(ProxySelector proxySelector, String str, int i) {
        this.b = (ProxySelector) f.a(proxySelector);
        this.c = (String) f.a(str);
        this.d = i;
    }

    public static void a(String str, int i) {
        ProxySelector.setDefault(new p(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return (this.c.equals(uri.getHost()) && this.d == uri.getPort()) ? f9773a : this.b.select(uri);
    }
}
