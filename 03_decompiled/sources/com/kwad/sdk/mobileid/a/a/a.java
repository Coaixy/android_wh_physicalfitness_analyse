package com.kwad.sdk.mobileid.a.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private ConnectivityManager aog;
    private ConnectivityManager.NetworkCallback bia;
    private volatile boolean bib = false;

    /* renamed from: com.kwad.sdk.mobileid.a.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0810a {
        void Sb();
    }

    private static ConnectivityManager cE(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public final void RW() {
        synchronized (this) {
            ConnectivityManager.NetworkCallback networkCallback = this.bia;
            if (networkCallback == null) {
                return;
            }
            try {
                ConnectivityManager connectivityManager = this.aog;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
            this.aog.bindProcessToNetwork(null);
            this.bia = null;
        }
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.bib = true;
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public final void a(Context context, final InterfaceC0810a interfaceC0810a) {
        synchronized (this) {
            try {
                this.aog = cE(context);
                try {
                    NetworkRequest build = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
                    if (this.bia == null) {
                        this.bia = new ConnectivityManager.NetworkCallback() { // from class: com.kwad.sdk.mobileid.a.a.a.1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                a.this.aog.bindProcessToNetwork(network);
                                if (interfaceC0810a != null && !a.this.bib) {
                                    interfaceC0810a.Sb();
                                }
                                a.a(a.this, true);
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                a.this.aog.bindProcessToNetwork(null);
                                c.d("MobileIdManager.RequestMobileDataOnWifiHelper", "onLost unbindNetwork");
                                a.this.RW();
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onUnavailable() {
                                a.this.aog.bindProcessToNetwork(null);
                                c.d("MobileIdManager.RequestMobileDataOnWifiHelper", "onUnavailable unbindNetwork");
                                a.this.RW();
                            }
                        };
                    }
                    if (!this.bib) {
                        this.aog.requestNetwork(build, this.bia);
                    } else {
                        c.d("MobileIdManager.RequestMobileDataOnWifiHelper", "isRequestUaidToken is true unbindNetwork");
                        RW();
                    }
                } catch (Exception e) {
                    ServiceProvider.reportSdkCaughtException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
