package com.kwad.sdk.core.videocache;

import com.kwad.sdk.utils.az;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class i extends ProxySelector {
    private static final List<Proxy> aZq = Arrays.asList(Proxy.NO_PROXY);
    private final ProxySelector aZr;
    private final String aZs;
    private final int aZt;

    private i(ProxySelector proxySelector, String str, int i) {
        this.aZr = (ProxySelector) az.checkNotNull(proxySelector);
        this.aZs = az.hX(str);
        this.aZt = i;
    }

    public static void install(String str, int i) {
        ProxySelector.setDefault(new i(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.aZr.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public final List<Proxy> select(URI uri) {
        return (this.aZs.equals(uri.getHost()) && this.aZt == uri.getPort()) ? aZq : this.aZr.select(uri);
    }
}
