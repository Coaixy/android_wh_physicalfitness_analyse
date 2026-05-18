package com.byazt.fn;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 503, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final String ix;
    public static final String st;

    public interface st<T> {
        void st(int i, String str);

        void st(T t);
    }

    static {
        StringBuilder sb = new StringBuilder("tt_derive");
        String str = File.separator;
        sb.append(str);
        sb.append("lottie");
        sb.append(str);
        sb.append("anim_img");
        st = sb.toString();
        ix = "tt_derive" + str + "lottie" + str + "anim_video";
    }

    public static String ix(Context context) {
        return com.byazt.hd.mi.st(context, com.byazt.cb.st.st().l().sl(), ix).getAbsolutePath();
    }

    public static String st(Context context) {
        return com.byazt.hd.mi.st(context, com.byazt.cb.st.st().l().sl(), st).getAbsolutePath();
    }

    public static void st(String str, Context context, final st<File> stVar) {
        if (context == null || TextUtils.isEmpty(str)) {
            if (stVar != null) {
                stVar.st(2, "url is empty");
                return;
            }
            return;
        }
        com.byazt.rf.ix k = com.byazt.cb.st.st().l().k();
        if (k == null) {
            if (stVar != null) {
                stVar.st(3, "exec is null");
            }
        } else {
            final String st2 = st(context);
            final String ix2 = com.byazt.hd.re.ix(str);
            k.st(str);
            k.st(st2, ix2);
            k.st(new com.byazt.ng.st() { // from class: com.byazt.fn.ix.1
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (st.this != null) {
                        File file = new File(st2, ix2);
                        if (file.exists()) {
                            st.this.st(file);
                        } else {
                            st.this.st(4, "file not exist");
                        }
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    st stVar2 = st.this;
                    if (stVar2 != null) {
                        stVar2.st(1, "net err: " + iOException.getMessage());
                    }
                }
            });
        }
    }
}
