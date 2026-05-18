package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.kwad.sdk.utils.az;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class d {
    private static final Pattern aYT = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");
    private static final Pattern aYU = Pattern.compile("GET /(.*) HTTP");
    public final long aYV;
    public final boolean aYW;
    public final String uri;

    private d(String str) {
        az.hX(str);
        long ft = ft(str);
        this.aYV = Math.max(0L, ft);
        this.aYW = ft >= 0;
        this.uri = fu(str);
    }

    public static d b(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                return new d(sb.toString());
            }
            sb.append(readLine);
            sb.append('\n');
        }
    }

    private static long ft(String str) {
        Matcher matcher = aYT.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    private static String fu(String str) {
        Matcher matcher = aYU.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    public final String toString() {
        return "GetRequest{rangeOffset=" + this.aYV + ", partial=" + this.aYW + ", uri='" + this.uri + "'}";
    }
}
