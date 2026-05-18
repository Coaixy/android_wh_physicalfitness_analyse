package com.byazt.rf;

import android.text.TextUtils;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.re;
import com.byazt.lx.sl;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 734, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends k {
    public st(sl slVar) {
        super(slVar);
    }

    public void st(final com.byazt.ng.st stVar) {
        try {
            ax.st stVar2 = new ax.st();
            stVar2.st((Object) ix());
            ix("Range", "bytes=0-");
            if (TextUtils.isEmpty(this.re)) {
                stVar.st(this, new IOException("Url is Empty"));
                return;
            }
            stVar2.st(this.re);
            st(stVar2);
            this.l.st(stVar2.st().ix()).st(new com.byazt.lx.l() { // from class: com.byazt.rf.st.1
                @Override // com.byazt.lx.l
                public void onFailure(com.byazt.lx.ix ixVar, IOException iOException) {
                    com.byazt.ng.st stVar3 = stVar;
                    if (stVar3 != null) {
                        stVar3.st(st.this, iOException);
                    }
                }

                @Override // com.byazt.lx.l
                public void onResponse(com.byazt.lx.ix ixVar, e eVar) throws IOException {
                    int intValue;
                    byte[] bArr;
                    InputStream l;
                    if (stVar != null) {
                        HashMap hashMap = new HashMap();
                        if (eVar != null) {
                            com.byazt.kf.ix ixVar2 = new com.byazt.kf.ix(eVar.k(), eVar.l(), eVar.eb(), hashMap, null, eVar.ix(), eVar.st());
                            if (!eVar.k()) {
                                stVar.st(st.this, ixVar2);
                                return;
                            }
                            InputStream inputStream = null;
                            try {
                                re mi = eVar.mi();
                                if (mi != null) {
                                    for (int i = 0; i < mi.st(); i++) {
                                        hashMap.put(mi.st(i), mi.ix(i));
                                    }
                                }
                                intValue = Long.valueOf(eVar.re().st()).intValue();
                                bArr = new byte[intValue];
                                l = eVar.re().l();
                            } catch (Throwable th) {
                                th = th;
                            }
                            try {
                                if (l.read(bArr) == intValue) {
                                    ixVar2.st(bArr);
                                } else {
                                    ixVar2 = new com.byazt.kf.ix(false, eVar.l(), "Byte opt fail", hashMap, null, eVar.ix(), eVar.st());
                                }
                                stVar.st(st.this, ixVar2);
                                try {
                                    l.close();
                                } catch (Throwable unused) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = l;
                                try {
                                    com.byazt.hd.ax.st(th);
                                    stVar.st(st.this, new IOException(th.getMessage()));
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                } catch (Throwable th3) {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                    }
                }
            });
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    @Override // com.byazt.rf.k
    public com.byazt.kf.ix st() {
        InputStream inputStream;
        try {
            ax.st stVar = new ax.st();
            stVar.st((Object) ix());
            ix("Range", "bytes=0-");
            if (TextUtils.isEmpty(this.re)) {
                com.byazt.hd.ax.k("ByteDownloadExecutor", "execute: Url is Empty");
                return null;
            }
            stVar.st(this.re);
            st(stVar);
            e ix = this.l.st(stVar.st().ix()).ix();
            if (ix == null || !ix.k()) {
                return null;
            }
            HashMap hashMap = new HashMap();
            re mi = ix.mi();
            if (mi != null) {
                for (int i = 0; i < mi.st(); i++) {
                    hashMap.put(mi.st(i), mi.ix(i));
                }
            }
            long st = ix.re().st();
            byte[] bArr = new byte[Long.valueOf(st).intValue()];
            inputStream = ix.re().l();
            try {
                if (inputStream.read(bArr) == st) {
                    com.byazt.kf.ix ixVar = new com.byazt.kf.ix(ix.k(), ix.l(), ix.eb(), hashMap, null, ix.ix(), ix.st());
                    ixVar.st(bArr);
                    try {
                        inputStream.close();
                    } catch (Throwable unused) {
                    }
                    return ixVar;
                }
                com.byazt.kf.ix ixVar2 = new com.byazt.kf.ix(false, ix.l(), "Byte opt fail", hashMap, null, ix.ix(), ix.st());
                try {
                    inputStream.close();
                } catch (Throwable unused2) {
                }
                return ixVar2;
            } catch (Throwable th) {
                th = th;
                try {
                    com.byazt.hd.ax.st(th);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }
}
