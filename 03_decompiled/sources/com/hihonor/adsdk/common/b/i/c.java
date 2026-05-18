package com.hihonor.adsdk.common.b.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.common.b.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c implements g {
    private static final String hnadsb = "HandlerLogStrategy";
    private final a hnadsa;

    public static class a extends Handler {
        public a(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            com.hihonor.adsdk.common.b.j.a.hnadsa((String) message.obj);
        }
    }

    public c(@NonNull a aVar) {
        this.hnadsa = aVar;
    }

    @Override // com.hihonor.adsdk.common.b.g
    public void hnadsa(int i, @Nullable String str, @NonNull String str2) {
        a aVar = this.hnadsa;
        aVar.sendMessage(aVar.obtainMessage(i, str2));
    }
}
