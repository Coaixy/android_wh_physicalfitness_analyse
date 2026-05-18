package com.kwad.framework.filedownloader.download;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ConnectTask {
    final int aAj;
    final com.kwad.framework.filedownloader.d.b aAk;
    private com.kwad.framework.filedownloader.download.a aAl;
    private String aAm;
    private Map<String, List<String>> aAn;
    private List<String> aAo;
    final String url;

    public class Reconnect extends Throwable {
        private static final long serialVersionUID = 2940866805654257562L;

        public Reconnect() {
        }
    }

    public static class a {
        private com.kwad.framework.filedownloader.d.b aAk;
        private String aAm;
        private Integer aAp;
        private com.kwad.framework.filedownloader.download.a aAq;
        private String url;

        public final ConnectTask BY() {
            com.kwad.framework.filedownloader.download.a aVar;
            Integer num = this.aAp;
            if (num == null || (aVar = this.aAq) == null || this.url == null) {
                throw new IllegalArgumentException();
            }
            return new ConnectTask(aVar, num.intValue(), this.url, this.aAm, this.aAk, (byte) 0);
        }

        public final a a(com.kwad.framework.filedownloader.d.b bVar) {
            this.aAk = bVar;
            return this;
        }

        public final a bW(String str) {
            this.url = str;
            return this;
        }

        public final a bX(String str) {
            this.aAm = str;
            return this;
        }

        public final a cA(int i) {
            this.aAp = Integer.valueOf(i);
            return this;
        }

        public final a a(com.kwad.framework.filedownloader.download.a aVar) {
            this.aAq = aVar;
            return this;
        }
    }

    public /* synthetic */ ConnectTask(com.kwad.framework.filedownloader.download.a aVar, int i, String str, String str2, com.kwad.framework.filedownloader.d.b bVar, byte b) {
        this(aVar, i, str, str2, bVar);
    }

    private void a(com.kwad.framework.filedownloader.a.b bVar) {
        HashMap<String, List<String>> CV;
        com.kwad.framework.filedownloader.d.b bVar2 = this.aAk;
        if (bVar2 == null || (CV = bVar2.CV()) == null) {
            return;
        }
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.e(this, "%d add outside header: %s", Integer.valueOf(this.aAj), CV);
        }
        for (Map.Entry<String, List<String>> entry : CV.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    bVar.addHeader(key, it.next());
                }
            }
        }
    }

    private void b(com.kwad.framework.filedownloader.a.b bVar) {
        if (!TextUtils.isEmpty(this.aAm)) {
            bVar.addHeader("If-Match", this.aAm);
        }
        com.kwad.framework.filedownloader.download.a aVar = this.aAl;
        bVar.addHeader("Range", aVar.aAt == 0 ? com.kwad.framework.filedownloader.f.f.c("bytes=%d-", Long.valueOf(aVar.aAs)) : com.kwad.framework.filedownloader.f.f.c("bytes=%d-%d", Long.valueOf(aVar.aAs), Long.valueOf(this.aAl.aAt)));
    }

    private void c(com.kwad.framework.filedownloader.a.b bVar) {
        com.kwad.framework.filedownloader.d.b bVar2 = this.aAk;
        if (bVar2 == null || bVar2.CV().get("User-Agent") == null) {
            bVar.addHeader("User-Agent", com.kwad.framework.filedownloader.f.f.DE());
        }
    }

    public final com.kwad.framework.filedownloader.a.b BU() {
        com.kwad.framework.filedownloader.a.b bY = b.BZ().bY(this.url);
        a(bY);
        b(bY);
        c(bY);
        this.aAn = bY.BN();
        if (com.kwad.framework.filedownloader.f.d.aCM) {
            com.kwad.framework.filedownloader.f.d.c(this, "%s request header %s", Integer.valueOf(this.aAj), this.aAn);
        }
        bY.execute();
        ArrayList arrayList = new ArrayList();
        this.aAo = arrayList;
        return com.kwad.framework.filedownloader.a.d.a(this.aAn, bY, arrayList);
    }

    public final boolean BV() {
        return this.aAl.aAs > 0;
    }

    public final String BW() {
        List<String> list = this.aAo;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.aAo.get(r0.size() - 1);
    }

    public final com.kwad.framework.filedownloader.download.a BX() {
        return this.aAl;
    }

    public final Map<String, List<String>> getRequestHeader() {
        return this.aAn;
    }

    private ConnectTask(com.kwad.framework.filedownloader.download.a aVar, int i, String str, String str2, com.kwad.framework.filedownloader.d.b bVar) {
        this.aAj = i;
        this.url = str;
        this.aAm = str2;
        this.aAk = bVar;
        this.aAl = aVar;
    }
}
