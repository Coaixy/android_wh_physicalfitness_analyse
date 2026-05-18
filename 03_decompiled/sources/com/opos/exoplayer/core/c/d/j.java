package com.opos.exoplayer.core.c.d;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.common.net.HttpHeaders;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.metadata.id3.ApicFrame;
import com.opos.exoplayer.core.metadata.id3.CommentFrame;
import com.opos.exoplayer.core.metadata.id3.Id3Frame;
import com.opos.exoplayer.core.metadata.id3.TextInformationFrame;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class j {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7643a = y.f("nam");
    private static final int b = y.f("trk");
    private static final int c = y.f("cmt");
    private static final int d = y.f("day");
    private static final int e = y.f("ART");
    private static final int f = y.f("too");
    private static final int g = y.f("alb");
    private static final int h = y.f("com");
    private static final int i = y.f("wrt");
    private static final int j = y.f("lyr");
    private static final int k = y.f("gen");
    private static final int l = y.f("covr");
    private static final int m = y.f("gnre");
    private static final int n = y.f("grp");
    private static final int o = y.f("disk");
    private static final int p = y.f("trkn");
    private static final int q = y.f("tmpo");
    private static final int r = y.f("cpil");
    private static final int s = y.f("aART");
    private static final int t = y.f("sonm");
    private static final int u = y.f("soal");
    private static final int v = y.f("soar");
    private static final int w = y.f("soaa");
    private static final int x = y.f("soco");
    private static final int y = y.f("rtng");
    private static final int z = y.f("pgap");
    private static final int A = y.f("sosn");
    private static final int B = y.f("tvsh");
    private static final int C = y.f(InternalFrame.ID);
    private static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    public static Metadata.Entry a(p pVar) {
        int d2 = pVar.d() + pVar.o();
        int o2 = pVar.o();
        int i2 = (o2 >> 24) & 255;
        try {
            if (i2 == 169 || i2 == 65533) {
                int i3 = 16777215 & o2;
                if (i3 == c) {
                    return a(o2, pVar);
                }
                if (i3 != f7643a && i3 != b) {
                    if (i3 != h && i3 != i) {
                        if (i3 == d) {
                            return a(o2, "TDRC", pVar);
                        }
                        if (i3 == e) {
                            return a(o2, "TPE1", pVar);
                        }
                        if (i3 == f) {
                            return a(o2, "TSSE", pVar);
                        }
                        if (i3 == g) {
                            return a(o2, "TALB", pVar);
                        }
                        if (i3 == j) {
                            return a(o2, "USLT", pVar);
                        }
                        if (i3 == k) {
                            return a(o2, "TCON", pVar);
                        }
                        if (i3 == n) {
                            return a(o2, "TIT1", pVar);
                        }
                    }
                    return a(o2, "TCOM", pVar);
                }
                return a(o2, "TIT2", pVar);
            }
            if (o2 == m) {
                return b(pVar);
            }
            if (o2 == o) {
                return b(o2, "TPOS", pVar);
            }
            if (o2 == p) {
                return b(o2, "TRCK", pVar);
            }
            if (o2 == q) {
                return a(o2, "TBPM", pVar, true, false);
            }
            if (o2 == r) {
                return a(o2, "TCMP", pVar, true, true);
            }
            if (o2 == l) {
                return c(pVar);
            }
            if (o2 == s) {
                return a(o2, "TPE2", pVar);
            }
            if (o2 == t) {
                return a(o2, "TSOT", pVar);
            }
            if (o2 == u) {
                return a(o2, "TSO2", pVar);
            }
            if (o2 == v) {
                return a(o2, "TSOA", pVar);
            }
            if (o2 == w) {
                return a(o2, "TSOP", pVar);
            }
            if (o2 == x) {
                return a(o2, "TSOC", pVar);
            }
            if (o2 == y) {
                return a(o2, "ITUNESADVISORY", pVar, false, false);
            }
            if (o2 == z) {
                return a(o2, "ITUNESGAPLESS", pVar, false, true);
            }
            if (o2 == A) {
                return a(o2, "TVSHOWSORT", pVar);
            }
            if (o2 == B) {
                return a(o2, "TVSHOW", pVar);
            }
            if (o2 == C) {
                return a(pVar, d2);
            }
            com.opos.cmn.an.f.a.b("MetadataUtil", "Skipped unknown metadata entry: " + g.c(o2));
            pVar.c(d2);
            return null;
        } finally {
            pVar.c(d2);
        }
    }

    private static TextInformationFrame b(int i2, String str, p pVar) {
        int o2 = pVar.o();
        if (pVar.o() == g.aE && o2 >= 22) {
            pVar.d(10);
            int h2 = pVar.h();
            if (h2 > 0) {
                String str2 = "" + h2;
                int h3 = pVar.h();
                if (h3 > 0) {
                    str2 = str2 + "/" + h3;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", "Failed to parse index/count attribute: " + g.c(i2));
        return null;
    }

    private static ApicFrame c(p pVar) {
        String str;
        int o2 = pVar.o();
        if (pVar.o() == g.aE) {
            int b2 = g.b(pVar.o());
            String str2 = b2 == 13 ? "image/jpeg" : b2 == 14 ? "image/png" : null;
            if (str2 != null) {
                pVar.d(4);
                int i2 = o2 - 16;
                byte[] bArr = new byte[i2];
                pVar.a(bArr, 0, i2);
                return new ApicFrame(str2, null, 3, bArr);
            }
            str = "Unrecognized cover art flags: " + b2;
        } else {
            str = "Failed to parse cover art attribute";
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", str);
        return null;
    }

    private static int d(p pVar) {
        pVar.d(4);
        if (pVar.o() == g.aE) {
            pVar.d(8);
            return pVar.g();
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    private static CommentFrame a(int i2, p pVar) {
        int o2 = pVar.o();
        if (pVar.o() == g.aE) {
            pVar.d(8);
            String f2 = pVar.f(o2 - 16);
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, f2, f2);
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", "Failed to parse comment attribute: " + g.c(i2));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.opos.exoplayer.core.metadata.id3.TextInformationFrame b(com.opos.exoplayer.core.i.p r3) {
        /*
            int r3 = d(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.opos.exoplayer.core.c.d.j.D
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.opos.exoplayer.core.metadata.id3.TextInformationFrame r1 = new com.opos.exoplayer.core.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            com.opos.cmn.an.f.a.c(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.d.j.b(com.opos.exoplayer.core.i.p):com.opos.exoplayer.core.metadata.id3.TextInformationFrame");
    }

    private static Id3Frame a(int i2, String str, p pVar, boolean z2, boolean z3) {
        int d2 = d(pVar);
        if (z3) {
            d2 = Math.min(1, d2);
        }
        if (d2 >= 0) {
            return z2 ? new TextInformationFrame(str, null, Integer.toString(d2)) : new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(d2));
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", "Failed to parse uint8 attribute: " + g.c(i2));
        return null;
    }

    private static Id3Frame a(p pVar, int i2) {
        String str = null;
        String str2 = null;
        int i3 = -1;
        int i4 = -1;
        while (pVar.d() < i2) {
            int d2 = pVar.d();
            int o2 = pVar.o();
            int o3 = pVar.o();
            pVar.d(4);
            if (o3 == g.aC) {
                str = pVar.f(o2 - 12);
            } else if (o3 == g.aD) {
                str2 = pVar.f(o2 - 12);
            } else {
                if (o3 == g.aE) {
                    i3 = d2;
                    i4 = o2;
                }
                pVar.d(o2 - 12);
            }
        }
        if (!"com.apple.iTunes".equals(str) || !"iTunSMPB".equals(str2) || i3 == -1) {
            return null;
        }
        pVar.c(i3);
        pVar.d(16);
        return new CommentFrame(C.LANGUAGE_UNDETERMINED, str2, pVar.f(i4 - 16));
    }

    private static TextInformationFrame a(int i2, String str, p pVar) {
        int o2 = pVar.o();
        if (pVar.o() == g.aE) {
            pVar.d(8);
            return new TextInformationFrame(str, null, pVar.f(o2 - 16));
        }
        com.opos.cmn.an.f.a.c("MetadataUtil", "Failed to parse text attribute: " + g.c(i2));
        return null;
    }
}
