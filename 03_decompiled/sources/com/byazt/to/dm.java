package com.byazt.to;

import com.alipay.sdk.packet.e;
import com.byazt.hd.ax;
import com.igexin.push.g.s;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 669, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static com.byazt.oq.st st;

    public static synchronized com.byazt.oq.st ix() {
        com.byazt.oq.st stVar;
        synchronized (dm.class) {
            stVar = st;
        }
        return stVar;
    }

    public static void k() {
        l.ix(eb.mi(), ix(), "temp_pkg_info.json");
        st = null;
    }

    public static void l() {
        l.st(eb.mi(), ix(), "temp_pkg_info.json");
    }

    public static void st() {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(eb.mi(), "temp_pkg_info.json");
            long length = file.length();
            Long valueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    com.byazt.oq.st st2 = com.byazt.oq.st.st(new JSONObject(new String(bArr, s.b)));
                    if (st2 != null) {
                        st = st2;
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ax.l(e.e, "version init error", th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th3;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
    }

    public static boolean ix(com.byazt.oq.st stVar) {
        return l.l(ix(), stVar);
    }

    public static synchronized void st(com.byazt.oq.st stVar) {
        synchronized (dm.class) {
            if (stVar != null) {
                if (stVar.re()) {
                    st = stVar;
                }
            }
        }
    }

    public static boolean st(String str) {
        return l.st(ix(), str);
    }
}
