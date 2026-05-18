package ms.bz.bd.c.Pgl;

import android.content.res.AssetManager;
import com.byazt.hd.ax;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.io.encoding.Base64;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class v0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        String str2 = str;
        AssetManager assets = pblw.st().ix().getAssets();
        int i = 0;
        if (!str2.startsWith((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6ee59e", new byte[]{105}))) {
            str2 = ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bb1e5e", new byte[]{Base64.padSymbol})) + str2;
        }
        String str3 = str2;
        String[] list = assets.list("");
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < list.length) {
            if (list[i2].endsWith(str3)) {
                String str4 = list[i2];
                String absolutePath = File.createTempFile((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "78068f", new byte[]{43, 41, 70, 90, 19}), "").getAbsolutePath();
                FileOutputStream fileOutputStream2 = null;
                try {
                    inputStream = assets.open(str4);
                    try {
                        try {
                            fileOutputStream = new FileOutputStream(absolutePath);
                        } catch (IOException e) {
                            e = e;
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = null;
                        pblo.st(inputStream);
                        pblo.st(fileOutputStream);
                        throw th;
                    }
                    try {
                        byte[] bArr = new byte[256];
                        long j2 = 0;
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, i, read);
                            j2 += read;
                            i = 0;
                        }
                        fileOutputStream.flush();
                        if (j2 > 0) {
                            arrayList.add(absolutePath);
                        }
                        pblo.st(inputStream);
                        pblo.st(fileOutputStream);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream2 = fileOutputStream;
                        ax.st(e);
                        pblo.st(inputStream);
                        pblo.st(fileOutputStream2);
                        i2++;
                        i = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        pblo.st(inputStream);
                        pblo.st(fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            }
            i2++;
            i = 0;
        }
        return arrayList.toArray(new String[i]);
    }
}
