package cn.fly.commons;

import android.os.Process;
import cn.fly.tools.FlyLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.Socket;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class s {
    public static boolean a() {
        return b() || c() || d();
    }

    public static boolean b() {
        File file;
        File[] listFiles;
        String[] strArr = {m.a("028nZfe5fkfniHfm!efink)fhHlnIghflfkfe6fDjmhkThNflff=h)fl"), m.a("031nJfe(fkfniIfm,efinkUfh,lnIflIh7fnghflfkfeKfKfnhk*h0flffBh3fl"), m.a("030n_feYfkfni_fmNefinkKfh%ln)ghflfkfe3fTjm4f$gl,hgk[fnhkfm"), m.a("034nPfeKfkfniKfm'efink(fhYlni=fkhhghflfkfeCfNjmgl!fFfegl5hkCfnhkfm")};
        for (int i = 0; i < 4; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        try {
            file = new File(m.a("015nUfeEfkfni3fm'efinkIfhWl"));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (!file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return false;
        }
        for (File file2 : listFiles) {
            if (file2.getName().startsWith(m.a("012QghflfkfeDf1jmgl1fWfegl$hk"))) {
                return true;
            }
        }
        return false;
    }

    public static boolean c() {
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File(m.a("006nl!flfmYen") + Process.myPid() + m.a("005n=fh<flFhk"));
            if (!file.exists() || file.length() <= 0) {
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(file);
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    do {
                        try {
                            readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                bufferedReader2 = bufferedReader;
                            }
                        } catch (Exception unused) {
                            bufferedReader2 = bufferedReader;
                            C1257r.a(bufferedReader2, fileInputStream);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            C1257r.a(bufferedReader, fileInputStream);
                            throw th;
                        }
                    } while (!readLine.contains(m.a("005*ghflfkfeFf")));
                    C1257r.a(bufferedReader, fileInputStream);
                    return true;
                } catch (Exception unused2) {
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            }
            C1257r.a(bufferedReader2, fileInputStream);
            return false;
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            fileInputStream = null;
        }
    }

    public static boolean d() {
        Socket socket;
        Socket socket2 = null;
        try {
            socket = new Socket(m.a("009iQfmQefijIfmhkMk"), new int[]{27042, 27043}[0]);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean isConnected = socket.isConnected();
            try {
                socket.close();
            } catch (Exception unused2) {
            }
            return isConnected;
        } catch (Exception unused3) {
            socket2 = socket;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Exception unused4) {
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            socket2 = socket;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }
}
