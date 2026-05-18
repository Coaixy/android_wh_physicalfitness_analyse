package com.geetest.captcha;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f4250a;

    @Nullable
    public final Map<String, String> b;

    public static final class a {
        @Nullable
        public static s a(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (StringsKt.isBlank(url)) {
                return null;
            }
            Object[] array = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) url).toString(), new String[]{"?"}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            String[] strArr = (String[]) array;
            HashMap hashMap = new HashMap();
            if (strArr.length == 1) {
                return new s(strArr[0], hashMap);
            }
            if (strArr.length == 2) {
                Object[] array2 = StringsKt.split$default((CharSequence) strArr[1], new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                for (String str : (String[]) array2) {
                    Object[] array3 = StringsKt.split$default((CharSequence) str, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (array3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    String[] strArr2 = (String[]) array3;
                    if (strArr2.length == 2) {
                        hashMap.put(strArr2[0], strArr2[1]);
                    }
                }
                return new s(strArr[0], hashMap);
            }
            return null;
        }
    }

    public s(String str, Map<String, String> map) {
        this.f4250a = str;
        this.b = map;
    }

    @NotNull
    public final String toString() {
        Map<String, String> map = this.b;
        if (map == null || map.isEmpty()) {
            return this.f4250a;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f4250a);
        stringBuffer.append('?');
        for (Map.Entry<String, String> entry : this.b.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            stringBuffer.append(key);
            stringBuffer.append('=');
            stringBuffer.append(value);
            stringBuffer.append(Typography.amp);
        }
        String stringBuffer2 = stringBuffer.deleteCharAt(stringBuffer.length() - 1).toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "{\n            val sb = S…- 1).toString()\n        }");
        return stringBuffer2;
    }
}
