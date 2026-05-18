package com.kwad.sdk.core.report;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q extends d {
    private static volatile q aVQ;
    private o aVR;

    private q(Context context) {
        super(new p(context, p.Ot));
        this.aVR = new i();
    }

    public static q bX(Context context) {
        if (aVQ == null) {
            synchronized (q.class) {
                try {
                    if (aVQ == null) {
                        aVQ = new q(context);
                    }
                } finally {
                }
            }
        }
        return aVQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized n f(@NonNull Cursor cursor) {
        String string = cursor.getString(0);
        String string2 = cursor.getString(1);
        if (((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).FX()) {
            return this.aVR.ab(string2, string);
        }
        return this.aVR.ab(string2, string);
    }

    @Override // com.kwad.sdk.core.report.d
    public final String MP() {
        return "ksad_actions";
    }

    @Override // com.kwad.sdk.core.report.d
    public final String[] MQ() {
        return new String[]{"aLog", "actionId"};
    }

    @Override // com.kwad.sdk.core.report.d
    public final String getTag() {
        return "ReportActionDBManager";
    }
}
