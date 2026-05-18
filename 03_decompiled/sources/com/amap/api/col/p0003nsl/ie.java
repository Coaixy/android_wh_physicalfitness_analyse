package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ie {
    private static String g;
    b b;
    Context c;
    private float h;
    private int f = 1;
    private c i = null;

    /* renamed from: a, reason: collision with root package name */
    StringBuffer f2751a = new StringBuffer();
    Handler d = new Handler() { // from class: com.amap.api.col.3nsl.ie.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            b bVar = ie.this.b;
            if (bVar != null) {
                bVar.a((String) message.obj);
            }
        }
    };
    boolean e = false;

    public interface b {
        void a(String str);
    }

    public class c {

        /* renamed from: a, reason: collision with root package name */
        float f2754a;
        String b;
        int c;
        String d;

        public c(int i, String str, String str2, float f) {
            this.d = str;
            this.b = str2;
            this.f2754a = f;
            this.c = i;
        }

        public final String a() {
            return this.b;
        }

        public final String toString() {
            if (this.c != 20 && TextUtils.equals(this.b, ie.g)) {
                return this.c + ":\n";
            }
            return this.c + ":time=" + this.f2754a + "    ip='" + this.b + "\n";
        }

        public final void a(String str) {
            this.d = str;
        }
    }

    public ie(Context context, b bVar) {
        this.b = null;
        this.c = context;
        this.b = bVar;
    }

    public static /* synthetic */ int d(ie ieVar) {
        int i = ieVar.f;
        ieVar.f = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(String str) {
        if (!str.contains(HttpHeaders.FROM)) {
            return str.substring(str.indexOf("(") + 1, str.indexOf(")"));
        }
        String substring = str.substring(str.indexOf(HttpHeaders.FROM) + 5);
        if (substring.contains("(")) {
            return substring.substring(substring.indexOf("(") + 1, substring.indexOf(")"));
        }
        String substring2 = substring.substring(0, substring.indexOf("\n"));
        return substring2.substring(0, substring2.contains(":") ? substring2.indexOf(":") : substring2.indexOf(PPSLabelView.Code));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(String str) {
        if (!str.contains("PING")) {
            return "";
        }
        return str.substring(str.indexOf("(") + 1, str.indexOf(")"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String h(String str) {
        if (!str.contains("time=")) {
            return "";
        }
        String substring = str.substring(str.indexOf("time=") + 5);
        return substring.substring(0, substring.indexOf(PPSLabelView.Code));
    }

    public final void a(String str) {
        new a(30, str).execute(new Void[0]);
    }

    public final void a() {
        this.e = true;
    }

    public class a extends AsyncTask<Void, Void, String> {
        private int b;
        private String c;

        public a(int i, String str) {
            this.b = i;
            this.c = str;
        }

        private String a() {
            String str;
            c cVar;
            try {
                str = a(this.c);
            } catch (IOException e) {
                e.printStackTrace();
                str = "";
            }
            if (!str.contains("100%") || str.contains("exceed")) {
                ie ieVar = ie.this;
                cVar = ieVar.new c(ieVar.f, "", ie.f(str), ie.this.f == this.b ? Float.parseFloat(ie.h(str)) : ie.this.h);
            } else {
                ie ieVar2 = ie.this;
                cVar = ieVar2.new c(ieVar2.f, "", ie.f(str), ie.this.h);
            }
            try {
                cVar.a(InetAddress.getByName(cVar.a()).getHostName());
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
            }
            ie.this.i = cVar;
            Message obtain = Message.obtain();
            obtain.obj = cVar.toString();
            ie.this.d.sendMessage(obtain);
            ie.this.f2751a.append(cVar.toString());
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            if (ie.this.e || TextUtils.isEmpty(str)) {
                return;
            }
            if (ie.this.i == null || !ie.this.i.a().equals(ie.g)) {
                if (ie.this.f < 20) {
                    ie.d(ie.this);
                    ie.this.new a(this.b, this.c).execute(new Void[0]);
                } else {
                    Message obtain = Message.obtain();
                    obtain.obj = "结束";
                    ie.this.d.sendMessage(obtain);
                }
            } else if (ie.this.f < 20) {
                ie.d(ie.this);
                ie.this.new a(this.b, this.c).execute(new Void[0]);
            } else {
                Message obtain2 = Message.obtain();
                obtain2.obj = "结束";
                ie.this.d.sendMessage(obtain2);
            }
            super.onPostExecute(str);
        }

        @Override // android.os.AsyncTask
        public final /* synthetic */ String doInBackground(Void[] voidArr) {
            return a();
        }

        private String a(String str) throws IOException {
            String format = String.format("ping -c 1 -t %d ", Integer.valueOf(ie.this.f));
            long nanoTime = System.nanoTime();
            Process exec = Runtime.getRuntime().exec(format + str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
            String str2 = "";
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                str2 = str2 + readLine + "\n";
                if (readLine.contains(HttpHeaders.FROM) || readLine.contains("from")) {
                    ie.this.h = (System.nanoTime() - nanoTime) / 1000000.0f;
                }
            }
            exec.destroy();
            if (!str2.equals("")) {
                if (ie.this.f == 1) {
                    String unused = ie.g = ie.g(str2);
                }
                return str2;
            }
            throw new IllegalArgumentException();
        }
    }
}
