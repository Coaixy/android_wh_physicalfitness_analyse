package com.miui.zeus.mimo.sdk.feedback;

import android.content.Context;
import android.content.Intent;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.o8;
import com.miui.zeus.mimo.sdk.r8;
import com.miui.zeus.mimo.sdk.t8;
import com.xiaomi.ad.feedback.IAdFeedbackListener;
import com.xiaomi.ad.feedback.IAdFeedbackService;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DislikeManagerV2 {
    private static final String TAG = s.d(new byte[]{39, 95, 74, 89, 89, 90, 4, 40, 83, 94, 86, 1, 6, 68, 111, 7}, "c69501");
    private static volatile DislikeManagerV2 sManager;

    public class a extends r8<Void, IAdFeedbackService> {
        public final /* synthetic */ IAdFeedbackListener g;
        public final /* synthetic */ String h;
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DislikeManagerV2 dislikeManagerV2, Context context, Class cls, IAdFeedbackListener iAdFeedbackListener, String str, String str2, String str3) {
            super(context, cls);
            this.g = iAdFeedbackListener;
            this.h = str;
            this.i = str2;
            this.j = str3;
        }
    }

    private DislikeManagerV2() {
    }

    private Intent buildIntent() {
        Intent intent = new Intent(s.d(new byte[]{89, 15, SignedBytes.MAX_POWER_OF_TWO, 93, Ascii.FS, 88, 15, 17, 87, 94, 67, 72, 85, 5, 65, 93, 93, 95, 79, 4, 86, Ascii.RS, 113, 35, 113, 34, 119, 117, 113, 122, 62, 54, 119, 98, 97, 47, 119, 35}, "4f5421"));
        intent.setPackage(s.d(new byte[]{1, 13, 11, Ascii.ETB, 90, 94, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 7, 11, 120, 83, 100, 14, 9, 71, 68, 94, 9, 12}, "bbf977"));
        return intent;
    }

    public static DislikeManagerV2 getInstance() {
        if (sManager == null) {
            synchronized (DislikeManagerV2.class) {
                try {
                    if (sManager == null) {
                        sManager = new DislikeManagerV2();
                    }
                } finally {
                }
            }
        }
        return sManager;
    }

    private boolean isSupported(Context context) {
        if (context == null) {
            return false;
        }
        return !context.getPackageManager().queryIntentServices(buildIntent(), 0).isEmpty();
    }

    public void showDislikeWindow(Context context, IAdFeedbackListener iAdFeedbackListener, String str, String str2, String str3) {
        if (context == null) {
            m.a(TAG, s.d(new byte[]{17, 92, 90, SignedBytes.MAX_POWER_OF_TWO, 124, 93, Ascii.DC2, 9, 91, 91, 82, 49, 11, 90, 81, 88, 79, 14, 65, 6, 93, 94, 67, 3, 26, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 94, 75, Ascii.DC4, 15, 16, 94, 92}, "b45784"));
            return;
        }
        if (isSupported(context)) {
            a aVar = new a(this, context, IAdFeedbackService.class, iAdFeedbackListener, str, str2, str3);
            Intent buildIntent = buildIntent();
            aVar.e = System.currentTimeMillis();
            o8.h.execute(new t8(aVar, s.d(new byte[]{101, 80, 11, 91, 76, 80, 44, 0, 70, 88, 88, 2, 126, 91, 16, 91, 83, 80, 19}, "75f485"), s.d(new byte[]{89, 8, Ascii.NAK, 88, 8, 84, 32, Ascii.SYN, 75, 94, 84, 70, 85, Ascii.RS, 0, 82, 19, 69, 8, 10, 92}, "0fc7c1"), buildIntent));
        }
    }
}
