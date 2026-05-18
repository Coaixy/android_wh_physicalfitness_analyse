package com.hihonor.adsdk.common.video.g.j;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hihonor.adsdk.common.f.q;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class c {
    private static final String hnadsd = "GetRequest";
    private static final Pattern hnadse = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");
    private static final Pattern hnadsf = Pattern.compile("GET /(.*) HTTP");
    public final String hnadsa;
    public final long hnadsb;
    public final boolean hnadsc;

    public c(@NonNull String str) {
        long hnadsa = hnadsa(str);
        long max = Math.max(0L, hnadsa);
        this.hnadsb = max;
        boolean z = hnadsa >= 0;
        this.hnadsc = z;
        String hnadsb = hnadsb(str);
        this.hnadsa = hnadsb;
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "rangeOffset: " + max + ",partial: " + z + ",uri: " + hnadsb, new Object[0]);
    }

    public static c hnadsa(InputStream inputStream) throws com.hihonor.adsdk.common.video.g.f {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (TextUtils.isEmpty(readLine)) {
                    return new c(sb.toString());
                }
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsd, "read line:" + readLine, new Object[0]);
                sb.append(readLine);
                sb.append('\n');
            }
        } catch (IOException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsd, "read, IOException: " + e.getMessage(), new Object[0]);
            throw new com.hihonor.adsdk.common.video.g.f(com.hihonor.adsdk.common.video.g.d.hnadsa, "GetRequest.read:" + e.getMessage());
        }
    }

    private String hnadsb(String str) {
        Matcher matcher = hnadsf.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public String toString() {
        return "GetRequest{rangeOffset=" + this.hnadsb + ", partial=" + this.hnadsc + ", uri='" + this.hnadsa + "'}";
    }

    private long hnadsa(String str) {
        Matcher matcher = hnadse.matcher(str);
        if (matcher.find()) {
            return q.hnadsa(matcher.group(1), -1L);
        }
        return -1L;
    }
}
