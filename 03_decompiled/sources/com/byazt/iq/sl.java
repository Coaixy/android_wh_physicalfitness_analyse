package com.byazt.iq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class sl {
    public static final Logger st = Logger.getLogger(sl.class.getName());

    private sl() {
    }

    public static f ix(File file) throws FileNotFoundException {
        if (file != null) {
            return st(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static f l(File file) throws FileNotFoundException {
        if (file != null) {
            return st(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static eb st(q qVar) {
        return new ax(qVar);
    }

    public static k st(f fVar) {
        return new t(fVar);
    }

    public static q ix(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getInputStream() != null) {
                st l = l(socket);
                return l.st(st(socket.getInputStream(), l));
            }
            throw new IOException("socket's input stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    private static st l(final Socket socket) {
        return new st() { // from class: com.byazt.iq.sl.4
            @Override // com.byazt.iq.st
            public IOException ix(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // com.byazt.iq.st
            public void m_() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (!sl.st(e)) {
                        throw e;
                    }
                    sl.st.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                } catch (Exception e2) {
                    sl.st.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    public static f st(OutputStream outputStream) {
        return st(outputStream, new g());
    }

    private static f st(final OutputStream outputStream, final g gVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (gVar != null) {
            return new f() { // from class: com.byazt.iq.sl.1
                @Override // com.byazt.iq.f
                public void a_(l lVar, long j) throws IOException {
                    try {
                        jf.st(lVar.ix, 0L, j);
                        while (j > 0) {
                            g.this.mi();
                            ek ekVar = lVar.st;
                            int min = (int) Math.min(j, ekVar.l - ekVar.ix);
                            outputStream.write(ekVar.st, ekVar.ix, min);
                            int i = ekVar.ix + min;
                            ekVar.ix = i;
                            long j2 = min;
                            j -= j2;
                            lVar.ix -= j2;
                            if (i == ekVar.l) {
                                lVar.st = ekVar.ix();
                                e.st(ekVar);
                            }
                        }
                    } catch (IOException | Exception unused) {
                    }
                }

                @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // com.byazt.iq.f, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                @Override // com.byazt.iq.f
                public g st() {
                    return g.this;
                }

                public String toString() {
                    return "sink(" + outputStream + ")";
                }
            };
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static f st(Socket socket) throws IOException {
        if (socket != null) {
            if (socket.getOutputStream() != null) {
                st l = l(socket);
                return l.st(st(socket.getOutputStream(), l));
            }
            throw new IOException("socket's output stream == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    public static q st(InputStream inputStream) {
        return st(inputStream, new g());
    }

    private static q st(final InputStream inputStream, final g gVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (gVar != null) {
            return new q() { // from class: com.byazt.iq.sl.2
                @Override // com.byazt.iq.q, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                @Override // com.byazt.iq.q
                public long st(l lVar, long j) throws IOException {
                    if (j < 0) {
                        throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
                    }
                    if (j == 0) {
                        return 0L;
                    }
                    try {
                        g.this.mi();
                        ek eb = lVar.eb(1);
                        int read = inputStream.read(eb.st, eb.l, (int) Math.min(j, 8192 - eb.l));
                        if (read == -1) {
                            return -1L;
                        }
                        eb.l += read;
                        long j2 = read;
                        lVar.ix += j2;
                        return j2;
                    } catch (AssertionError e) {
                        if (sl.st(e)) {
                            throw new IOException(e);
                        }
                        throw e;
                    } catch (Throwable th) {
                        throw new IOException(th.getMessage());
                    }
                }

                public String toString() {
                    return "source(" + inputStream + ")";
                }

                @Override // com.byazt.iq.q
                public g st() {
                    return g.this;
                }
            };
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static q st(File file) throws FileNotFoundException {
        if (file != null) {
            return st(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static f st() {
        return new f() { // from class: com.byazt.iq.sl.3
            @Override // com.byazt.iq.f
            public void a_(l lVar, long j) throws IOException {
                lVar.dm(j);
            }

            @Override // com.byazt.iq.f, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // com.byazt.iq.f, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // com.byazt.iq.f
            public g st() {
                return g.l;
            }
        };
    }

    public static boolean st(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
