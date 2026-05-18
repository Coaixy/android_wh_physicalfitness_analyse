package com.byazt.qm;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

@com.byazt.od.st(st = {0, 1, 1106, 16})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements k {
    public final HttpURLConnection st;

    public st(HttpURLConnection httpURLConnection) {
        this.st = httpURLConnection;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.st.disconnect();
    }

    @Override // com.byazt.qm.k
    public InputStream ix() throws IOException {
        return this.st.getInputStream();
    }

    @Override // com.byazt.qm.k
    public String k() {
        try {
            if (st()) {
                return null;
            }
            return "Unable to fetch " + this.st.getURL() + ". Failed with " + this.st.getResponseCode() + "\n" + st(this.st);
        } catch (IOException e) {
            com.byazt.fn.eb.st("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.byazt.qm.k
    public String l() {
        return this.st.getContentType();
    }

    @Override // com.byazt.qm.k
    public boolean st() {
        try {
            return this.st.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    private String st(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }
}
