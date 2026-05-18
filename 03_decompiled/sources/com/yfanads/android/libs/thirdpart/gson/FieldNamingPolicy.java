package com.yfanads.android.libs.thirdpart.gson;

import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.lang.reflect.Field;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum FieldNamingPolicy implements FieldNamingStrategy {
    IDENTITY { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.1
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.2
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.3
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(FieldNamingPolicy.separateCamelCase(field.getName(), PPSLabelView.Code));
        }
    },
    LOWER_CASE_WITH_UNDERSCORES { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.4
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), BundleUtil.UNDERLINE_TAG).toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.5
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS { // from class: com.yfanads.android.libs.thirdpart.gson.FieldNamingPolicy.6
        @Override // com.yfanads.android.libs.thirdpart.gson.FieldNamingStrategy
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), FileUtil.FILE_EXTENSION_SEPARATOR).toLowerCase(Locale.ENGLISH);
        }
    };

    public static String separateCamelCase(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String upperCaseFirstLetter(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char charAt = str.charAt(i);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i == 0) {
            return upperCase + str.substring(1);
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }
}
