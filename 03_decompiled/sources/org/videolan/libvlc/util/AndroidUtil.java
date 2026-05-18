package org.videolan.libvlc.util;

import android.net.Uri;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class AndroidUtil {
    public static final boolean isOOrLater = true;
    public static final boolean isNougatOrLater = true;
    public static final boolean isMarshMallowOrLater = true;
    public static final boolean isLolliPopOrLater = true;
    public static final boolean isKitKatOrLater = true;
    public static final boolean isJellyBeanMR2OrLater = true;
    public static final boolean isJellyBeanMR1OrLater = true;
    public static final boolean isJellyBeanOrLater = true;

    public static Uri FileToUri(File file) {
        return Uri.fromFile(file);
    }

    public static Uri LocationToUri(String str) {
        Uri parse = Uri.parse(str);
        if (parse.getScheme() != null) {
            return parse;
        }
        throw new IllegalArgumentException(s.d(new byte[]{89, 13, 85, 7, 77, 15, 14, 11, Ascii.DC2, 88, 86, Ascii.NAK, Ascii.NAK, 12, 89, 70, 74, 5, 9, 0, 95, 85}, "5b6f9f"));
    }

    public static Uri PathToUri(String str) {
        return Uri.fromFile(new File(str));
    }

    public static File UriToFile(Uri uri) {
        return new File(uri.getPath().replaceFirst(s.d(new byte[]{86, 92, 89, 83, 89, 74, 78}, "0556ce"), ""));
    }
}
