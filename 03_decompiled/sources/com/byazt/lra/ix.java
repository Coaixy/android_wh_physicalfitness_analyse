package com.byazt.lra;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.mi;
import com.byazt.hd.re;
import com.byazt.mr.e;
import com.byazt.mr.i;
import com.byazt.mr.x;
import com.byazt.xs.k;
import com.byazt.yk.l;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 771, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final String ix;
    public static volatile ix k;
    public static final String st;
    public final l l = new k.st().st("lottie_tpl_info").st(com.byazt.cb.st.st().l().getContext()).st(1).st(com.byazt.cb.st.st().l().sl()).st();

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
        sb.append("audio");
        st = sb.toString();
        ix = "tt_derive" + str + "lottie" + str + "anim_img";
    }

    private ix() {
    }

    public void ix(String str, final st<Bitmap> stVar) {
        i eb = com.byazt.cb.st.st().eb();
        if (eb != null) {
            eb.from(str).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.lra.ix.3
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str2, Throwable th) {
                    st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.st(i, "load ad pic fail: ".concat(String.valueOf(str2)));
                    }
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    st stVar2;
                    try {
                        Bitmap result = eVar.getResult();
                        if (result == null || (stVar2 = stVar) == null) {
                            return;
                        }
                        stVar2.st(result);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            }, 4);
        } else if (stVar != null) {
            stVar.st(-1, "imageCenter is null");
        }
    }

    public static ix st() {
        if (k == null) {
            synchronized (ix.class) {
                try {
                    if (k == null) {
                        k = new ix();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public void st(Context context, com.byazt.lra.st stVar) {
        if (stVar != null) {
            String l = stVar.l();
            if (!TextUtils.isEmpty(l)) {
                ix(l, null);
            }
            String st2 = stVar.st();
            if (TextUtils.isEmpty(st2) || !TextUtils.isEmpty(st(st2))) {
                return;
            }
            st(st2, (st<String>) null);
        }
    }

    public void st(final String str, final st<String> stVar) {
        com.byazt.rf.l eb = com.byazt.cb.st.st().l().eb();
        if (eb == null) {
            return;
        }
        eb.st(str);
        eb.st(new com.byazt.ng.st() { // from class: com.byazt.lra.ix.1
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                String eb2;
                boolean z = false;
                if (ixVar != null) {
                    try {
                        if (ixVar.lg() && (eb2 = ixVar.eb()) != null) {
                            try {
                                ax.st("TTDeriveTplManager", "lottie content is ok, version: " + new JSONObject(eb2).optString("v"));
                                ix.this.st(str, eb2);
                                st stVar2 = stVar;
                                if (stVar2 != null) {
                                    stVar2.st(eb2);
                                    return;
                                }
                                return;
                            } catch (JSONException e) {
                                ax.st(e);
                                if (stVar != null) {
                                    String message = e.getMessage();
                                    if (message != null && message.length() > 100) {
                                        message = message.substring(0, 100);
                                    }
                                    stVar.st(10006, "lottieJsonUrl加载失败0, " + message);
                                    return;
                                }
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        ax.st(th);
                        st stVar3 = stVar;
                        if (stVar3 != null) {
                            stVar3.st(10001, "lottieJsonUrl加载失败2, " + th.getMessage());
                            return;
                        }
                        return;
                    }
                }
                st stVar4 = stVar;
                if (stVar4 != null) {
                    StringBuilder sb = new StringBuilder("lottieJsonUrl加载失败1, response is not null:");
                    sb.append(ixVar != null);
                    sb.append(", isSuccess:");
                    if (ixVar != null && ixVar.lg()) {
                        z = true;
                    }
                    sb.append(z);
                    stVar4.st(10001, sb.toString());
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                st stVar2 = stVar;
                if (stVar2 != null) {
                    stVar2.st(10001, "lottieJsonUrl加载失败3, " + iOException.getMessage());
                }
            }
        });
    }

    public void st(Context context, String str, final st<Bitmap> stVar) {
        i eb = com.byazt.cb.st.st().eb();
        if (eb != null) {
            eb.from(str).cacheDir(st(context)).config(Bitmap.Config.ARGB_4444).type(2).to(new x<Bitmap>() { // from class: com.byazt.lra.ix.2
                @Override // com.byazt.mr.x
                public void onFailed(int i, String str2, Throwable th) {
                    st stVar2 = stVar;
                    if (stVar2 != null) {
                        stVar2.st(i, "load lottie pic fail: ".concat(String.valueOf(str2)));
                    }
                }

                @Override // com.byazt.mr.x
                public void onSuccess(e<Bitmap> eVar) {
                    st stVar2;
                    try {
                        Bitmap result = eVar.getResult();
                        if (result == null || (stVar2 = stVar) == null) {
                            return;
                        }
                        stVar2.st(result);
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            }, 4);
        } else if (stVar != null) {
            stVar.st(-1, "imageCenter is null");
        }
    }

    public String st(String str) {
        String ix2 = re.ix(str);
        if (TextUtils.isEmpty(ix2)) {
            return null;
        }
        return this.l.get(ix2, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2) {
        String ix2 = re.ix(str);
        if (TextUtils.isEmpty(ix2)) {
            return;
        }
        this.l.put(ix2, str2);
    }

    public String st(Context context) {
        return mi.st(context, com.byazt.cb.st.st().l().sl(), ix).getAbsolutePath();
    }
}
