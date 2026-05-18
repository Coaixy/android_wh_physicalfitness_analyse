package com.byazt.jcf;

import androidx.annotation.NonNull;
import com.byazt.ip.re;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2225, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String dm = "load_start";
    public static String eb = "install_finish";
    public static String ix = "download_start";
    public static String k = "install_start";
    public static String l = "download_finish";
    public static String lg = "load_finish";
    public static String m = "rm_entry_finish";
    public static String mi = "7z_unzip_finish";
    public static String re = "7z_unzip_start";
    public static volatile ix sl = null;
    public static String st = "request_finish";
    public static String v = "e_create_ac_failed";
    public final List<com.byazt.jcf.st> t = new ArrayList();

    @com.byazt.od.st(st = {0, 1, 2225, 29})
    public static class st {
        public static int ab = 40000;
        public static int ax = 22000;
        public static int c = 32005;
        public static int dm = 12003;
        public static int dw = 32006;
        public static int e = 22002;
        public static int eb = 12000;
        public static int ek = 22001;
        public static int f = 30000;
        public static int g = 32000;
        public static int gi = 32007;
        public static int i = 32002;
        public static int ix = 2;
        public static int iy = 22999;
        public static int jf = 32001;
        public static int k = -2;
        public static int l = -1;
        public static int lg = 12004;
        public static int m = 20000;
        public static int mi = 12002;
        public static int mp = 42000;
        public static int p = 32003;
        public static int q = 31000;
        public static int qj = 32008;
        public static int re = 12001;
        public static int sl = 21001;
        public static int st = 1;
        public static int t = 21002;
        public static int v = 21000;
        public static int vr = 50004;
        public static int wy = 41000;
        public static int x = 32004;
        public static int y = 50000;
        public static int z = 32999;
    }

    private ix() {
    }

    public static ix st() {
        if (sl == null) {
            synchronized (ix.class) {
                sl = new ix();
            }
        }
        return sl;
    }

    public void st(@NonNull com.byazt.jcf.st stVar) {
        synchronized (this.t) {
            this.t.add(stVar);
        }
    }

    public void st(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        synchronized (this.t) {
            try {
                Iterator<com.byazt.jcf.st> it = this.t.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().st(str, jSONObject, jSONObject2, jSONObject3);
                    } catch (Throwable th) {
                        re.st(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
