package com.kwad.framework.filedownloader.a;

import com.kwad.framework.filedownloader.f.c;
import com.kwad.sdk.api.core.TLSConnectionUtils;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.j;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements com.kwad.framework.filedownloader.a.b {
    protected URLConnection azL;

    public static class a {
        private Proxy azM;
        private Integer azN;
        private Integer azO;
    }

    public static class b implements c.b {
        private final a azP;

        public b() {
            this(null);
        }

        @Override // com.kwad.framework.filedownloader.f.c.b
        public final com.kwad.framework.filedownloader.a.b bV(String str) {
            return new c(str, this.azP);
        }

        private b(a aVar) {
            this.azP = null;
        }
    }

    public c(String str, a aVar) {
        this(new URL(str), aVar);
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final Map<String, List<String>> BN() {
        return this.azL.getRequestProperties();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final Map<String, List<String>> BO() {
        return this.azL.getHeaderFields();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void BP() {
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void addHeader(String str, String str2) {
        this.azL.addRequestProperty(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final String bU(String str) {
        return this.azL.getHeaderField(str);
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final void execute() {
        this.azL.connect();
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final InputStream getInputStream() {
        return ((j) ServiceProvider.get(j.class)).wrapInputStream(this.azL.getInputStream());
    }

    @Override // com.kwad.framework.filedownloader.a.b
    public final int getResponseCode() {
        URLConnection uRLConnection = this.azL;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return 0;
        }
        try {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    private c(URL url, a aVar) {
        if (aVar == null || aVar.azM == null) {
            this.azL = url.openConnection();
        } else {
            this.azL = url.openConnection(aVar.azM);
        }
        try {
            TLSConnectionUtils.wrapHttpURLConnection(this.azL);
        } catch (Throwable unused) {
        }
        if (aVar != null) {
            if (aVar.azN != null) {
                this.azL.setReadTimeout(aVar.azN.intValue());
            }
            if (aVar.azO != null) {
                this.azL.setConnectTimeout(aVar.azO.intValue());
            }
        }
    }
}
