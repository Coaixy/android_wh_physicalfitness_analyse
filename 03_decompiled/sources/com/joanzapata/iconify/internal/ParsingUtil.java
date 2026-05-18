package com.joanzapata.iconify.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.alipay.sdk.util.f;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.joanzapata.iconify.Icon;
import com.joanzapata.iconify.internal.HasOnViewAttachListener;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class ParsingUtil {
    private static final String ANDROID_PACKAGE_NAME = "android";

    /* renamed from: com.joanzapata.iconify.internal.ParsingUtil$1, reason: invalid class name */
    public static class AnonymousClass1 implements HasOnViewAttachListener.OnViewAttachListener {
        boolean isAttached = false;
        final /* synthetic */ TextView val$target;

        public AnonymousClass1(TextView textView) {
            this.val$target = textView;
        }

        @Override // com.joanzapata.iconify.internal.HasOnViewAttachListener.OnViewAttachListener
        public void onAttach() {
            this.isAttached = true;
            ViewCompat.postOnAnimation(this.val$target, new Runnable() { // from class: com.joanzapata.iconify.internal.ParsingUtil.1.1
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    if (anonymousClass1.isAttached) {
                        anonymousClass1.val$target.invalidate();
                        ViewCompat.postOnAnimation(AnonymousClass1.this.val$target, this);
                    }
                }
            });
        }

        @Override // com.joanzapata.iconify.internal.HasOnViewAttachListener.OnViewAttachListener
        public void onDetach() {
            this.isAttached = false;
        }
    }

    private ParsingUtil() {
    }

    public static float dpToPx(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static int getColorFromResource(Context context, String str, String str2) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str2, "color", str);
        if (identifier <= 0) {
            return Integer.MAX_VALUE;
        }
        return resources.getColor(identifier);
    }

    public static float getPxFromDimen(Context context, String str, String str2) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str2, "dimen", str);
        if (identifier <= 0) {
            return -1.0f;
        }
        return resources.getDimension(identifier);
    }

    private static boolean hasAnimatedSpans(SpannableStringBuilder spannableStringBuilder) {
        for (CustomTypefaceSpan customTypefaceSpan : (CustomTypefaceSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), CustomTypefaceSpan.class)) {
            if (customTypefaceSpan.isAnimated()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CharSequence parse(Context context, List<IconFontDescriptorWrapper> list, CharSequence charSequence, TextView textView) {
        Context applicationContext = context.getApplicationContext();
        if (charSequence == null) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        recursivePrepareSpannableIndexes(applicationContext, charSequence.toString(), spannableStringBuilder, list, 0);
        if (hasAnimatedSpans(spannableStringBuilder)) {
            if (textView == 0) {
                throw new IllegalArgumentException("You can't use \"spin\" without providing the target TextView.");
            }
            if (!(textView instanceof HasOnViewAttachListener)) {
                throw new IllegalArgumentException(textView.getClass().getSimpleName() + " does not implement HasOnViewAttachListener. Please use IconTextView, IconButton or IconToggleButton.");
            }
            ((HasOnViewAttachListener) textView).setOnViewAttachListener(new AnonymousClass1(textView));
        } else if (textView instanceof HasOnViewAttachListener) {
            ((HasOnViewAttachListener) textView).setOnViewAttachListener(null);
        }
        return spannableStringBuilder;
    }

    private static void recursivePrepareSpannableIndexes(Context context, String str, SpannableStringBuilder spannableStringBuilder, List<IconFontDescriptorWrapper> list, int i) {
        int indexOf;
        int indexOf2;
        String[] strArr;
        int i2;
        int colorFromResource;
        String spannableStringBuilder2 = spannableStringBuilder.toString();
        int indexOf3 = spannableStringBuilder2.indexOf("{", i);
        if (indexOf3 == -1 || (indexOf2 = (indexOf = spannableStringBuilder2.indexOf(f.d, indexOf3)) + 1) == -1) {
            return;
        }
        int i3 = indexOf3 + 1;
        String[] split = spannableStringBuilder2.substring(i3, indexOf).split(PPSLabelView.Code);
        int i4 = 0;
        String str2 = split[0];
        Icon icon = null;
        IconFontDescriptorWrapper iconFontDescriptorWrapper = null;
        for (int i5 = 0; i5 < list.size() && (icon = (iconFontDescriptorWrapper = list.get(i5)).getIcon(str2)) == null; i5++) {
        }
        Icon icon2 = icon;
        if (icon2 == null) {
            recursivePrepareSpannableIndexes(context, str, spannableStringBuilder, list, indexOf2);
            return;
        }
        boolean z = false;
        boolean z2 = false;
        float f = -1.0f;
        float f2 = -1.0f;
        int i6 = 1;
        int i7 = Integer.MAX_VALUE;
        while (i6 < split.length) {
            String str3 = split[i6];
            if (str3.equalsIgnoreCase("spin")) {
                strArr = split;
                colorFromResource = i7;
                z = true;
            } else if (str3.equalsIgnoreCase("baseline")) {
                strArr = split;
                colorFromResource = i7;
                z2 = true;
            } else {
                if (str3.matches("([0-9]*(\\.[0-9]*)?)dp")) {
                    f = dpToPx(context, Float.valueOf(str3.substring(i4, str3.length() - 2)).floatValue());
                } else if (str3.matches("([0-9]*(\\.[0-9]*)?)sp")) {
                    f = spToPx(context, Float.valueOf(str3.substring(i4, str3.length() - 2)).floatValue());
                } else {
                    if (str3.matches("([0-9]*)px")) {
                        strArr = split;
                        f = Integer.valueOf(str3.substring(i4, str3.length() - 2)).intValue();
                    } else {
                        if (str3.matches("@dimen/(.*)")) {
                            strArr = split;
                            f = getPxFromDimen(context, context.getPackageName(), str3.substring(7));
                            if (f < 0.0f) {
                                throw new IllegalArgumentException("Unknown resource " + str3 + " in \"" + str + "\"");
                            }
                        } else {
                            strArr = split;
                            if (str3.matches("@android:dimen/(.*)")) {
                                f = getPxFromDimen(context, "android", str3.substring(15));
                                if (f < 0.0f) {
                                    throw new IllegalArgumentException("Unknown resource " + str3 + " in \"" + str + "\"");
                                }
                            } else if (str3.matches("([0-9]*(\\.[0-9]*)?)%")) {
                                i4 = 0;
                                f2 = Float.valueOf(str3.substring(0, str3.length() - 1)).floatValue() / 100.0f;
                            } else {
                                i2 = 0;
                                if (str3.matches("#([0-9A-Fa-f]{6}|[0-9A-Fa-f]{8})")) {
                                    colorFromResource = Color.parseColor(str3);
                                } else if (str3.matches("@color/(.*)")) {
                                    colorFromResource = getColorFromResource(context, context.getPackageName(), str3.substring(7));
                                    if (colorFromResource == Integer.MAX_VALUE) {
                                        throw new IllegalArgumentException("Unknown resource " + str3 + " in \"" + str + "\"");
                                    }
                                } else {
                                    if (!str3.matches("@android:color/(.*)")) {
                                        throw new IllegalArgumentException("Unknown expression " + str3 + " in \"" + str + "\"");
                                    }
                                    colorFromResource = getColorFromResource(context, "android", str3.substring(15));
                                    if (colorFromResource == Integer.MAX_VALUE) {
                                        throw new IllegalArgumentException("Unknown resource " + str3 + " in \"" + str + "\"");
                                    }
                                }
                                i6++;
                                i4 = i2;
                                split = strArr;
                                i7 = colorFromResource;
                            }
                        }
                        colorFromResource = i7;
                        i2 = 0;
                        i6++;
                        i4 = i2;
                        split = strArr;
                        i7 = colorFromResource;
                    }
                    colorFromResource = i7;
                }
                strArr = split;
                colorFromResource = i7;
            }
            i2 = i4;
            i6++;
            i4 = i2;
            split = strArr;
            i7 = colorFromResource;
        }
        SpannableStringBuilder replace = spannableStringBuilder.replace(indexOf3, indexOf2, (CharSequence) ("" + icon2.character()));
        replace.setSpan(new CustomTypefaceSpan(icon2, iconFontDescriptorWrapper.getTypeface(context), f, f2, i7, z, z2), indexOf3, i3, 17);
        recursivePrepareSpannableIndexes(context, str, replace, list, indexOf3);
    }

    public static float spToPx(Context context, float f) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }
}
