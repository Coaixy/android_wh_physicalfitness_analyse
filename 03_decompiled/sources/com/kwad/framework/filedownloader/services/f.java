package com.kwad.framework.filedownloader.services;

import android.content.Intent;
import com.yfanads.android.adx.thirdpart.filedownload.services.FileDownloadBroadcastHandler;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    public static void f(com.kwad.framework.filedownloader.d.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException();
        }
        if (cVar.AG() != -3) {
            throw new IllegalStateException();
        }
        Intent intent = new Intent(FileDownloadBroadcastHandler.ACTION_COMPLETED);
        intent.putExtra("model", cVar);
        com.kwad.framework.filedownloader.f.c.Dw().sendBroadcast(intent);
    }
}
