package com.byazt.jg;

import com.byazt.gq.e;
import com.byazt.gq.q;
import com.byazt.gq.wy;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

@com.byazt.od.st(st = {0, 1, 742, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class re {
    public final k ix;
    public final e k;
    public final com.byazt.gq.eb l;
    public int re;
    public final com.byazt.gq.st st;
    public List<Proxy> eb = Collections.emptyList();
    public List<InetSocketAddress> mi = Collections.emptyList();
    public final List<wy> dm = new ArrayList();

    @com.byazt.od.st(st = {0, 1, 742, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static final class st {
        public int ix = 0;
        public final List<wy> st;

        public st(List<wy> list) {
            this.st = list;
        }

        public wy ix() {
            if (!st()) {
                throw new NoSuchElementException();
            }
            List<wy> list = this.st;
            int i = this.ix;
            this.ix = i + 1;
            return list.get(i);
        }

        public List<wy> l() {
            return new ArrayList(this.st);
        }

        public boolean st() {
            return this.ix < this.st.size();
        }
    }

    public re(com.byazt.gq.st stVar, k kVar, com.byazt.gq.eb ebVar, e eVar) throws IOException {
        this.st = stVar;
        this.ix = kVar;
        this.l = ebVar;
        this.k = eVar;
        st(stVar.st(), stVar.dm());
    }

    private Proxy k() throws IOException {
        if (!l()) {
            throw new SocketException("No route to " + this.st.st().mi() + "; exhausted proxy configurations: " + this.eb);
        }
        List<Proxy> list = this.eb;
        int i = this.re;
        this.re = i + 1;
        Proxy proxy = list.get(i);
        st(proxy);
        return proxy;
    }

    private boolean l() {
        return this.re < this.eb.size();
    }

    public st ix() throws IOException {
        if (!st()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (l()) {
            Proxy k = k();
            int size = this.mi.size();
            for (int i = 0; i < size; i++) {
                wy wyVar = new wy(this.st, k, this.mi.get(i));
                if (this.ix.l(wyVar)) {
                    this.dm.add(wyVar);
                } else {
                    arrayList.add(wyVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.dm);
            this.dm.clear();
        }
        return new st(arrayList);
    }

    public boolean st() {
        return l() || !this.dm.isEmpty();
    }

    public void st(wy wyVar, IOException iOException) {
        if (wyVar.ix().type() != Proxy.Type.DIRECT && this.st.mi() != null) {
            this.st.mi().connectFailed(this.st.st().ix(), wyVar.ix().address(), iOException);
        }
        this.ix.st(wyVar);
    }

    private void st(q qVar, Proxy proxy) throws IOException {
        List<Proxy> st2;
        if (proxy != null) {
            this.eb = Collections.singletonList(proxy);
        } else {
            try {
                List<Proxy> select = this.st.mi().select(qVar.ix());
                if (select != null && !select.isEmpty()) {
                    st2 = com.byazt.jj.l.st(select);
                } else {
                    st2 = com.byazt.jj.l.st(Proxy.NO_PROXY);
                }
                this.eb = st2;
            } catch (IllegalArgumentException unused) {
                throw new IOException();
            }
        }
        this.re = 0;
    }

    private void st(Proxy proxy) throws IOException {
        String mi;
        int dm;
        this.mi = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                mi = st(inetSocketAddress);
                dm = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + address.getClass());
            }
        } else {
            mi = this.st.st().mi();
            dm = this.st.st().dm();
        }
        if (dm > 0 && dm <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.mi.add(InetSocketAddress.createUnresolved(mi, dm));
                return;
            }
            List<InetAddress> st2 = this.st.ix().st(mi);
            if (st2.isEmpty()) {
                return;
            }
            int size = st2.size();
            for (int i = 0; i < size; i++) {
                this.mi.add(new InetSocketAddress(st2.get(i), dm));
            }
            return;
        }
        throw new SocketException("No route to " + mi + ":" + dm + "; port is out of range");
    }

    public static String st(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
