package com.yfanads.android.libs.net;

import com.efs.sdk.base.Constants;
import com.igexin.push.g.s;
import com.yfanads.android.libs.net.NetCallBack;
import com.yfanads.android.libs.utils.Util;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.GZIPInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class NetCallBack<T> {
    protected boolean toggleMain = true;
    protected boolean isAES = false;

    public static abstract class NetCallBackEmpty extends NetCallBack<String> {
        public NetCallBackEmpty() {
            this(true);
        }

        public NetCallBackEmpty(boolean z) {
            this.toggleMain = z;
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        public String onParseResponse(BaseResponse baseResponse) {
            return "";
        }

        public NetCallBackEmpty(boolean z, boolean z2) {
            this(z);
        }
    }

    public static abstract class NetCallBackString extends NetCallBack<String> {
        public NetCallBackString() {
            this(true);
        }

        public NetCallBackString(boolean z) {
            this.toggleMain = z;
        }

        @Override // com.yfanads.android.libs.net.NetCallBack
        public String onParseResponse(BaseResponse baseResponse) {
            try {
                String retString = NetCallBack.getRetString(baseResponse.contentEncoding, baseResponse.inputStream);
                return (!this.isAES || retString == null) ? retString : Util.decryptAES7(retString, UrlConst.getKey());
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        public NetCallBackString(boolean z, boolean z2) {
            this(z);
            this.isAES = z2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getRetString(String str, InputStream inputStream) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = Constants.CP_GZIP.equals(str) ? new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStream))) : new BufferedReader(new InputStreamReader(inputStream, s.b));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        String sb2 = sb.toString();
                        Util.closeIO(inputStream, bufferedReader);
                        return sb2;
                    }
                    sb.append(readLine + "\n");
                }
            } catch (Exception unused) {
                Util.closeIO(inputStream, bufferedReader);
                return null;
            } catch (Throwable th) {
                bufferedReader2 = bufferedReader;
                th = th;
                Util.closeIO(inputStream, bufferedReader2);
                throw th;
            }
        } catch (Exception unused2) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final byte[] input2byte(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[100];
        while (true) {
            int read = inputStream.read(bArr, 0, 100);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$2(BaseResponse baseResponse, String str) {
        lambda$onError$0(baseResponse.code, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSuccess$1() {
        lambda$onSuccess$3(null);
    }

    public void onError(final int i, final String str) {
        if (this.toggleMain) {
            Util.MAIN_HANDLER.post(new Runnable() { // from class: ke0
                @Override // java.lang.Runnable
                public final void run() {
                    NetCallBack.this.lambda$onError$0(i, str);
                }
            });
        } else {
            lambda$onError$0(i, str);
        }
    }

    /* renamed from: onFailure, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$onError$0(int i, String str);

    public abstract T onParseResponse(BaseResponse baseResponse);

    /* renamed from: onResponse, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$onSuccess$3(T t);

    public void onSuccess() {
        if (this.toggleMain) {
            Util.MAIN_HANDLER.post(new Runnable() { // from class: ie0
                @Override // java.lang.Runnable
                public final void run() {
                    NetCallBack.this.lambda$onSuccess$1();
                }
            });
        } else {
            lambda$onSuccess$3(null);
        }
    }

    public void onError(final BaseResponse baseResponse) {
        final String retString;
        InputStream inputStream = baseResponse.inputStream;
        if (inputStream == null && (inputStream = baseResponse.errorStream) == null) {
            Exception exc = baseResponse.exception;
            retString = exc != null ? exc.getMessage() : "";
        } else {
            retString = getRetString(baseResponse.contentEncoding, inputStream);
        }
        if (this.toggleMain) {
            Util.MAIN_HANDLER.post(new Runnable() { // from class: le0
                @Override // java.lang.Runnable
                public final void run() {
                    NetCallBack.this.lambda$onError$2(baseResponse, retString);
                }
            });
        } else {
            lambda$onError$0(baseResponse.code, retString);
        }
    }

    public void onSuccess(BaseResponse baseResponse) {
        final T onParseResponse = onParseResponse(baseResponse);
        if (this.toggleMain) {
            Util.MAIN_HANDLER.post(new Runnable() { // from class: je0
                @Override // java.lang.Runnable
                public final void run() {
                    NetCallBack.this.lambda$onSuccess$3(onParseResponse);
                }
            });
        } else {
            lambda$onSuccess$3(onParseResponse);
        }
    }
}
