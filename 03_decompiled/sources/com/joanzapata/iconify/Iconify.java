package com.joanzapata.iconify;

import android.content.Context;
import android.widget.TextView;
import com.joanzapata.iconify.internal.IconFontDescriptorWrapper;
import com.joanzapata.iconify.internal.ParsingUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class Iconify {
    private static List<IconFontDescriptorWrapper> iconFontDescriptors = new ArrayList();

    public static class IconifyInitializer {
        public IconifyInitializer(IconFontDescriptor iconFontDescriptor) {
            Iconify.addIconFontDescriptor(iconFontDescriptor);
        }

        public IconifyInitializer with(IconFontDescriptor iconFontDescriptor) {
            Iconify.addIconFontDescriptor(iconFontDescriptor);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addIconFontDescriptor(IconFontDescriptor iconFontDescriptor) {
        Iterator<IconFontDescriptorWrapper> it = iconFontDescriptors.iterator();
        while (it.hasNext()) {
            if (it.next().getIconFontDescriptor().ttfFileName().equals(iconFontDescriptor.ttfFileName())) {
                return;
            }
        }
        iconFontDescriptors.add(new IconFontDescriptorWrapper(iconFontDescriptor));
    }

    public static void addIcons(TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setText(compute(textView.getContext(), textView.getText(), textView));
            }
        }
    }

    public static CharSequence compute(Context context, CharSequence charSequence) {
        return compute(context, charSequence, null);
    }

    public static Icon findIconForKey(String str) {
        int size = iconFontDescriptors.size();
        for (int i = 0; i < size; i++) {
            Icon icon = iconFontDescriptors.get(i).getIcon(str);
            if (icon != null) {
                return icon;
            }
        }
        return null;
    }

    public static IconFontDescriptorWrapper findTypefaceOf(Icon icon) {
        for (IconFontDescriptorWrapper iconFontDescriptorWrapper : iconFontDescriptors) {
            if (iconFontDescriptorWrapper.hasIcon(icon)) {
                return iconFontDescriptorWrapper;
            }
        }
        return null;
    }

    public static IconifyInitializer with(IconFontDescriptor iconFontDescriptor) {
        return new IconifyInitializer(iconFontDescriptor);
    }

    public static CharSequence compute(Context context, CharSequence charSequence, TextView textView) {
        return ParsingUtil.parse(context, iconFontDescriptors, charSequence, textView);
    }
}
