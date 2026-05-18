package ms.bz.bd.c.Pgl;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class y extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        String str2 = null;
        try {
            WifiInfo connectionInfo = ((WifiManager) pblw.st().ix().getApplicationContext().getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3fbede", new byte[]{53, 109, Ascii.ETB, Ascii.CAN}))).getConnectionInfo();
            Method declaredMethod = connectionInfo.getClass().getDeclaredMethod(new String(pblr.st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "61dc8f", new byte[]{113, 100, 65, 66, 80, 37, 97, 73, 98, 99, 115, 98, 65, 67, 81, 37, 98, 66, 99, 102, 112, 96, SignedBytes.MAX_POWER_OF_TWO, 68}))), null);
            declaredMethod.setAccessible(true);
            str2 = Integer.toString(((Integer) declaredMethod.invoke(connectionInfo, null)).intValue());
        } catch (Throwable unused) {
        }
        return TextUtils.isEmpty(str2) ? (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "587fb1", new byte[]{116}) : str2.trim();
    }
}
