package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import java.util.HashMap;
import java.util.Map;
import ms.bz.bd.c.Pgl.q0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class p0 implements q0.pgla {
    private final Context ix;
    private final pblv l;
    private final long st;

    public p0(pblv pblvVar, Context context, long j) {
        if (context == null) {
            throw new NullPointerException("context could not be null");
        }
        this.l = pblvVar;
        this.ix = context.getApplicationContext();
        this.st = j;
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final Map<String, String> getFeatureHash(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        if (str != null && str.length() != 0) {
            long j = this.st;
            int i = pblz.st;
            String[] strArr = (String[]) com.volcengine.mobsecBiz.matrix.pgla.a(33554438, 0, j, str, bArr);
            if (strArr != null && strArr.length % 2 == 0) {
                for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                    String str2 = strArr[i2];
                    String str3 = strArr[i2 + 1];
                    if (str2 != null && str3 != null) {
                        hashMap.put(str2, str3);
                    }
                }
            }
        }
        return hashMap;
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final String getToken() {
        long j = this.st;
        if (j == -1) {
            return "";
        }
        int i = pblz.st;
        return (String) com.volcengine.mobsecBiz.matrix.pgla.a(33554439, 0, j, null, null);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final void report(String str) {
        if (this.st == -1 || TextUtils.isEmpty(str)) {
            return;
        }
        long j = this.st;
        Context context = this.ix;
        int i = pblz.st;
        com.volcengine.mobsecBiz.matrix.pgla.a(InputDeviceCompat.SOURCE_HDMI, 0, j, str, context);
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final void setBDDeviceID(String str) {
        this.l.d = str;
        long j = this.st;
        if (j != -1) {
            Context context = this.ix;
            int i = pblz.st;
            com.volcengine.mobsecBiz.matrix.pgla.a(33554437, 0, j, str, context);
        }
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final void setCollectMode(int i) {
        long j = this.st;
        if (j != -1) {
            int i2 = pblz.st;
            com.volcengine.mobsecBiz.matrix.pgla.a(33554441, i, j, null, null);
        }
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final void setDeviceID(String str) {
        this.l.c = str;
        long j = this.st;
        if (j != -1) {
            Context context = this.ix;
            int i = pblz.st;
            com.volcengine.mobsecBiz.matrix.pgla.a(33554434, 0, j, str, context);
        }
    }

    @Override // ms.bz.bd.c.Pgl.q0.pgla
    public final void setInstallID(String str) {
        this.l.e = str;
        long j = this.st;
        if (j != -1) {
            Context context = this.ix;
            int i = pblz.st;
            com.volcengine.mobsecBiz.matrix.pgla.a(33554435, 0, j, str, context);
        }
    }
}
