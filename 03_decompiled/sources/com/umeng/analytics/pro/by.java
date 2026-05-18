package com.umeng.analytics.pro;

import com.umeng.analytics.pro.co;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class by {

    /* renamed from: a, reason: collision with root package name */
    private final cu f11238a;
    private final dh b;

    public by() {
        this(new co.a());
    }

    private cp j(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        this.b.a(bArr);
        int length = ccVarArr.length + 1;
        cc[] ccVarArr2 = new cc[length];
        int i = 0;
        ccVarArr2[0] = ccVar;
        int i2 = 0;
        while (i2 < ccVarArr.length) {
            int i3 = i2 + 1;
            ccVarArr2[i3] = ccVarArr[i2];
            i2 = i3;
        }
        this.f11238a.j();
        cp cpVar = null;
        while (i < length) {
            cpVar = this.f11238a.l();
            if (cpVar.b == 0 || cpVar.c > ccVarArr2[i].a()) {
                return null;
            }
            if (cpVar.c != ccVarArr2[i].a()) {
                cx.a(this.f11238a, cpVar.b);
                this.f11238a.m();
            } else {
                i++;
                if (i < length) {
                    this.f11238a.j();
                }
            }
        }
        return cpVar;
    }

    public void a(bv bvVar, byte[] bArr) throws cb {
        try {
            this.b.a(bArr);
            bvVar.read(this.f11238a);
        } finally {
            this.b.e();
            this.f11238a.B();
        }
    }

    public Byte b(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Byte) a((byte) 3, bArr, ccVar, ccVarArr);
    }

    public Double c(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Double) a((byte) 4, bArr, ccVar, ccVarArr);
    }

    public Short d(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Short) a((byte) 6, bArr, ccVar, ccVarArr);
    }

    public Integer e(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Integer) a((byte) 8, bArr, ccVar, ccVarArr);
    }

    public Long f(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Long) a((byte) 10, bArr, ccVar, ccVarArr);
    }

    public String g(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (String) a((byte) 11, bArr, ccVar, ccVarArr);
    }

    public ByteBuffer h(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (ByteBuffer) a((byte) 100, bArr, ccVar, ccVarArr);
    }

    public Short i(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        try {
            try {
                if (j(bArr, ccVar, ccVarArr) != null) {
                    this.f11238a.j();
                    return Short.valueOf(this.f11238a.l().c);
                }
                this.b.e();
                this.f11238a.B();
                return null;
            } catch (Exception e) {
                throw new cb(e);
            }
        } finally {
            this.b.e();
            this.f11238a.B();
        }
    }

    public by(cw cwVar) {
        dh dhVar = new dh();
        this.b = dhVar;
        this.f11238a = cwVar.a(dhVar);
    }

    public void a(bv bvVar, String str, String str2) throws cb {
        try {
            try {
                a(bvVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new cb("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f11238a.B();
        }
    }

    public void a(bv bvVar, byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        try {
            try {
                if (j(bArr, ccVar, ccVarArr) != null) {
                    bvVar.read(this.f11238a);
                }
            } catch (Exception e) {
                throw new cb(e);
            }
        } finally {
            this.b.e();
            this.f11238a.B();
        }
    }

    public Boolean a(byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        return (Boolean) a((byte) 2, bArr, ccVar, ccVarArr);
    }

    private Object a(byte b, byte[] bArr, cc ccVar, cc... ccVarArr) throws cb {
        try {
            try {
                cp j = j(bArr, ccVar, ccVarArr);
                if (j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && j.b == 11) {
                                                    return this.f11238a.z();
                                                }
                                            } else if (j.b == 10) {
                                                return Long.valueOf(this.f11238a.x());
                                            }
                                        } else if (j.b == 11) {
                                            return this.f11238a.A();
                                        }
                                    } else if (j.b == 8) {
                                        return Integer.valueOf(this.f11238a.w());
                                    }
                                } else if (j.b == 6) {
                                    return Short.valueOf(this.f11238a.v());
                                }
                            } else if (j.b == 4) {
                                return Double.valueOf(this.f11238a.y());
                            }
                        } else if (j.b == 3) {
                            return Byte.valueOf(this.f11238a.u());
                        }
                    } else if (j.b == 2) {
                        return Boolean.valueOf(this.f11238a.t());
                    }
                }
                this.b.e();
                this.f11238a.B();
                return null;
            } catch (Exception e) {
                throw new cb(e);
            }
        } finally {
            this.b.e();
            this.f11238a.B();
        }
    }

    public void a(bv bvVar, String str) throws cb {
        a(bvVar, str.getBytes());
    }
}
