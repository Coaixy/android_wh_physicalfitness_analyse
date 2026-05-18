package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.oq;
import com.baidu.mobads.sdk.api.IAdInterListener;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pf {
    public static void a(String str, byte[] bArr, pe peVar) throws IOException, CertificateException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        oq oqVar;
        OutputStream outputStream = null;
        try {
            if (a(peVar.f3086a, str)) {
                return;
            }
            File file = new File(peVar.f3086a);
            if (!file.exists()) {
                file.mkdirs();
            }
            oqVar = oq.a(file, peVar.b);
            try {
                oqVar.a(peVar.d);
                byte[] b = peVar.e.b(bArr);
                oq.a b2 = oqVar.b(str);
                outputStream = b2.a();
                outputStream.write(b);
                b2.b();
                oqVar.c();
                try {
                    outputStream.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                try {
                    oqVar.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            } catch (Throwable th3) {
                th = th3;
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                }
                if (oqVar == null) {
                    throw th;
                }
                try {
                    oqVar.close();
                    throw th;
                } catch (Throwable th5) {
                    th5.printStackTrace();
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            oqVar = null;
        }
    }

    public static int a(pe peVar) {
        oq oqVar = null;
        try {
            try {
                if (peVar.f.d()) {
                    peVar.f.a_(true);
                    oq a2 = oq.a(new File(peVar.f3086a), peVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] a3 = a(a2, peVar, arrayList);
                        if (a3 != null && a3.length != 0) {
                            nu nuVar = new nu(a3, peVar.c);
                            ot.a();
                            JSONObject jSONObject = new JSONObject(new String(ot.a(nuVar).f3083a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                py pyVar = peVar.f;
                                if (pyVar != null) {
                                    pyVar.a_(a3.length);
                                }
                                if (peVar.f.a() < Integer.MAX_VALUE) {
                                    a(a2, arrayList);
                                } else {
                                    try {
                                        a2.d();
                                    } catch (Throwable th) {
                                        nv.c(th, "ofm", "dlo");
                                    }
                                }
                                return a3.length;
                            }
                            oqVar = a2;
                        }
                        try {
                            a2.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        return -1;
                    } catch (Throwable th3) {
                        th = th3;
                        oqVar = a2;
                        try {
                            nv.c(th, "leg", "uts");
                            if (oqVar != null) {
                                oqVar.close();
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (oqVar != null) {
                                try {
                                    oqVar.close();
                                } catch (Throwable th5) {
                                    th5.printStackTrace();
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (oqVar != null) {
            oqVar.close();
        }
        return -1;
    }

    private static byte[] a(oq oqVar, pe peVar, List<String> list) {
        try {
            File b = oqVar.b();
            if (b != null && b.exists()) {
                int i = 0;
                for (String str : b.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] a2 = pl.a(oqVar, str2);
                        i += a2.length;
                        list.add(str2);
                        if (i > peVar.f.a()) {
                            break;
                        }
                        peVar.g.b(a2);
                    }
                }
                if (i <= 0) {
                    return null;
                }
                return peVar.g.a();
            }
        } catch (Throwable th) {
            nv.c(th, "leg", "gCo");
        }
        return new byte[0];
    }

    private static void a(oq oqVar, List<String> list) {
        if (oqVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    oqVar.c(it.next());
                }
                oqVar.close();
            } catch (Throwable th) {
                nv.c(th, "ofm", "dlo");
            }
        }
    }

    private static boolean a(String str, String str2) {
        try {
            return new File(str, str2 + ".0").exists();
        } catch (Throwable th) {
            nv.c(th, "leg", IAdInterListener.AdReqParam.FET);
            return false;
        }
    }
}
