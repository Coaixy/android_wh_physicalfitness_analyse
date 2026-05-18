package com.zjwh.android_wh_physicalfitness.utils.image;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.Locale;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\b\u001a\u00020\u00042\b\b\u0001\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\u0004H\u0007J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\r¨\u0006\u0019"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/image/ColorUtils;", "", "()V", "alphaColor", "", "color", "alpha", "", "blendColor", DownloadService.KEY_FOREGROUND, "background", "convertToColorInt", "argb", "", "convertToRGB", "createColorStateList", "Landroid/content/res/ColorStateList;", "checked", PrerollVideoResponse.NORMAL, "getDarkerColor", "getFilterColor", "blueFilterPercent", "getOneColorStateList", "getRandColorCode", "getRandStringColorCode", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ColorUtils {

    @NotNull
    public static final ColorUtils INSTANCE = new ColorUtils();

    private ColorUtils() {
    }

    public final int alphaColor(int color, float alpha) {
        return Color.argb((int) (alpha * 255), Color.red(color), Color.green(color), Color.blue(color));
    }

    @ColorInt
    public final int blendColor(@ColorInt int foreground, @ColorInt int background) {
        int red = Color.red(foreground);
        int green = Color.green(foreground);
        int blue = Color.blue(foreground);
        int i = foreground >>> 24;
        int red2 = Color.red(background);
        int i2 = 255 - i;
        int green2 = ((Color.green(background) * i2) / 255) + ((green * i) / 255);
        return (((((red2 * i2) / 255) + ((red * i) / 255)) << 16) + (green2 << 8) + ((Color.blue(background) * i2) / 255) + ((blue * i) / 255)) | (-16777216);
    }

    public final int convertToColorInt(@NotNull String argb) {
        Intrinsics.checkNotNullParameter(argb, "argb");
        if (!new Regex("[0-9a-fA-F]{1,6}").matches(argb)) {
            return 0;
        }
        switch (argb.length()) {
            case 1:
                return Color.parseColor("#00000" + argb);
            case 2:
                return Color.parseColor("#0000" + argb);
            case 3:
                char charAt = argb.charAt(0);
                char charAt2 = argb.charAt(1);
                char charAt3 = argb.charAt(2);
                return Color.parseColor("#" + charAt + charAt + charAt2 + charAt2 + charAt3 + charAt3);
            case 4:
                return Color.parseColor("#00" + argb);
            case 5:
                return Color.parseColor("#0" + argb);
            case 6:
                return Color.parseColor("#" + argb);
            default:
                return 0;
        }
    }

    @NotNull
    public final String convertToRGB(int color) {
        String hexString = Integer.toHexString(Color.red(color));
        String hexString2 = Integer.toHexString(Color.green(color));
        String hexString3 = Integer.toHexString(Color.blue(color));
        if (hexString.length() == 1) {
            hexString = "0" + hexString;
        }
        if (hexString2.length() == 1) {
            hexString2 = "0" + hexString2;
        }
        if (hexString3.length() == 1) {
            hexString3 = "0" + hexString3;
        }
        return hexString + hexString2 + hexString3;
    }

    @NotNull
    public final ColorStateList createColorStateList(int checked, int normal) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_checked, R.attr.state_enabled}, new int[]{R.attr.state_enabled}}, new int[]{checked, normal});
    }

    public final int getDarkerColor(@ColorInt int color) {
        float[] fArr = new float[3];
        Color.colorToHSV(color, fArr);
        fArr[1] = fArr[1] + 0.15f;
        fArr[2] = fArr[2] - 0.15f;
        return Color.HSVToColor(fArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0008, code lost:
    
        if (r5 > 80) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getFilterColor(int r5) {
        /*
            r4 = this;
            r0 = 10
            if (r5 >= r0) goto L6
        L4:
            r5 = r0
            goto Lb
        L6:
            r0 = 80
            if (r5 <= r0) goto Lb
            goto L4
        Lb:
            float r5 = (float) r5
            r0 = 1117782016(0x42a00000, float:80.0)
            float r5 = r5 / r0
            r0 = 180(0xb4, float:2.52E-43)
            float r0 = (float) r0
            float r1 = r5 * r0
            int r1 = (int) r1
            r2 = 200(0xc8, float:2.8E-43)
            float r2 = (float) r2
            r3 = 190(0xbe, float:2.66E-43)
            float r3 = (float) r3
            float r3 = r3 * r5
            float r2 = r2 - r3
            int r2 = (int) r2
            r3 = 170(0xaa, float:2.38E-43)
            float r3 = (float) r3
            float r3 = r3 * r5
            float r0 = r0 - r3
            int r0 = (int) r0
            r3 = 60
            float r3 = (float) r3
            float r5 = r5 * r3
            float r3 = r3 - r5
            int r5 = (int) r3
            int r5 = android.graphics.Color.argb(r1, r2, r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.image.ColorUtils.getFilterColor(int):int");
    }

    @NotNull
    public final ColorStateList getOneColorStateList() {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{Color.parseColor("#55aff4")});
    }

    public final int getRandColorCode() {
        return new Random().nextInt(ViewCompat.MEASURED_SIZE_MASK) | (-16777216);
    }

    @NotNull
    public final String getRandStringColorCode() {
        Random random = new Random();
        String hexString = Integer.toHexString(random.nextInt(256));
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = hexString.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String hexString2 = Integer.toHexString(random.nextInt(256));
        Intrinsics.checkNotNullExpressionValue(hexString2, "toHexString(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String upperCase2 = hexString2.toUpperCase(locale2);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        String hexString3 = Integer.toHexString(random.nextInt(256));
        Intrinsics.checkNotNullExpressionValue(hexString3, "toHexString(...)");
        Locale locale3 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
        String upperCase3 = hexString3.toUpperCase(locale3);
        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
        if (upperCase.length() == 1) {
            upperCase = "0" + upperCase;
        }
        if (upperCase2.length() == 1) {
            upperCase2 = "0" + upperCase2;
        }
        if (upperCase3.length() == 1) {
            upperCase3 = "0" + upperCase3;
        }
        return upperCase + upperCase2 + upperCase3;
    }
}
