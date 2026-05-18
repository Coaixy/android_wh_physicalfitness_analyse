package com.kwad.framework.filedownloader.message;

import com.kwad.framework.filedownloader.download.d;
import com.kwad.framework.filedownloader.message.MessageSnapshot;
import com.kwad.framework.filedownloader.message.a;
import com.kwad.framework.filedownloader.message.d;
import com.kwad.framework.filedownloader.message.h;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {
    public static MessageSnapshot a(int i, File file, boolean z) {
        long length = file.length();
        return length > 2147483647L ? z ? new d.a(i, true, length) : new d.b(i, true, length) : z ? new h.a(i, true, (int) length) : new h.b(i, true, (int) length);
    }

    public static MessageSnapshot e(com.kwad.framework.filedownloader.a aVar) {
        return aVar.AM() ? new d.e(aVar.getId(), aVar.AD(), aVar.AF()) : new h.e(aVar.getId(), aVar.getSmallFileSoFarBytes(), aVar.getSmallFileTotalBytes());
    }

    public static MessageSnapshot t(MessageSnapshot messageSnapshot) {
        if (messageSnapshot.AG() == -3) {
            return new a.C0765a(messageSnapshot);
        }
        throw new IllegalStateException(com.kwad.framework.filedownloader.f.f.c("take block completed snapshot, must has already be completed. %d %d", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.AG())));
    }

    public static MessageSnapshot a(int i, long j, long j2, boolean z) {
        if (j2 > 2147483647L) {
            if (z) {
                return new d.i(i, j, j2);
            }
            return new d.j(i, j, j2);
        }
        if (z) {
            return new h.i(i, (int) j, (int) j2);
        }
        return new h.j(i, (int) j, (int) j2);
    }

    public static MessageSnapshot a(int i, long j, Throwable th) {
        if (j > 2147483647L) {
            return new d.C0766d(i, j, th);
        }
        return new h.d(i, (int) j, th);
    }

    public static MessageSnapshot a(byte b, com.kwad.framework.filedownloader.d.c cVar, d.a aVar) {
        MessageSnapshot bVar;
        IllegalStateException illegalStateException;
        int id = cVar.getId();
        if (b == -4) {
            throw new IllegalStateException(com.kwad.framework.filedownloader.f.f.c("please use #catchWarn instead %d", Integer.valueOf(id)));
        }
        if (b != -3) {
            if (b != -1) {
                if (b == 1) {
                    if (cVar.AM()) {
                        return new d.f(id, cVar.CW(), cVar.getTotal());
                    }
                    return new h.f(id, (int) cVar.CW(), (int) cVar.getTotal());
                }
                if (b == 2) {
                    String filename = cVar.AA() ? cVar.getFilename() : null;
                    if (cVar.AM()) {
                        return new d.c(id, aVar.CB(), cVar.getTotal(), cVar.CX(), filename);
                    }
                    return new h.c(id, aVar.CB(), (int) cVar.getTotal(), cVar.CX(), filename);
                }
                if (b == 3) {
                    if (cVar.AM()) {
                        return new d.g(id, cVar.CW());
                    }
                    return new h.g(id, (int) cVar.CW());
                }
                if (b != 5) {
                    if (b != 6) {
                        String c = com.kwad.framework.filedownloader.f.f.c("it can't takes a snapshot for the task(%s) when its status is %d,", cVar, Byte.valueOf(b));
                        com.kwad.framework.filedownloader.f.d.d(f.class, "it can't takes a snapshot for the task(%s) when its status is %d,", cVar, Byte.valueOf(b));
                        if (aVar.getException() != null) {
                            illegalStateException = new IllegalStateException(c, aVar.getException());
                        } else {
                            illegalStateException = new IllegalStateException(c);
                        }
                        if (cVar.AM()) {
                            return new d.C0766d(id, cVar.CW(), illegalStateException);
                        }
                        return new h.d(id, (int) cVar.CW(), illegalStateException);
                    }
                    return new MessageSnapshot.b(id);
                }
                if (cVar.AM()) {
                    bVar = new d.h(id, cVar.CW(), aVar.getException(), aVar.AK());
                } else {
                    bVar = new h.C0767h(id, (int) cVar.CW(), aVar.getException(), aVar.AK());
                }
            } else if (cVar.AM()) {
                bVar = new d.C0766d(id, cVar.CW(), aVar.getException());
            } else {
                bVar = new h.d(id, (int) cVar.CW(), aVar.getException());
            }
        } else if (cVar.AM()) {
            bVar = new d.b(id, false, cVar.getTotal());
        } else {
            bVar = new h.b(id, false, (int) cVar.getTotal());
        }
        return bVar;
    }
}
