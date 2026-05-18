package com.jd.ad.sdk.jad_ud;

import androidx.annotation.NonNull;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_bo {
    @NonNull
    public jad_an jad_an(@NonNull String str) {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setRequestMethod("GET");
        httpsURLConnection.connect();
        return new jad_an(httpsURLConnection);
    }
}
