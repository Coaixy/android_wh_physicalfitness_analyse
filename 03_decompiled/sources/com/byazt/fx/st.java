package com.byazt.fx;

import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.cdo.oaps.ad.OapsKey;
import com.sensetime.stmobile.STMobileHumanActionNative;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1019, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st {
    public static final byte[] st = {71, 73, 70, 56, 55, 97};
    public static final byte[] ix = {71, 73, 70, 56, 57, 97};
    public static final byte[] l = {-1, -40, -1};
    public static final byte[] k = {-119, 80, 78, 71, 13, 10, 26, 10};

    public static void ix(String str) throws Exception {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            int length = listFiles.length;
            for (int i = 0; i < length; i++) {
                if (listFiles[i].isDirectory()) {
                    ix(listFiles[i].getAbsolutePath());
                } else {
                    listFiles[i].delete();
                }
            }
            file.delete();
        }
    }

    public static JSONObject l(String str) {
        File l2 = com.byazt.nt.ix.l(jf.getContext());
        if (l2 == null) {
            return null;
        }
        File file = new File(l2, str);
        if (!file.exists()) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(st(new FileInputStream(file.getAbsoluteFile()))));
            ax.ix(OapsKey.KEY_CHECKSUM, "parse success --->：".concat(String.valueOf(jSONObject)));
            return jSONObject;
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static byte[] st(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return null;
        }
        try {
            return st(new FileInputStream(file));
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public static boolean st(InputStream inputStream, String str, String str2, long j) {
        File file;
        File file2;
        if (inputStream == null) {
            return false;
        }
        long j2 = j != -2147483648L ? j * 1048576 : STMobileHumanActionNative.ST_MOBILE_HAND_ILOVEYOU;
        FileOutputStream fileOutputStream = null;
        long j3 = 0;
        try {
            File file3 = new File(str);
            if (!file3.exists() && !file3.mkdirs()) {
                try {
                    inputStream.close();
                } catch (Exception e) {
                    ax.st(e);
                }
                return false;
            }
            file2 = new File(file3, str2);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                        j3 += read;
                    }
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    inputStream.close();
                    try {
                        inputStream.close();
                        if (j == -2147483648L || j3 <= j2) {
                            return true;
                        }
                        file2.delete();
                        return false;
                    } catch (Exception e2) {
                        ax.st(e2);
                        return true;
                    }
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e3) {
                            ax.st(e3);
                        }
                    }
                    try {
                        inputStream.close();
                        if (j != -2147483648L && j3 > j2 && file2 != null) {
                            file2.delete();
                            return false;
                        }
                    } catch (Exception e4) {
                        ax.st(e4);
                    }
                    return false;
                } catch (Throwable th) {
                    file = file2;
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception e5) {
                            ax.st(e5);
                        }
                    }
                    try {
                        inputStream.close();
                        if (j == -2147483648L) {
                            throw th;
                        }
                        if (j3 <= j2) {
                            throw th;
                        }
                        if (file != null) {
                            file.delete();
                            return false;
                        }
                        throw th;
                    } catch (Exception e6) {
                        ax.st(e6);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                file = file2;
                th = th2;
            }
        } catch (Exception unused3) {
            file2 = null;
        } catch (Throwable th3) {
            th = th3;
            file = null;
        }
    }

    public static byte[] st(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                st(bufferedInputStream, byteArrayOutputStream, 2048);
                return byteArrayOutputStream.toByteArray();
            } finally {
                try {
                    bufferedInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (IOException e) {
            ax.st(e);
            try {
                bufferedInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
            return new byte[0];
        }
    }

    private static long st(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }
}
