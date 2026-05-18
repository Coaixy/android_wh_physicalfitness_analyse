package ms.bz.bd.c.Pgl;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.lang.reflect.Method;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class z0 {

    public class pblb extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            d1.st(pblw.st().ix());
            return null;
        }
    }

    public class pblc extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return d1.st(pblw.st().ix()).st();
        }
    }

    public class pbld extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return m1.ix(pblw.st().ix());
        }
    }

    public class pble extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return l1.st(pblw.st().ix());
        }
    }

    public class pblf extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    public class pblg extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    public class pblh extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return k1.st(pblw.st().ix());
        }
    }

    public class pbli extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return k1.ix(pblw.st().ix());
        }
    }

    public class pblj extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return ms.bz.bd.c.Pgl.pblh.st();
        }
    }

    public class pblk extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return n1.st(pblw.st().ix());
        }
    }

    public class pbll extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            String str2;
            String str3;
            StringBuilder sb;
            String str4 = "0";
            String str5 = com.igexin.push.core.b.m;
            try {
                WifiInfo connectionInfo = ((WifiManager) pblw.st().ix().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI)).getConnectionInfo();
                Class<?> cls = connectionInfo.getClass();
                Method declaredMethod = cls.getDeclaredMethod(new String(pblr.st("6765744253534944")), null);
                declaredMethod.setAccessible(true);
                str2 = (String) declaredMethod.invoke(connectionInfo, null);
                try {
                    Method declaredMethod2 = cls.getDeclaredMethod(new String(pblr.st("67657453534944")), null);
                    declaredMethod2.setAccessible(true);
                    str3 = (String) declaredMethod2.invoke(connectionInfo, null);
                    try {
                        Method declaredMethod3 = cls.getDeclaredMethod(new String(pblr.st("676574497041646472657373")), null);
                        declaredMethod3.setAccessible(true);
                        String num = Integer.toString(((Integer) declaredMethod3.invoke(connectionInfo, null)).intValue());
                        String st = v1.st(str3);
                        String st2 = v1.st(str2);
                        String st3 = v1.st(num);
                        sb = new StringBuilder();
                        sb.append((st2 == null || st2.length() <= 0) ? com.igexin.push.core.b.m : st2.trim());
                        sb.append("[<!>]");
                        if (st != null && st.length() > 0) {
                            str5 = st.trim();
                        }
                        sb.append(str5);
                        sb.append("[<!>]");
                        if (st3 != null && st3.length() > 0) {
                            str4 = st3.trim();
                        }
                    } catch (Throwable unused) {
                        String st4 = v1.st(str3);
                        String st5 = v1.st(str2);
                        String st6 = v1.st(null);
                        sb = new StringBuilder();
                        sb.append((st5 == null || st5.length() <= 0) ? com.igexin.push.core.b.m : st5.trim());
                        sb.append("[<!>]");
                        if (st4 != null && st4.length() > 0) {
                            str5 = st4.trim();
                        }
                        sb.append(str5);
                        sb.append("[<!>]");
                        if (st6 != null && st6.length() > 0) {
                            str4 = st6.trim();
                        }
                        sb.append(str4);
                        sb.append("[<!>]");
                        return sb.toString().trim();
                    }
                } catch (Throwable unused2) {
                    str3 = null;
                }
            } catch (Throwable unused3) {
                str2 = null;
                str3 = null;
            }
            sb.append(str4);
            sb.append("[<!>]");
            return sb.toString().trim();
        }
    }

    public class pblm extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return m1.st(pblw.st().ix());
        }
    }

    public class pgla extends pblz.pgla {
        @Override // ms.bz.bd.c.Pgl.pblz.pgla
        public final Object st(long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    public static void st() {
        pblz.st(268435457, new pble());
        pblz.st(268435458, new pblf());
        pblz.st(268435459, new pblg());
        pblz.st(268435460, new pblh());
        pblz.st(268435461, new pbli());
        pblz.st(268435462, new pblj());
        pblz.st(268435463, new pblk());
        pblz.st(268435464, new pbll());
        pblz.st(268435465, new pblm());
        pblz.st(268435466, new pgla());
        pblz.st(268435467, new pblb());
        pblz.st(268435468, new pblc());
        pblz.st(268435469, new pbld());
    }
}
