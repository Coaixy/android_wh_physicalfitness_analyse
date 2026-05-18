package com.geetest.gtc4;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.life.humanaction.staisport.Constants;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.cert.CertificateParsingException;
import java.text.DateFormat;
import java.util.Date;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a1 {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final Boolean H;
    public final Boolean I;
    public final Boolean J;
    public final Boolean K;
    public final Boolean L;

    /* renamed from: a, reason: collision with root package name */
    public final Integer f4426a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Long e;
    public final Boolean f;
    public final Date g;
    public final Date h;
    public final Date i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Boolean m;
    public final Boolean n;
    public final String o;
    public final Date p;
    public final Boolean q;
    public final Boolean r;
    public final r6 s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final v0 x;
    public final String y;
    public final String z;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(1, "NONE");
        hashMap.put(2, "OAEP");
        hashMap.put(3, "PSS");
        hashMap.put(4, "PKCS1 ENCRYPT");
        hashMap.put(5, "PKCS1 SIGN");
        hashMap.put(64, "PKCS7");
        HashMap hashMap2 = new HashMap();
        hashMap2.put(0, "NONE");
        hashMap2.put(1, "MD5");
        hashMap2.put(2, "SHA1");
        hashMap2.put(3, "SHA224");
        hashMap2.put(4, "SHA256");
        hashMap2.put(5, "SHA384");
        hashMap2.put(6, "SHA512");
        HashMap hashMap3 = new HashMap();
        hashMap3.put(1, "DECRYPT");
        hashMap3.put(0, "ENCRYPT");
        hashMap3.put(2, "SIGN");
        hashMap3.put(3, "VERIFY");
        hashMap3.put(5, "WRAP");
    }

    public a1(f fVar) {
        f fVar2;
        int i;
        f fVar3;
        if (!(fVar instanceof z)) {
            throw new CertificateParsingException("Expected sequence for authorization list, found ".concat(fVar.getClass().getName()));
        }
        z zVar = (z) fVar;
        int k = zVar.k();
        if (k == 0) {
            i = 0;
            fVar2 = null;
        } else {
            try {
                fVar2 = zVar.f4548a[0];
                if (fVar2 instanceof z) {
                    z zVar2 = (z) fVar2;
                    i = 1;
                    fVar2 = new y(zVar2, zVar2.k());
                } else {
                    if (fVar2 instanceof b0) {
                        b0 b0Var = (b0) fVar2;
                        int length = b0Var.f4431a.length;
                        fVar2 = new a0(b0Var);
                    }
                    i = 1;
                }
            } catch (IOException e) {
                throw new CertificateParsingException("Failed to parse ASN1 sequence", e);
            }
        }
        if (fVar2 != null && !(fVar2 instanceof d0)) {
            throw new CertificateParsingException("Expected tagged object, found ".concat(fVar2.getClass().getName()));
        }
        d0 d0Var = (d0) fVar2;
        while (d0Var != null) {
            int i2 = d0Var.c;
            f fVar4 = d0Var.d;
            w d = fVar4 instanceof w ? (w) fVar4 : fVar4.d();
            d.getClass();
            if (i2 == 1) {
                q0.a(d);
            } else if (i2 == 2) {
                this.b = Integer.valueOf(q0.b(d));
            } else if (i2 == 3) {
                this.c = Integer.valueOf(q0.b(d));
            } else if (i2 == 5) {
                q0.a(d);
            } else if (i2 == 6) {
                q0.a(d);
            } else if (i2 == 600) {
                this.n = Boolean.TRUE;
            } else if (i2 == 601) {
                this.o = new String(q0.a((f) d));
            } else if (i2 == 10) {
                this.d = Integer.valueOf(q0.b(d));
            } else if (i2 == 200) {
                this.e = q0.c(d);
            } else if (i2 == 203) {
                q0.a(d);
            } else if (i2 == 303) {
                this.r = Boolean.TRUE;
            } else if (i2 == 305) {
                this.f = Boolean.TRUE;
            } else if (i2 == 405) {
                this.j = Integer.valueOf(q0.b(d));
            } else if (i2 != 723) {
                switch (i2) {
                    case 400:
                        this.g = new Date(q0.c(d).longValue());
                        break;
                    case 401:
                        this.h = new Date(q0.c(d).longValue());
                        break;
                    case 402:
                        this.i = new Date(q0.c(d).longValue());
                        break;
                    default:
                        switch (i2) {
                            case 503:
                                this.k = Boolean.TRUE;
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED /* 504 */:
                                q0.b(d);
                                break;
                            case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS /* 505 */:
                                this.l = Integer.valueOf(q0.b(d));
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
                                switch (i2) {
                                    case 701:
                                        this.p = new Date(q0.c(d).longValue());
                                        break;
                                    case 702:
                                        q0.b(d);
                                        break;
                                    case 703:
                                        this.q = Boolean.TRUE;
                                        break;
                                    case 704:
                                        this.s = new r6(d);
                                        break;
                                    case 705:
                                        this.t = Integer.valueOf(q0.b(d));
                                        break;
                                    case 706:
                                        this.u = Integer.valueOf(q0.b(d));
                                        break;
                                    default:
                                        switch (i2) {
                                            case 709:
                                                this.x = new v0(q0.a(q0.a((f) d)));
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
                                                this.v = Integer.valueOf(q0.b(d));
                                                break;
                                            case AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD /* 719 */:
                                                this.w = Integer.valueOf(q0.b(d));
                                                break;
                                            case Constants.previewHeight /* 720 */:
                                                this.K = Boolean.TRUE;
                                                break;
                                            case 721:
                                                this.L = Boolean.TRUE;
                                                break;
                                            default:
                                                throw new CertificateParsingException("Unknown tag " + i2 + " found");
                                        }
                                }
                        }
                }
            } else {
                this.C = a(d);
            }
            if (k == i) {
                fVar3 = null;
            } else {
                try {
                    int i3 = i + 1;
                    fVar3 = zVar.f4548a[i];
                    if (fVar3 instanceof z) {
                        z zVar3 = (z) fVar3;
                        i = i3;
                        fVar3 = new y(zVar3, zVar3.k());
                    } else {
                        if (fVar3 instanceof b0) {
                            b0 b0Var2 = (b0) fVar3;
                            int length2 = b0Var2.f4431a.length;
                            fVar3 = new a0(b0Var2);
                        }
                        i = i3;
                    }
                } catch (IOException e2) {
                    throw new CertificateParsingException("Failed to parse ASN1 sequence", e2);
                }
            }
            if (fVar3 != null && !(fVar3 instanceof d0)) {
                throw new CertificateParsingException("Expected tagged object, found ".concat(fVar3.getClass().getName()));
            }
            d0Var = (d0) fVar3;
        }
    }

    public static String a(w wVar) {
        try {
            return q0.d(wVar);
        } catch (UnsupportedEncodingException e) {
            throw new CertificateParsingException("Error parsing ASN.1 value", e);
        }
    }

    public final String toString() {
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

    public a1(q5 q5Var) {
        for (f3 f3Var : q5Var.e) {
            int intValue = ((d6) f3Var).c.intValue();
            if (intValue == -80706) {
                this.u = Integer.valueOf(r1.d(q5Var, f3Var));
            } else if (intValue == -80705) {
                this.t = Integer.valueOf(r1.d(q5Var, f3Var));
            } else if (intValue == -80703) {
                this.q = Boolean.TRUE;
            } else if (intValue == -80702) {
                r1.d(q5Var, f3Var);
            } else if (intValue == -80006) {
                r1.e(q5Var, f3Var);
            } else if (intValue != -80005) {
                switch (intValue) {
                    case -80720:
                        this.K = Boolean.TRUE;
                        break;
                    case -80719:
                        this.w = Integer.valueOf(r1.d(q5Var, f3Var));
                        break;
                    case -80718:
                        this.v = Integer.valueOf(r1.d(q5Var, f3Var));
                        break;
                    case -80717:
                        this.G = r1.f(q5Var, f3Var);
                        break;
                    case -80716:
                        this.F = r1.f(q5Var, f3Var);
                        break;
                    case -80715:
                        this.D = r1.f(q5Var, f3Var);
                        break;
                    default:
                        switch (intValue) {
                            case -80713:
                                this.A = r1.f(q5Var, f3Var);
                                break;
                            case -80712:
                                this.E = r1.f(q5Var, f3Var);
                                break;
                            case -80711:
                                this.z = r1.f(q5Var, f3Var);
                                break;
                            case -80710:
                                this.y = r1.f(q5Var, f3Var);
                                break;
                            case -80709:
                                this.x = new v0(q0.a(r1.b(q5Var, f3Var)));
                                break;
                            default:
                                switch (intValue) {
                                    case -80601:
                                        this.o = r1.f(q5Var, f3Var);
                                        break;
                                    case -80305:
                                        break;
                                    case -80303:
                                        this.r = Boolean.TRUE;
                                        continue;
                                    case -80203:
                                        r1.e(q5Var, f3Var);
                                        continue;
                                    case -80200:
                                        this.e = Long.valueOf(((d6) ((f3) q5Var.d.get(f3Var))).c.longValue());
                                        continue;
                                    case -80010:
                                        this.d = Integer.valueOf(r1.d(q5Var, f3Var));
                                        continue;
                                    case -76002:
                                        int d = r1.d(q5Var, f3Var);
                                        int i = 1;
                                        if (d == 1) {
                                            i = 0;
                                        } else if (d != 3) {
                                            if (d != 4) {
                                                throw new RuntimeException("Invalid EAT security level: " + d);
                                            }
                                            i = 2;
                                        }
                                        this.f4426a = Integer.valueOf(i);
                                        continue;
                                    case -75009:
                                        this.B = r1.f(q5Var, f3Var);
                                        continue;
                                    case 6:
                                        this.p = r1.c(q5Var, f3Var);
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
                                                this.H = r1.a(q5Var, f3Var);
                                                break;
                                            case -80506:
                                                this.m = Boolean.TRUE;
                                                break;
                                            case -80505:
                                                this.l = Integer.valueOf(r1.d(q5Var, f3Var));
                                                break;
                                            case -80504:
                                                r1.d(q5Var, f3Var);
                                                break;
                                            case -80503:
                                                this.k = Boolean.TRUE;
                                                continue;
                                            default:
                                                switch (intValue) {
                                                    case -80402:
                                                        this.i = r1.c(q5Var, f3Var);
                                                        break;
                                                    case -80401:
                                                        this.h = r1.c(q5Var, f3Var);
                                                        break;
                                                    case -80400:
                                                        this.g = r1.c(q5Var, f3Var);
                                                        break;
                                                    default:
                                                        switch (intValue) {
                                                            case -80003:
                                                                this.c = Integer.valueOf(r1.d(q5Var, f3Var));
                                                                break;
                                                            case -80002:
                                                                this.b = Integer.valueOf(r1.d(q5Var, f3Var));
                                                                break;
                                                            case -80001:
                                                                r1.e(q5Var, f3Var);
                                                                break;
                                                            default:
                                                                throw new CertificateParsingException("Unknown EAT tag: " + f3Var);
                                                        }
                                                }
                                        }
                                }
                                this.f = Boolean.TRUE;
                                break;
                        }
                }
            } else {
                r1.e(q5Var, f3Var);
            }
        }
    }
}
