package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.byazt.nt.ix;
import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblf {
    private static final String st = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0, "b3b209", new byte[]{125, 48, 95, 69, Ascii.NAK, 34});

    public static int st(Context context) {
        InputStream inputStream;
        int i = 0;
        int i2 = 255;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(ix.st(context).getAbsolutePath());
            sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a04928", new byte[]{Utf8.REPLACEMENT_BYTE}));
            String str = st;
            sb.append(str);
            String sb2 = sb.toString();
            File file = new File(sb2);
            if (file.exists()) {
                i2 = 2;
                file.delete();
            }
            inputStream = context.getResources().getAssets().open(str);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = inputStream.read(bArr, 0, 4096);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(sb2);
                    fileOutputStream.write(byteArrayOutputStream2.toByteArray());
                    fileOutputStream.close();
                    if (byteArrayOutputStream2.size() <= 0) {
                        i = 3;
                    } else if (!new File(sb2).exists()) {
                        i = i2;
                    }
                    try {
                        inputStream.close();
                    } catch (Throwable unused) {
                    }
                    try {
                        byteArrayOutputStream2.close();
                        return i;
                    } catch (Throwable unused2) {
                        return i;
                    }
                } catch (Throwable unused3) {
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7f3c49", new byte[]{39, 103, Byte.MAX_VALUE, 16});
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        return i2;
                    } finally {
                    }
                }
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
            inputStream = null;
        }
    }
}
