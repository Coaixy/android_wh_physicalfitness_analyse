package com.byazt.vg;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.ek;
import com.byazt.lx.lg;
import com.byazt.lx.sl;
import com.byazt.lx.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.lx.ix {
    public k ix;
    public volatile boolean re;
    public ax st;
    public AtomicBoolean eb = new AtomicBoolean(false);
    public final String l = com.byazt.em.k.st(UUID.randomUUID().toString()).st();
    public v k = new v();

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 230})
    /* renamed from: com.byazt.vg.st$st, reason: collision with other inner class name */
    public final class C0296st extends com.byazt.em.eb {
        public final st k;
        public final com.byazt.lx.l l;

        public C0296st(com.byazt.lx.l lVar, st stVar) {
            super("net-async-call", new Object[0]);
            this.l = lVar;
            this.k = stVar;
        }

        @Override // com.byazt.em.eb
        public void ix() {
            v vVar;
            try {
                st stVar = this.k;
                if (stVar != null && (vVar = stVar.k) != null) {
                    vVar.st();
                }
                e eb = st.this.eb();
                if (eb == null) {
                    this.l.onFailure(st.this, new IOException("response is null"));
                } else {
                    this.l.onResponse(st.this, eb);
                }
            } catch (Throwable th) {
                try {
                    if (th instanceof IOException) {
                        this.l.onFailure(st.this, th);
                    } else {
                        this.l.onFailure(st.this, new IOException(th));
                    }
                    try {
                        this.k.ix.ix(this);
                    } catch (Throwable th2) {
                        com.byazt.hd.ax.st(th2);
                    }
                } finally {
                    try {
                        this.k.ix.ix(this);
                    } catch (Throwable th3) {
                        com.byazt.hd.ax.st(th3);
                    }
                }
            }
        }

        public void st() {
            v vVar;
            st stVar = this.k;
            if (stVar == null || (vVar = stVar.k) == null) {
                return;
            }
            vVar.k();
        }
    }

    public st(ax axVar, k kVar) {
        this.st = axVar;
        this.ix = kVar;
    }

    private boolean l(ek ekVar) {
        ax axVar;
        return (ekVar == null || (axVar = this.st) == null || !"POST".equalsIgnoreCase(axVar.l()) || ekVar.re != ek.st.STRING_TYPE || TextUtils.isEmpty(ekVar.k)) ? false : true;
    }

    private boolean mi() {
        if (this.st.k() == null) {
            return false;
        }
        return this.st.k().containsKey("Content-Type");
    }

    public e eb() {
        List<lg> list;
        if (this.eb.get()) {
            return null;
        }
        try {
            sl slVar = this.st.st;
            if (slVar == null || (list = slVar.st) == null || list.size() <= 0) {
                return st(this.st);
            }
            ArrayList arrayList = new ArrayList(this.st.st.st);
            arrayList.add(new lg() { // from class: com.byazt.vg.st.1
                @Override // com.byazt.lx.lg
                public e st(lg.st stVar) throws IOException {
                    return st.this.st(stVar.st());
                }
            });
            return ((lg) arrayList.get(0)).st(new ix(arrayList, this.st));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.byazt.lx.ix
    public e ix() throws IOException {
        synchronized (this) {
            if (this.re) {
                throw new IllegalStateException("Already Executed");
            }
            this.re = true;
        }
        try {
            this.ix.st(this);
            return eb();
        } finally {
            this.ix.ix(this);
        }
    }

    @Override // com.byazt.lx.ix
    public boolean k() {
        return this.eb.get();
    }

    /* renamed from: re, reason: merged with bridge method [inline-methods] */
    public com.byazt.lx.ix clone() {
        return new st(this.st, this.ix);
    }

    @Override // com.byazt.lx.ix
    public ax st() {
        return this.st;
    }

    @Override // com.byazt.lx.ix
    public void st(com.byazt.lx.l lVar) {
        try {
            synchronized (this) {
                if (this.re) {
                    throw new IllegalStateException("Already Executed");
                }
                this.re = true;
            }
            this.ix.st(new C0296st(lVar, this));
        } catch (Throwable th) {
            if (lVar != null) {
                lVar.onFailure(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.byazt.lx.ix
    public void l() {
        this.eb.set(true);
    }

    private boolean ix(ek ekVar) {
        ax axVar;
        byte[] bArr;
        return ekVar != null && (axVar = this.st) != null && "POST".equalsIgnoreCase(axVar.l()) && ekVar.re == ek.st.BYTE_ARRAY_TYPE && (bArr = ekVar.eb) != null && bArr.length > 0;
    }

    public e st(ax axVar) throws IOException {
        try {
            v vVar = this.k;
            if (vVar != null) {
                vVar.ix();
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(axVar.ix().st().toString()).openConnection();
            if (axVar.k() != null && axVar.k().size() > 0) {
                for (Map.Entry<String, List<String>> entry : axVar.k().entrySet()) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                    }
                }
            }
            sl slVar = axVar.st;
            if (slVar != null) {
                TimeUnit timeUnit = slVar.l;
                if (timeUnit != null) {
                    httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(slVar.ix));
                }
                sl slVar2 = axVar.st;
                TimeUnit timeUnit2 = slVar2.eb;
                if (timeUnit2 != null) {
                    httpURLConnection.setReadTimeout((int) timeUnit2.toMillis(slVar2.k));
                }
            }
            if (axVar.re() == null) {
                httpURLConnection.setRequestMethod("GET");
            } else {
                if (!mi() && axVar.re().l != null) {
                    httpURLConnection.addRequestProperty("Content-Type", axVar.re().l.toString());
                }
                httpURLConnection.setRequestMethod(axVar.l());
                if (st(axVar.re())) {
                    st(httpURLConnection);
                }
                if ("POST".equalsIgnoreCase(axVar.l())) {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    if (l(axVar.re())) {
                        outputStream.write(axVar.re().k.getBytes());
                    } else if (st(axVar.re())) {
                        st(axVar.re().eb, outputStream, axVar.re().ix(), axVar.re().st());
                    } else if (ix(axVar.re())) {
                        outputStream.write(axVar.re().eb);
                    }
                    outputStream.flush();
                    outputStream.close();
                }
            }
            httpURLConnection.connect();
            long currentTimeMillis = System.currentTimeMillis();
            v vVar2 = this.k;
            if (vVar2 != null) {
                vVar2.l();
                this.k.st(currentTimeMillis);
            }
            httpURLConnection.getResponseCode();
            long currentTimeMillis2 = System.currentTimeMillis();
            if (this.eb.get()) {
                httpURLConnection.disconnect();
                return null;
            }
            re reVar = new re(httpURLConnection, axVar);
            reVar.k = currentTimeMillis;
            reVar.l = currentTimeMillis2;
            v vVar3 = this.k;
            if (vVar3 != null) {
                vVar3.ix(currentTimeMillis2);
            }
            reVar.eb = this.k;
            return reVar;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    private void st(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.l);
    }

    private void st(byte[] bArr, OutputStream outputStream, String str, String str2) throws IOException {
        if (bArr == null || outputStream == null) {
            return;
        }
        PrintWriter printWriter = new PrintWriter((Writer) new OutputStreamWriter(outputStream, "UTF-8"), true);
        printWriter.append((CharSequence) ("--" + this.l)).append((CharSequence) "\r\n");
        printWriter.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"")).append((CharSequence) "\r\n");
        printWriter.append((CharSequence) "Content-Type: multipart/form-data").append((CharSequence) "\r\n");
        StringBuilder sb = new StringBuilder("Content-Length: ");
        sb.append(bArr.length);
        printWriter.append((CharSequence) sb.toString()).append((CharSequence) "\r\n");
        printWriter.append((CharSequence) "\r\n");
        printWriter.flush();
        outputStream.write(bArr);
        printWriter.append((CharSequence) "\r\n");
        printWriter.append((CharSequence) ("--" + this.l + "--")).append((CharSequence) "\r\n");
        printWriter.flush();
        printWriter.close();
    }

    private boolean st(ek ekVar) {
        ax axVar;
        byte[] bArr;
        return ekVar != null && (axVar = this.st) != null && "POST".equalsIgnoreCase(axVar.l()) && ekVar.re == ek.st.FILE_TYPE && (bArr = ekVar.eb) != null && bArr.length > 0;
    }
}
