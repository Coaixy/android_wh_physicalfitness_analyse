package com.geetest.core;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.geetest.core.r0;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.life.humanaction.staisport.Constants;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.cert.CertificateParsingException;
import java.text.DateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class n {
    public static final Map<Integer, String> M;
    public static final Map<Integer, String> N;
    public static final Map<Integer, String> O;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public Boolean H;
    public Boolean I;
    public Boolean J;
    public Boolean K;
    public Boolean L;

    /* renamed from: a, reason: collision with root package name */
    public Integer f4347a;
    public Integer b;
    public Integer c;
    public Integer d;
    public Long e;
    public Boolean f;
    public Date g;
    public Date h;
    public Date i;
    public Integer j;
    public Boolean k;
    public Integer l;
    public Boolean m;
    public Boolean n;
    public String o;
    public Date p;
    public Boolean q;
    public Boolean r;
    public p s;
    public Integer t;
    public Integer u;
    public Integer v;
    public Integer w;
    public i x;
    public String y;
    public String z;

    static {
        HashMap hashMap = new HashMap();
        M = hashMap;
        hashMap.put(1, "NONE");
        hashMap.put(2, "OAEP");
        hashMap.put(3, "PSS");
        hashMap.put(4, "PKCS1 ENCRYPT");
        hashMap.put(5, "PKCS1 SIGN");
        hashMap.put(64, "PKCS7");
        HashMap hashMap2 = new HashMap();
        N = hashMap2;
        hashMap2.put(0, "NONE");
        hashMap2.put(1, "MD5");
        hashMap2.put(2, "SHA1");
        hashMap2.put(3, "SHA224");
        hashMap2.put(4, "SHA256");
        hashMap2.put(5, "SHA384");
        hashMap2.put(6, "SHA512");
        HashMap hashMap3 = new HashMap();
        O = hashMap3;
        hashMap3.put(1, "DECRYPT");
        hashMap3.put(0, "ENCRYPT");
        hashMap3.put(2, "SIGN");
        hashMap3.put(3, "VERIFY");
        hashMap3.put(5, "WRAP");
    }

    public n(u uVar) throws CertificateParsingException {
        if (!(uVar instanceof r0)) {
            throw new CertificateParsingException("Expected sequence for authorization list, found " + uVar.getClass().getName());
        }
        s0 l = ((r0) uVar).l();
        for (y0 a2 = a(l); a2 != null; a2 = a(l)) {
            int k = a2.k();
            o0 d = a2.j().d();
            if (k == 1) {
                c.d(d);
            } else if (k == 2) {
                this.b = Integer.valueOf(c.c(d));
            } else if (k == 3) {
                this.c = Integer.valueOf(c.c(d));
            } else if (k == 5) {
                c.d(d);
            } else if (k == 6) {
                c.d(d);
            } else if (k == 600) {
                this.n = Boolean.TRUE;
            } else if (k == 601) {
                this.o = new String(c.b(d));
            } else if (k == 10) {
                this.d = Integer.valueOf(c.c(d));
            } else if (k == 200) {
                this.e = c.e(d);
            } else if (k == 203) {
                c.d(d);
            } else if (k == 303) {
                this.r = Boolean.TRUE;
            } else if (k == 305) {
                this.f = Boolean.TRUE;
            } else if (k == 405) {
                this.j = Integer.valueOf(c.c(d));
            } else if (k != 723) {
                switch (k) {
                    case 400:
                        this.g = c.a(d);
                        break;
                    case 401:
                        this.h = c.a(d);
                        break;
                    case 402:
                        this.i = c.a(d);
                        break;
                    default:
                        switch (k) {
                            case 503:
                                this.k = Boolean.TRUE;
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED /* 504 */:
                                c.c(d);
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS /* 505 */:
                                this.l = Integer.valueOf(c.c(d));
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_APKFILE /* 506 */:
                                this.m = Boolean.TRUE;
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT /* 507 */:
                                this.H = Boolean.TRUE;
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB /* 508 */:
                                this.I = Boolean.TRUE;
                                break;
                            case 509:
                                this.J = Boolean.TRUE;
                                break;
                            default:
                                switch (k) {
                                    case 701:
                                        this.p = c.a(d);
                                        break;
                                    case 702:
                                        c.c(d);
                                        break;
                                    case 703:
                                        this.q = Boolean.TRUE;
                                        break;
                                    case 704:
                                        this.s = new p(d);
                                        break;
                                    case 705:
                                        this.t = Integer.valueOf(c.c(d));
                                        break;
                                    case 706:
                                        this.u = Integer.valueOf(c.c(d));
                                        break;
                                    default:
                                        switch (k) {
                                            case 709:
                                                this.x = new i(c.b(c.b(d)));
                                                break;
                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO /* 710 */:
                                                this.y = a(d);
                                                break;
                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD /* 711 */:
                                                this.z = a(d);
                                                break;
                                            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_EXIT /* 712 */:
                                                this.E = a(d);
                                                break;
                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT /* 713 */:
                                                this.A = a(d);
                                                break;
                                            case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_ERROR_EXIT /* 714 */:
                                                this.B = a(d);
                                                break;
                                            case 715:
                                                this.D = a(d);
                                                break;
                                            case 716:
                                                this.F = a(d);
                                                break;
                                            case 717:
                                                this.G = a(d);
                                                break;
                                            case 718:
                                                this.v = Integer.valueOf(c.c(d));
                                                break;
                                            case AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD /* 719 */:
                                                this.w = Integer.valueOf(c.c(d));
                                                break;
                                            case Constants.previewHeight /* 720 */:
                                                this.K = Boolean.TRUE;
                                                break;
                                            case 721:
                                                this.L = Boolean.TRUE;
                                                break;
                                            default:
                                                throw new CertificateParsingException("Unknown tag " + k + " found");
                                        }
                                }
                        }
                }
            } else {
                this.C = a(d);
            }
        }
    }

    public static y0 a(s0 s0Var) throws CertificateParsingException {
        try {
            u f = ((r0.a) s0Var).f();
            if (f == null || (f instanceof y0)) {
                return (y0) f;
            }
            throw new CertificateParsingException("Expected tagged object, found " + f.getClass().getName());
        } catch (IOException e) {
            throw new CertificateParsingException("Failed to parse ASN1 sequence", e);
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.b != null) {
            sb.append("\nAlgorithm: ");
            int intValue = this.b.intValue();
            if (intValue == 1) {
                str2 = "RSA";
            } else if (intValue == 3) {
                str2 = "ECDSA";
            } else if (intValue == 128) {
                str2 = "HMAC";
            } else if (intValue == 32) {
                str2 = "AES";
            } else if (intValue != 33) {
                str2 = "Unknown (" + intValue + ")";
            } else {
                str2 = "3DES";
            }
            sb.append(str2);
        }
        if (this.c != null) {
            sb.append("\nKeySize: ");
            sb.append(this.c);
        }
        if (this.d != null) {
            sb.append("\nEC Curve: ");
            Integer num = this.d;
            if (num == null) {
                str = "NULL";
            } else {
                int intValue2 = num.intValue();
                if (intValue2 == 0) {
                    str = "secp224r1";
                } else if (intValue2 == 1) {
                    str = "secp256r1";
                } else if (intValue2 == 2) {
                    str = "secp384r1";
                } else if (intValue2 == 3) {
                    str = "secp521r1";
                } else if (intValue2 != 4) {
                    str = "unknown (" + num + ")";
                } else {
                    str = "CURVE_25519";
                }
            }
            sb.append(str);
        }
        if (this.e != null) {
            sb.append("\nRSA exponent: ");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append("\nEarly boot only");
        }
        if (this.g != null) {
            sb.append("\nActive: ");
            sb.append(DateFormat.getDateTimeInstance().format(this.g));
        }
        if (this.h != null) {
            sb.append("\nOrigination expire: ");
            sb.append(DateFormat.getDateTimeInstance().format(this.h));
        }
        if (this.i != null) {
            sb.append("\nUsage expire: ");
            sb.append(DateFormat.getDateTimeInstance().format(this.i));
        }
        if (this.j != null) {
            sb.append("\nUsage count limit: ");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append("\nNo Auth Required");
        }
        if (this.l != null) {
            sb.append("\nAuth timeout: ");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append("\nAllow While On Body");
        }
        if (this.n != null) {
            sb.append("\nAll Applications");
        }
        if (this.o != null) {
            sb.append("\nApplication ID: ");
            sb.append(this.o);
        }
        if (this.p != null) {
            sb.append("\nCreated: ");
            sb.append(DateFormat.getDateTimeInstance().format(this.p));
        }
        if (this.q != null) {
            sb.append("\nRollback resistant");
        }
        if (this.r != null) {
            sb.append("\nRollback resistance");
        }
        if (this.s != null) {
            sb.append("\nRoot of Trust:\n");
            sb.append(this.s);
        }
        if (this.t != null) {
            sb.append("\nOS Version: ");
            sb.append(this.t);
        }
        if (this.u != null) {
            sb.append("\nOS Patchlevel: ");
            sb.append(this.u);
        }
        if (this.v != null) {
            sb.append("\nVendor Patchlevel: ");
            sb.append(this.v);
        }
        if (this.w != null) {
            sb.append("\nBoot Patchlevel: ");
            sb.append(this.w);
        }
        if (this.x != null) {
            sb.append("\nAttestation Application Id:\n");
            sb.append(this.x);
        }
        if (this.H != null) {
            sb.append("\nUser presence required");
        }
        if (this.I != null) {
            sb.append("\nConfirmation required");
        }
        if (this.J != null) {
            sb.append("\nUnlocked Device Required");
        }
        if (this.K != null) {
            sb.append("\nDevice unique attestation");
        }
        if (this.L != null) {
            sb.append("\nIdentity Credential Key");
        }
        if (this.y != null) {
            sb.append("\nBrand: ");
            sb.append(this.y);
        }
        if (this.z != null) {
            sb.append("\nDevice type: ");
            sb.append(this.z);
        }
        if (this.E != null) {
            sb.append("\nProduct: ");
            sb.append(this.E);
        }
        if (this.A != null) {
            sb.append("\nSerial: ");
            sb.append(this.A);
        }
        if (this.B != null) {
            sb.append("\nIMEI: ");
            sb.append(this.B);
        }
        if (this.C != null) {
            sb.append("\nSecond IMEI:");
            sb.append(this.C);
        }
        if (this.D != null) {
            sb.append("\nMEID: ");
            sb.append(this.D);
        }
        if (this.F != null) {
            sb.append("\nManufacturer: ");
            sb.append(this.F);
        }
        if (this.G != null) {
            sb.append("\nModel: ");
            sb.append(this.G);
        }
        return sb.toString();
    }

    public final String a(o0 o0Var) throws CertificateParsingException {
        try {
            return c.f(o0Var);
        } catch (UnsupportedEncodingException e) {
            throw new CertificateParsingException("Error parsing ASN.1 value", e);
        }
    }

    public n(m4 m4Var) throws CertificateParsingException {
        for (h4 h4Var : m4Var.a()) {
            int intValue = ((o4) h4Var).a().intValue();
            if (intValue == -80706) {
                this.u = Integer.valueOf(c.e(m4Var, h4Var));
            } else if (intValue == -80705) {
                this.t = Integer.valueOf(c.e(m4Var, h4Var));
            } else if (intValue == -80703) {
                this.q = Boolean.TRUE;
            } else if (intValue == -80702) {
                c.e(m4Var, h4Var);
            } else if (intValue == -80006) {
                c.f(m4Var, h4Var);
            } else if (intValue != -80005) {
                switch (intValue) {
                    case -80720:
                        this.K = Boolean.TRUE;
                        break;
                    case -80719:
                        this.w = Integer.valueOf(c.e(m4Var, h4Var));
                        break;
                    case -80718:
                        this.v = Integer.valueOf(c.e(m4Var, h4Var));
                        break;
                    case -80717:
                        this.G = c.h(m4Var, h4Var);
                        break;
                    case -80716:
                        this.F = c.h(m4Var, h4Var);
                        break;
                    case -80715:
                        this.D = c.h(m4Var, h4Var);
                        break;
                    default:
                        switch (intValue) {
                            case -80713:
                                this.A = c.h(m4Var, h4Var);
                                break;
                            case -80712:
                                this.E = c.h(m4Var, h4Var);
                                break;
                            case -80711:
                                this.z = c.h(m4Var, h4Var);
                                break;
                            case -80710:
                                this.y = c.h(m4Var, h4Var);
                                break;
                            case -80709:
                                this.x = new i(c.b(c.c(m4Var, h4Var)));
                                break;
                            default:
                                switch (intValue) {
                                    case -80601:
                                        this.o = c.h(m4Var, h4Var);
                                        break;
                                    case -80305:
                                        break;
                                    case -80303:
                                        this.r = Boolean.TRUE;
                                        continue;
                                    case -80203:
                                        c.f(m4Var, h4Var);
                                        continue;
                                    case -80200:
                                        this.e = Long.valueOf(c.g(m4Var, h4Var));
                                        continue;
                                    case -80010:
                                        this.d = Integer.valueOf(c.e(m4Var, h4Var));
                                        continue;
                                    case -76002:
                                        this.f4347a = Integer.valueOf(o.b(c.e(m4Var, h4Var)));
                                        continue;
                                    case -75009:
                                        this.B = c.h(m4Var, h4Var);
                                        continue;
                                    case 6:
                                        this.p = c.d(m4Var, h4Var);
                                        continue;
                                    default:
                                        switch (intValue) {
                                            case -80509:
                                                this.J = Boolean.TRUE;
                                                break;
                                            case -80508:
                                                this.I = Boolean.TRUE;
                                                break;
                                            case -80507:
                                                this.H = c.a(m4Var, h4Var);
                                                break;
                                            case -80506:
                                                this.m = Boolean.TRUE;
                                                break;
                                            case -80505:
                                                this.l = Integer.valueOf(c.e(m4Var, h4Var));
                                                break;
                                            case -80504:
                                                c.e(m4Var, h4Var);
                                                break;
                                            case -80503:
                                                this.k = Boolean.TRUE;
                                                continue;
                                            default:
                                                switch (intValue) {
                                                    case -80402:
                                                        this.i = c.d(m4Var, h4Var);
                                                        break;
                                                    case -80401:
                                                        this.h = c.d(m4Var, h4Var);
                                                        break;
                                                    case -80400:
                                                        this.g = c.d(m4Var, h4Var);
                                                        break;
                                                    default:
                                                        switch (intValue) {
                                                            case -80003:
                                                                this.c = Integer.valueOf(c.e(m4Var, h4Var));
                                                                break;
                                                            case -80002:
                                                                this.b = Integer.valueOf(c.e(m4Var, h4Var));
                                                                break;
                                                            case -80001:
                                                                c.f(m4Var, h4Var);
                                                                break;
                                                            default:
                                                                throw new CertificateParsingException("Unknown EAT tag: " + h4Var);
                                                        }
                                                }
                                        }
                                }
                                this.f = Boolean.TRUE;
                                break;
                        }
                }
            } else {
                c.f(m4Var, h4Var);
            }
        }
    }
}
