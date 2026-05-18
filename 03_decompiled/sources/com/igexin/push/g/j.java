package com.igexin.push.g;

import com.obs.services.internal.utils.Mimetypes;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    String f6295a;
    String b;
    File c;
    private byte[] d;

    private j(File file) {
        this.c = file;
    }

    private static String a(byte[] bArr) {
        Object obj = null;
        if (bArr != null && bArr.length >= 10) {
            byte b = bArr[0];
            if (b == 71 && bArr[1] == 73 && bArr[2] == 70) {
                obj = "GIF";
            } else {
                byte b2 = bArr[1];
                if (b2 == 80 && bArr[2] == 78 && bArr[3] == 71) {
                    obj = "PNG";
                } else if (bArr[6] == 74 && bArr[7] == 70 && bArr[8] == 73 && bArr[9] == 70) {
                    obj = "JPG";
                } else if (b == 66 && b2 == 77) {
                    obj = "BMP";
                }
            }
        }
        return "JPG".equals(obj) ? "image/jpeg" : "GIF".equals(obj) ? "image/gif" : "PNG".equals(obj) ? "image/png" : "BMP".equals(obj) ? PictureMimeType.MIME_TYPE_BMP : Mimetypes.MIMETYPE_OCTET_STREAM;
    }

    private String b() {
        File file;
        if (this.f6295a == null && (file = this.c) != null && file.exists()) {
            this.f6295a = this.c.getName();
        }
        return this.f6295a;
    }

    private String c() throws IOException {
        if (this.b == null) {
            byte[] a2 = a();
            Object obj = null;
            if (a2 != null && a2.length >= 10) {
                byte b = a2[0];
                if (b == 71 && a2[1] == 73 && a2[2] == 70) {
                    obj = "GIF";
                } else {
                    byte b2 = a2[1];
                    if (b2 == 80 && a2[2] == 78 && a2[3] == 71) {
                        obj = "PNG";
                    } else if (a2[6] == 74 && a2[7] == 70 && a2[8] == 73 && a2[9] == 70) {
                        obj = "JPG";
                    } else if (b == 66 && b2 == 77) {
                        obj = "BMP";
                    }
                }
            }
            this.b = "JPG".equals(obj) ? "image/jpeg" : "GIF".equals(obj) ? "image/gif" : "PNG".equals(obj) ? "image/png" : "BMP".equals(obj) ? PictureMimeType.MIME_TYPE_BMP : Mimetypes.MIMETYPE_OCTET_STREAM;
        }
        return this.b;
    }

    private j(String str) {
        this(new File(str));
    }

    private static String b(byte[] bArr) {
        if (bArr != null && bArr.length >= 10) {
            byte b = bArr[0];
            if (b == 71 && bArr[1] == 73 && bArr[2] == 70) {
                return "GIF";
            }
            byte b2 = bArr[1];
            if (b2 == 80 && bArr[2] == 78 && bArr[3] == 71) {
                return "PNG";
            }
            if (bArr[6] == 74 && bArr[7] == 70 && bArr[8] == 73 && bArr[9] == 70) {
                return "JPG";
            }
            if (b == 66 && b2 == 77) {
                return "BMP";
            }
        }
        return null;
    }

    public final byte[] a() throws IOException {
        File file;
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        FileInputStream fileInputStream;
        if (this.d == null && (file = this.c) != null && file.exists()) {
            try {
                fileInputStream = new FileInputStream(this.c);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = fileInputStream.read();
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(read);
                        } catch (Throwable th2) {
                            th = th2;
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (fileInputStream == null) {
                                throw th;
                            }
                            fileInputStream.close();
                            throw th;
                        }
                    }
                    this.d = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    fileInputStream.close();
                } catch (Throwable th3) {
                    byteArrayOutputStream = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th = th4;
                fileInputStream = null;
            }
        }
        return this.d;
    }

    private j(String str, byte[] bArr) {
        this.f6295a = str;
        this.d = bArr;
    }

    private j(String str, byte[] bArr, String str2) {
        this(str, bArr);
        this.b = str2;
    }

    private j(byte[] bArr) {
        this.d = bArr;
    }
}
