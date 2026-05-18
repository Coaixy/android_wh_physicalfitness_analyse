package com.byazt.cn;

import com.alipay.sdk.packet.e;
import com.alipay.sdk.widget.d;
import com.baidu.mobads.sdk.internal.cm;
import com.byazt.iq.q;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.primitives.SignedBytes;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class k {
    public static final Map<com.byazt.iq.re, Integer> ix;
    public static final l[] st;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR})
    public static final class ix {
        public final boolean dm;
        public int eb;
        public int ix;
        public int k;
        public l[] l;
        public int lg;
        public boolean m;
        public final com.byazt.iq.l mi;
        public int re;
        public int st;

        public ix(com.byazt.iq.l lVar) {
            this(4096, true, lVar);
        }

        private int ix(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.l.length;
                while (true) {
                    length--;
                    i2 = this.k;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.l[length].lg;
                    i -= i4;
                    this.re -= i4;
                    this.eb--;
                    i3++;
                }
                l[] lVarArr = this.l;
                System.arraycopy(lVarArr, i2 + 1, lVarArr, i2 + 1 + i3, this.eb);
                l[] lVarArr2 = this.l;
                int i5 = this.k;
                Arrays.fill(lVarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.k += i3;
            }
            return i3;
        }

        private void st() {
            Arrays.fill(this.l, (Object) null);
            this.k = this.l.length - 1;
            this.eb = 0;
            this.re = 0;
        }

        public ix(int i, boolean z, com.byazt.iq.l lVar) {
            this.lg = Integer.MAX_VALUE;
            this.l = new l[8];
            this.k = r0.length - 1;
            this.eb = 0;
            this.re = 0;
            this.st = i;
            this.ix = i;
            this.dm = z;
            this.mi = lVar;
        }

        private void st(l lVar) {
            int i = lVar.lg;
            int i2 = this.ix;
            if (i > i2) {
                st();
                return;
            }
            ix((this.re + i) - i2);
            int i3 = this.eb + 1;
            l[] lVarArr = this.l;
            if (i3 > lVarArr.length) {
                l[] lVarArr2 = new l[lVarArr.length * 2];
                System.arraycopy(lVarArr, 0, lVarArr2, lVarArr.length, lVarArr.length);
                this.k = this.l.length - 1;
                this.l = lVarArr2;
            }
            int i4 = this.k;
            this.k = i4 - 1;
            this.l[i4] = lVar;
            this.eb++;
            this.re += i;
        }

        private void ix() {
            int i = this.ix;
            int i2 = this.re;
            if (i < i2) {
                if (i == 0) {
                    st();
                } else {
                    ix(i2 - i);
                }
            }
        }

        public void st(List<l> list) throws IOException {
            int i;
            int i2;
            if (this.m) {
                int i3 = this.lg;
                if (i3 < this.ix) {
                    st(i3, 31, 32);
                }
                this.m = false;
                this.lg = Integer.MAX_VALUE;
                st(this.ix, 31, 32);
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                l lVar = list.get(i4);
                com.byazt.iq.re re = lVar.mi.re();
                com.byazt.iq.re reVar = lVar.dm;
                Integer num = k.ix.get(re);
                if (num != null) {
                    int intValue = num.intValue();
                    i2 = intValue + 1;
                    if (i2 > 1 && i2 < 8) {
                        l[] lVarArr = k.st;
                        if (com.byazt.jj.l.st(lVarArr[intValue].dm, reVar)) {
                            i = i2;
                        } else if (com.byazt.jj.l.st(lVarArr[i2].dm, reVar)) {
                            i2 = intValue + 2;
                            i = i2;
                        }
                    }
                    i = i2;
                    i2 = -1;
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (i2 == -1) {
                    int i5 = this.k + 1;
                    int length = this.l.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (com.byazt.jj.l.st(this.l[i5].mi, re)) {
                            if (com.byazt.jj.l.st(this.l[i5].dm, reVar)) {
                                i2 = (i5 - this.k) + k.st.length;
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.k) + k.st.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    st(i2, 127, 128);
                } else if (i == -1) {
                    this.mi.lg(64);
                    st(re);
                    st(reVar);
                    st(lVar);
                } else if (re.st(l.st) && !l.re.equals(re)) {
                    st(i, 15, 0);
                    st(reVar);
                } else {
                    st(i, 63, 64);
                    st(reVar);
                    st(lVar);
                }
            }
        }

        public void st(int i, int i2, int i3) {
            if (i < i2) {
                this.mi.lg(i | i3);
                return;
            }
            this.mi.lg(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.mi.lg(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.mi.lg(i4);
        }

        public void st(com.byazt.iq.re reVar) throws IOException {
            if (this.dm && v.st().st(reVar) < reVar.mi()) {
                com.byazt.iq.l lVar = new com.byazt.iq.l();
                v.st().st(reVar, lVar);
                com.byazt.iq.re ax = lVar.ax();
                st(ax.mi(), 127, 128);
                this.mi.ix(ax);
                return;
            }
            st(reVar.mi(), 127, 0);
            this.mi.ix(reVar);
        }

        public void st(int i) {
            this.st = i;
            int min = Math.min(i, 16384);
            int i2 = this.ix;
            if (i2 == min) {
                return;
            }
            if (min < i2) {
                this.lg = Math.min(this.lg, min);
            }
            this.m = true;
            this.ix = min;
            ix();
        }
    }

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static final class st {
        public int dm;
        public final List<l> eb;
        public int ix;
        public int k;
        public int l;
        public final int mi;
        public final com.byazt.iq.eb re;
        public l[] st;

        public st(int i, q qVar) {
            this(i, i, qVar);
        }

        private int dm() throws IOException {
            return this.re.dm() & 255;
        }

        private void eb() {
            Arrays.fill(this.st, (Object) null);
            this.ix = this.st.length - 1;
            this.l = 0;
            this.k = 0;
        }

        private void k() {
            int i = this.dm;
            int i2 = this.k;
            if (i < i2) {
                if (i == 0) {
                    eb();
                } else {
                    st(i2 - i);
                }
            }
        }

        private int l(int i) {
            return this.ix + 1 + i;
        }

        private void mi() throws IOException {
            st(-1, new l(k.st(l()), l()));
        }

        private void re() throws IOException {
            this.eb.add(new l(k.st(l()), l()));
        }

        private int st(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.st.length;
                while (true) {
                    length--;
                    i2 = this.ix;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.st[length].lg;
                    i -= i4;
                    this.k -= i4;
                    this.l--;
                    i3++;
                }
                l[] lVarArr = this.st;
                System.arraycopy(lVarArr, i2 + 1, lVarArr, i2 + 1 + i3, this.l);
                this.ix += i3;
            }
            return i3;
        }

        public List<l> ix() {
            ArrayList arrayList = new ArrayList(this.eb);
            this.eb.clear();
            return arrayList;
        }

        public st(int i, int i2, q qVar) {
            this.eb = new ArrayList();
            this.st = new l[8];
            this.ix = r0.length - 1;
            this.l = 0;
            this.k = 0;
            this.mi = i;
            this.dm = i2;
            this.re = com.byazt.iq.sl.st(qVar);
        }

        public com.byazt.iq.re l() throws IOException {
            int dm = dm();
            boolean z = (dm & 128) == 128;
            int st = st(dm, 127);
            return z ? com.byazt.iq.re.st(v.st().st(this.re.mi(st))) : this.re.l(st);
        }

        private void ix(int i) throws IOException {
            if (mi(i)) {
                this.eb.add(k.st[i]);
                return;
            }
            int l = l(i - k.st.length);
            if (l >= 0) {
                l[] lVarArr = this.st;
                if (l <= lVarArr.length - 1) {
                    this.eb.add(lVarArr[l]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void k(int i) throws IOException {
            this.eb.add(new l(re(i), l()));
        }

        private boolean mi(int i) {
            return i >= 0 && i <= k.st.length - 1;
        }

        private com.byazt.iq.re re(int i) {
            if (mi(i)) {
                return k.st[i].mi;
            }
            return this.st[l(i - k.st.length)].mi;
        }

        private void eb(int i) throws IOException {
            st(-1, new l(re(i), l()));
        }

        public void st() throws IOException {
            while (!this.re.eb()) {
                byte dm = this.re.dm();
                int i = dm & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((dm & 128) == 128) {
                    ix(st(i, 127) - 1);
                } else if (i == 64) {
                    mi();
                } else if ((dm & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                    eb(st(i, 63) - 1);
                } else if ((dm & 32) == 32) {
                    int st = st(i, 31);
                    this.dm = st;
                    if (st >= 0 && st <= this.mi) {
                        k();
                    } else {
                        throw new IOException("Invalid dynamic table size update " + this.dm);
                    }
                } else if (i != 16 && i != 0) {
                    k(st(i, 15) - 1);
                } else {
                    re();
                }
            }
        }

        private void st(int i, l lVar) {
            this.eb.add(lVar);
            int i2 = lVar.lg;
            if (i != -1) {
                i2 -= this.st[l(i)].lg;
            }
            int i3 = this.dm;
            if (i2 > i3) {
                eb();
                return;
            }
            int st = st((this.k + i2) - i3);
            if (i == -1) {
                int i4 = this.l + 1;
                l[] lVarArr = this.st;
                if (i4 > lVarArr.length) {
                    l[] lVarArr2 = new l[lVarArr.length * 2];
                    System.arraycopy(lVarArr, 0, lVarArr2, lVarArr.length, lVarArr.length);
                    this.ix = this.st.length - 1;
                    this.st = lVarArr2;
                }
                int i5 = this.ix;
                this.ix = i5 - 1;
                this.st[i5] = lVar;
                this.l++;
            } else {
                this.st[i + l(i) + st] = lVar;
            }
            this.k += i2;
        }

        public int st(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int dm = dm();
                if ((dm & 128) == 0) {
                    return i2 + (dm << i4);
                }
                i2 += (dm & 127) << i4;
                i4 += 7;
            }
        }
    }

    static {
        l lVar = new l(l.re, "");
        com.byazt.iq.re reVar = l.l;
        l lVar2 = new l(reVar, "GET");
        l lVar3 = new l(reVar, "POST");
        com.byazt.iq.re reVar2 = l.k;
        l lVar4 = new l(reVar2, "/");
        l lVar5 = new l(reVar2, "/index.html");
        com.byazt.iq.re reVar3 = l.eb;
        l lVar6 = new l(reVar3, "http");
        l lVar7 = new l(reVar3, "https");
        com.byazt.iq.re reVar4 = l.ix;
        st = new l[]{lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, new l(reVar4, "200"), new l(reVar4, "204"), new l(reVar4, "206"), new l(reVar4, "304"), new l(reVar4, "400"), new l(reVar4, cm.b), new l(reVar4, "500"), new l("accept-charset", ""), new l("accept-encoding", "gzip, deflate"), new l("accept-language", ""), new l("accept-ranges", ""), new l("accept", ""), new l("access-control-allow-origin", ""), new l("age", ""), new l("allow", ""), new l("authorization", ""), new l("cache-control", ""), new l("content-disposition", ""), new l("content-encoding", ""), new l("content-language", ""), new l("content-length", ""), new l("content-location", ""), new l("content-range", ""), new l(e.d, ""), new l("cookie", ""), new l("date", ""), new l(FileDownloadModel.ETAG, ""), new l("expect", ""), new l("expires", ""), new l("from", ""), new l("host", ""), new l("if-match", ""), new l("if-modified-since", ""), new l("if-none-match", ""), new l("if-range", ""), new l("if-unmodified-since", ""), new l("last-modified", ""), new l("link", ""), new l("location", ""), new l("max-forwards", ""), new l("proxy-authenticate", ""), new l("proxy-authorization", ""), new l(SessionDescription.ATTR_RANGE, ""), new l("referer", ""), new l(d.n, ""), new l("retry-after", ""), new l("server", ""), new l("set-cookie", ""), new l("strict-transport-security", ""), new l("transfer-encoding", ""), new l("user-agent", ""), new l("vary", ""), new l(SocializeProtocolConstants.PROTOCOL_KEY_VERIFY_MEDIA, ""), new l("www-authenticate", "")};
        ix = st();
    }

    private static Map<com.byazt.iq.re, Integer> st() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(st.length);
        int i = 0;
        while (true) {
            l[] lVarArr = st;
            if (i >= lVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(lVarArr[i].mi)) {
                linkedHashMap.put(lVarArr[i].mi, Integer.valueOf(i));
            }
            i++;
        }
    }

    public static com.byazt.iq.re st(com.byazt.iq.re reVar) throws IOException {
        int mi = reVar.mi();
        for (int i = 0; i < mi; i++) {
            byte st2 = reVar.st(i);
            if (st2 >= 65 && st2 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + reVar.st());
            }
        }
        return reVar;
    }
}
