package ms.bz.bd.c.Pgl;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class c1 {
    private final Context st;

    public c1(Context context) {
        this.st = context;
    }

    public final String st() {
        Bundle call;
        try {
            ContentProviderClient acquireContentProviderClient = this.st.getContentResolver().acquireContentProviderClient(Uri.parse((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9e76b8", new byte[]{43, 104, 74, 86, 88, 33, 46, Ascii.RS, 41, 41, 43, 105, 10, 76, 72, 45, 51, 69, 40, 111, 44, 98, 74, 86, 84, 59, 35, 11, 111, 98, 45, 105, 80, 75, 73, 54})));
            call = acquireContentProviderClient.call((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "868c98", new byte[]{46, 49, 95, 56, 39, 6, Ascii.US}), null, null);
            acquireContentProviderClient.close();
        } catch (Exception unused) {
        }
        if (call.getInt((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "77257d", new byte[]{37, 58, 69, 68}), -1) == 0) {
            return call.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "aca116", new byte[]{121, 101}));
        }
        call.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c5ec86", new byte[]{Byte.MAX_VALUE, 50, 5, 4, 6, 38, 101}));
        return null;
    }
}
