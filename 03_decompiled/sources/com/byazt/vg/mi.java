package com.byazt.vg;

import com.byazt.lx.iy;
import com.byazt.lx.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends iy {
    public InputStream ix;
    public HttpURLConnection st;

    public mi(HttpURLConnection httpURLConnection) throws IOException {
        this.st = httpURLConnection;
        this.ix = new eb(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.byazt.lx.iy, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.ix.close();
            this.st.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.lx.iy
    public m eb() {
        if (this.st.getContentType() != null) {
            return m.st(this.st.getContentType());
        }
        return null;
    }

    @Override // com.byazt.lx.iy
    public String ix() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.ix));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    String stringBuffer2 = stringBuffer.toString();
                    close();
                    return stringBuffer2;
                }
                stringBuffer.append(readLine + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.lx.iy
    public byte[] k() {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            while (true) {
                try {
                    int read = this.ix.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, read);
                } catch (Exception unused) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return new byte[0];
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (Throwable unused4) {
            }
            return byteArray;
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.byazt.lx.iy
    public InputStream l() {
        return this.ix;
    }

    @Override // com.byazt.lx.iy
    public long st() {
        try {
            return this.st.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }
}
