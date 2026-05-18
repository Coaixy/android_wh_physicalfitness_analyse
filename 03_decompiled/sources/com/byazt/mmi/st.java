package com.byazt.mmi;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.byazt.qi.lg;
import com.bytedance.pangle.util.FieldUtils;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1052, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public static final l st;

    @com.byazt.od.st(st = {0, 1, 1052, DetailedCreativeType.SMALL_IMG})
    public static class eb extends C0219st {
        private eb() {
            super();
        }

        @Override // com.byazt.mmi.st.C0219st, com.byazt.mmi.st.l
        public boolean st(Context context) throws Throwable {
            Object st = st(context, "mWhiteListMap");
            if (!(st instanceof Map)) {
                return false;
            }
            Map map = (Map) st;
            List list = (List) map.get(0);
            if (list == null) {
                list = new ArrayList();
                map.put(0, list);
            }
            list.add(context.getPackageName());
            return true;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1052, 100})
    public static class ix extends eb {
        private ix() {
            super();
        }

        @Override // com.byazt.mmi.st.eb, com.byazt.mmi.st.C0219st, com.byazt.mmi.st.l
        public boolean st(Context context) throws Throwable {
            return false;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1052, 68})
    public static class k extends C0219st {
        private k() {
            super();
        }

        @Override // com.byazt.mmi.st.C0219st, com.byazt.mmi.st.l
        public boolean st(Context context) throws Throwable {
            Object st = st(context, "mWhiteList");
            if (!(st instanceof List)) {
                return false;
            }
            ((List) st).add(context.getPackageName());
            return true;
        }
    }

    public interface l {
        boolean st(Context context) throws Throwable;
    }

    static {
        if (Build.VERSION.SDK_INT < 28) {
            st = new eb();
        } else {
            st = new ix();
        }
    }

    public static void st(Application application) {
        if (application != null) {
            try {
                if (lg.g()) {
                    st.st(application.getBaseContext());
                }
            } catch (Throwable unused) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 1052, 230})
    /* renamed from: com.byazt.mmi.st$st, reason: collision with other inner class name */
    public static class C0219st implements l {
        private C0219st() {
        }

        private Object ix(Context context) {
            Field field;
            Object readField;
            try {
                Field field2 = FieldUtils.getField(Class.forName("android.app.LoadedApk"), "mReceiverResource");
                if (field2 == null || (field = FieldUtils.getField(Class.forName("android.app.ContextImpl"), "mPackageInfo")) == null || (readField = FieldUtils.readField(field, context)) == null) {
                    return null;
                }
                return FieldUtils.readField(field2, readField);
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.byazt.mmi.st.l
        public boolean st(Context context) throws Throwable {
            Object ix = ix(context);
            Object st = st(ix, "mWhiteList");
            if (!(st instanceof String[])) {
                if (ix == null) {
                    return false;
                }
                FieldUtils.writeField(ix, "mResourceConfig", (Object) null);
                return false;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(context.getPackageName());
            Collections.addAll(arrayList, (String[]) st);
            FieldUtils.writeField(ix, "mWhiteList", arrayList.toArray(new String[arrayList.size()]));
            return true;
        }

        public Object st(Context context, String str) {
            return st(ix(context), str);
        }

        private Object st(Object obj, String str) {
            if (obj == null) {
                return null;
            }
            try {
                return FieldUtils.readField(obj, str);
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
