package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class k0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        double d;
        Context ix = pblw.st().ix();
        try {
            Class<?> cls = Class.forName(new String(pblr.st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "922ed4", new byte[]{126, 99, Ascii.ETB, Ascii.ETB, 13, 39, 104, Ascii.SYN, 53, 100, 126, 53, Ascii.ETB, 69, 12, 113, 108, Ascii.NAK, 53, 108, 126, 100, 19, Ascii.DC4, 13, 122, 108, Ascii.SYN, 52, 97, 126, 101, Ascii.SYN, 67, 13, 38, 108, 66, 53, 54, 122, 53, Ascii.ETB, Ascii.ETB, 12, 112, 104, Ascii.SYN, 54, 101, 126, 54, Ascii.SYN, 70, 13, 118, 109, 65, 54, 101, Byte.MAX_VALUE, 98, Ascii.ETB, Ascii.ETB, 13, 117, 108, 74, 53, 54, 126, 101}))));
            Object newInstance = cls.getConstructor(Context.class).newInstance(ix);
            Method declaredMethod = cls.getDeclaredMethod(new String(pblr.st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "81e6d5", new byte[]{Byte.MAX_VALUE, 100, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 12, 118, 111, 65, 99, 48, Byte.MAX_VALUE, 102, 65, 16, 13, 115, 109, 71, 98, 51, 124, 99, SignedBytes.MAX_POWER_OF_TWO, 68, 12, 117, 109, 69, 99, 52}))), String.class);
            declaredMethod.setAccessible(true);
            d = ((Double) declaredMethod.invoke(newInstance, new String(pblr.st((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3a6d16", new byte[]{116, 49, 19, 65, 89, 117, 103, Ascii.DC4, 49, 97, 117, 49, Ascii.DC2, 73, 92, 36, 102, 19, 49, 101, 117, 51, 19, 65, 88, 114, 102, Ascii.EM, 48, 96, 117, 58}))))).doubleValue();
        } catch (Throwable unused) {
            d = 0.0d;
        }
        return Integer.toString((int) d);
    }
}
