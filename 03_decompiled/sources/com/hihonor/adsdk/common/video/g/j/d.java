package com.hihonor.adsdk.common.video.g.j;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class d extends i {
    private static final String hnadsp = "HttpProxyCache";
    private static final float hnadsq = 0.2f;
    private final com.hihonor.adsdk.common.video.g.k.a hnadsm;
    private final com.hihonor.adsdk.common.video.g.i.b hnadsn;
    private b hnadso;

    public d(com.hihonor.adsdk.common.video.g.k.a aVar, com.hihonor.adsdk.common.video.g.i.b bVar) {
        super(aVar, bVar);
        this.hnadsn = bVar;
        this.hnadsm = aVar;
    }

    private String hnadsb(c cVar) throws com.hihonor.adsdk.common.video.g.f {
        String hnadsd = this.hnadsm.hnadsd();
        boolean z = !TextUtils.isEmpty(hnadsd);
        long hnadsc = this.hnadsn.hnadsd() ? this.hnadsn.hnadsc() : this.hnadsm.hnadsb();
        boolean z2 = hnadsc >= 0;
        boolean z3 = cVar.hnadsc;
        long j = z3 ? hnadsc - cVar.hnadsb : hnadsc;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.hnadsc ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes");
        sb.append(System.lineSeparator());
        sb.append(z2 ? hnadsa("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? hnadsa("Content-Range: bytes %d-%d/%d\n", Long.valueOf(cVar.hnadsb), Long.valueOf(hnadsc - 1), Long.valueOf(hnadsc)) : "");
        sb.append(z ? hnadsa("Content-Type: %s\n", hnadsd) : "");
        sb.append(System.lineSeparator());
        return sb.toString();
    }

    public void hnadsa(b bVar) {
        this.hnadso = bVar;
    }

    public void hnadsa(c cVar, Socket socket) throws com.hihonor.adsdk.common.video.g.f {
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
            bufferedOutputStream.write(hnadsb(cVar).getBytes("UTF-8"));
            long j = cVar.hnadsb;
            if (hnadsa(cVar)) {
                hnadsa(bufferedOutputStream, j);
            } else {
                hnadsb(bufferedOutputStream, j);
            }
        } catch (IOException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsp, "processRequest, IOException: " + e.getMessage(), new Object[0]);
            throw new com.hihonor.adsdk.common.video.g.f(com.hihonor.adsdk.common.video.g.d.hnadsa, "processRequest:" + e.getMessage());
        }
    }

    private String hnadsa(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private boolean hnadsa(c cVar) throws com.hihonor.adsdk.common.video.g.f {
        long hnadsb = this.hnadsm.hnadsb();
        return (((hnadsb > 0L ? 1 : (hnadsb == 0L ? 0 : -1)) > 0) && cVar.hnadsc && ((float) cVar.hnadsb) > ((float) this.hnadsn.hnadsc()) + (((float) hnadsb) * 0.2f)) ? false : true;
    }

    private void hnadsb(OutputStream outputStream, long j) throws com.hihonor.adsdk.common.video.g.f {
        com.hihonor.adsdk.common.video.g.k.a aVar = new com.hihonor.adsdk.common.video.g.k.a(this.hnadsm);
        try {
            try {
                aVar.hnadsa((int) j);
                byte[] bArr = new byte[8192];
                while (true) {
                    int hnadsa = aVar.hnadsa(bArr);
                    if (hnadsa != -1) {
                        outputStream.write(bArr, 0, hnadsa);
                    } else {
                        outputStream.flush();
                        aVar.hnadsa();
                        return;
                    }
                }
            } catch (IOException e) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadsp, "responseWithoutCache, IOException: " + e.getMessage(), new Object[0]);
                throw new com.hihonor.adsdk.common.video.g.f(com.hihonor.adsdk.common.video.g.d.hnadsa, "responseWithoutCache: " + e.getMessage());
            }
        } catch (Throwable th) {
            aVar.hnadsa();
            throw th;
        }
    }

    public void hnadsa(long j) throws com.hihonor.adsdk.common.video.g.f {
        byte[] bArr = new byte[8192];
        while (true) {
            int hnadsa = hnadsa(bArr, j, 8192);
            if (hnadsa == -1) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsp, "processPreCache,all data size--->" + j, new Object[0]);
                return;
            }
            j += hnadsa;
        }
    }

    private void hnadsa(OutputStream outputStream, long j) throws com.hihonor.adsdk.common.video.g.f {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsp, "responseWithCache,offset--->" + j, new Object[0]);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int hnadsb = hnadsb(bArr, j, 8192);
                if (hnadsb != -1) {
                    outputStream.write(bArr, 0, hnadsb);
                    j += hnadsb;
                } else {
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsp, "responseWithCache,play after cache,data size--->" + j, new Object[0]);
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsp, "responseWithCache,socket out.flush", new Object[0]);
                    outputStream.flush();
                    return;
                }
            }
        } catch (IOException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsp, "responseWithCache, IOException: " + e.getMessage(), new Object[0]);
            throw new com.hihonor.adsdk.common.video.g.f(com.hihonor.adsdk.common.video.g.d.hnadsa, "responseWithCache: " + e.getMessage());
        }
    }

    @Override // com.hihonor.adsdk.common.video.g.j.i
    public void hnadsa(int i) {
        b bVar = this.hnadso;
        if (bVar != null) {
            bVar.hnadsa(this.hnadsn.hnadsa, this.hnadsm.hnadse(), i);
        }
    }
}
