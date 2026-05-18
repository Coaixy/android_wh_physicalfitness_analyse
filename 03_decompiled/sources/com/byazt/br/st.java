package com.byazt.br;

import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.lf.l;
import com.byazt.nf.mi;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MAX_JITTER_BUFFER_DELAY, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st implements l.st {
    public ix ix = new ix();
    public final l.st st;

    /* renamed from: com.byazt.br.st$st, reason: collision with other inner class name */
    public interface InterfaceC0128st {
        void st(String str, String str2);
    }

    public st(l.st stVar) {
        this.st = stVar;
    }

    @Override // com.byazt.lf.l.st
    public void eb(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.st.eb(str, str2);
        } else {
            st(str, str2, new InterfaceC0128st() { // from class: com.byazt.br.st.5
                @Override // com.byazt.br.st.InterfaceC0128st
                public void st(String str3, String str4) {
                    st.this.st.eb(str3, str4);
                }
            });
        }
    }

    @Override // com.byazt.lf.l.st
    public void k(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.st.k(str, str2);
        } else {
            st(str, str2, new InterfaceC0128st() { // from class: com.byazt.br.st.4
                @Override // com.byazt.br.st.InterfaceC0128st
                public void st(String str3, String str4) {
                    st.this.st.k(str3, str4);
                }
            });
        }
    }

    @Override // com.byazt.lf.l.st
    public void l(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.st.l(str, str2);
        } else {
            st(str, str2, new InterfaceC0128st() { // from class: com.byazt.br.st.3
                @Override // com.byazt.br.st.InterfaceC0128st
                public void st(String str3, String str4) {
                    st.this.st.l(str3, str4);
                }
            });
        }
    }

    @Override // com.byazt.lf.l.st
    public void ix(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.st.ix(str, str2);
        } else {
            st(str, str2, new InterfaceC0128st() { // from class: com.byazt.br.st.2
                @Override // com.byazt.br.st.InterfaceC0128st
                public void st(String str3, String str4) {
                    st.this.st.ix(str3, str4);
                }
            });
        }
    }

    @Override // com.byazt.lf.l.st
    public void st(String str, String str2) {
        if (str2 == null || str2.length() <= 4096) {
            this.st.st(str, str2);
        } else {
            st(str, str2, new InterfaceC0128st() { // from class: com.byazt.br.st.1
                @Override // com.byazt.br.st.InterfaceC0128st
                public void st(String str3, String str4) {
                    st.this.st.st(str3, str4);
                }
            });
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MAX_JITTER_BUFFER_DELAY, 100})
    public class ix {
        private ix() {
        }

        public void st(String str, String str2, InterfaceC0128st interfaceC0128st) {
            String hexString = Integer.toHexString(str2.hashCode());
            int i = 0;
            while (i < str2.length()) {
                int min = Math.min(i + 4096, str2.length());
                interfaceC0128st.st(st(str, hexString, i, min), str2.substring(i, min));
                i = min;
            }
        }

        private String st(String str, String str2, int i, int i2) {
            return str + BundleUtil.UNDERLINE_TAG + i + BundleUtil.UNDERLINE_TAG + i2 + BundleUtil.UNDERLINE_TAG + str2;
        }
    }

    @Override // com.byazt.lf.l.st
    public void ix(String str, String str2, Throwable th) {
        this.st.ix(str, str2, th);
    }

    @Override // com.byazt.lf.l.st
    public void st(String str, String str2, Throwable th) {
        this.st.st(str, str2, th);
    }

    @Override // com.byazt.lf.l.st
    public void st(String str, Throwable th) {
        this.st.st(str, th);
    }

    @Override // com.byazt.lf.l.st
    public void st() {
        this.st.st();
    }

    private void st(final String str, final String str2, final InterfaceC0128st interfaceC0128st) {
        try {
            if (mi.st()) {
                mi.ix(new lg("log-big-str") { // from class: com.byazt.br.st.6
                    @Override // java.lang.Runnable
                    public void run() {
                        st.this.ix.st(str, str2, interfaceC0128st);
                    }
                });
            } else {
                this.ix.st(str, str2, interfaceC0128st);
            }
        } catch (Throwable th) {
            ax.ix("", "print big Str failed!", th);
        }
    }
}
