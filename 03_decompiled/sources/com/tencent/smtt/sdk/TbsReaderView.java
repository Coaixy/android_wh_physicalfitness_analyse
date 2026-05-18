package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.Apn;
import com.umeng.socialize.common.SocializeConstants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TbsReaderView extends FrameLayout {
    public static final String IS_BAR_ANIMATING = "is_bar_animating";
    public static final String IS_BAR_SHOWING = "is_bar_show";
    public static final String IS_INTO_DOWNLOADING = "into_downloading";
    public static final String KEY_FILE_PATH = "filePath";
    public static final String KEY_TEMP_PATH = "tempPath";
    public static final int READER_CHANNEL_DOC_ID = 10965;
    public static final int READER_CHANNEL_PDF_ID = 10834;
    public static final int READER_CHANNEL_PPT_ID = 10833;
    public static final int READER_CHANNEL_TXT_ID = 10835;
    public static final String READER_STATISTICS_COUNT_CANCEL_LOADED_BTN = "AHNG802";
    public static final String READER_STATISTICS_COUNT_CLICK_LOADED_BTN = "AHNG801";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_BROWSER = "AHNG829";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_DIALOG = "AHNG827";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD = "AHNG828";
    public static final String READER_STATISTICS_COUNT_DOC_SEARCH_BTN = "AHNG826";
    public static final String READER_STATISTICS_COUNT_PDF_FOLDER_BTN = "AHNG810";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_BROWSER = "AHNG813";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_DIALOG = "AHNG811";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD = "AHNG812";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_BROWSER = "AHNG809";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_DIALOG = "AHNG807";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD = "AHNG808";
    public static final String READER_STATISTICS_COUNT_PPT_PLAY_BTN = "AHNG806";
    public static final String READER_STATISTICS_COUNT_RETRY_BTN = "AHNG803";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_BROWSER = "AHNG817";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_DIALOG = "AHNG815";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD = "AHNG816";
    public static final String READER_STATISTICS_COUNT_TXT_NOVEL_BTN = "AHNG814";
    public static final String TAG = "TbsReaderView";
    static boolean f = false;
    public static String gReaderPackName = "";
    public static String gReaderPackVersion = "";

    /* renamed from: a, reason: collision with root package name */
    Context f10153a;
    ReaderWizard b;
    Object c;
    ReaderCallback d;
    ReaderCallback e;

    public interface ReaderCallback {
        public static final int COPY_SELECT_TEXT = 5003;
        public static final int GET_BAR_ANIMATING = 5000;
        public static final int GET_BAR_ISSHOWING = 5024;
        public static final int HIDDEN_BAR = 5001;
        public static final int INSTALL_QB = 5011;
        public static final int NOTIFY_CANDISPLAY = 12;
        public static final int NOTIFY_ERRORCODE = 19;
        public static final int READER_OPEN_QQ_FILE_LIST = 5031;
        public static final int READER_PDF_LIST = 5008;
        public static final int READER_PLUGIN_ACTIVITY_PAUSE = 5032;
        public static final int READER_PLUGIN_CANLOAD = 5013;
        public static final int READER_PLUGIN_COMMAND_FIXSCREEN = 5015;
        public static final int READER_PLUGIN_COMMAND_PDF_LIST = 5036;
        public static final int READER_PLUGIN_COMMAND_PPT_PLAYER = 5035;
        public static final int READER_PLUGIN_COMMAND_ROTATESCREEN = 5018;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND = 5038;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_CLEAR = 5041;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_NEXT = 5039;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_PREV = 5040;
        public static final int READER_PLUGIN_DOWNLOADING = 5014;
        public static final int READER_PLUGIN_RES_DOC_GUIDE = 5029;
        public static final int READER_PLUGIN_RES_FIXSCREEN_NORMAL = 5016;
        public static final int READER_PLUGIN_RES_FIXSCREEN_PRESS = 5017;
        public static final int READER_PLUGIN_RES_PDF_GUIDE = 5023;
        public static final int READER_PLUGIN_RES_PPT_GUIDE = 5021;
        public static final int READER_PLUGIN_RES_ROTATESCREEN_NORMAL = 5019;
        public static final int READER_PLUGIN_RES_ROTATESCREEN_PRESS = 5020;
        public static final int READER_PLUGIN_RES_TXT_GUIDE = 5022;
        public static final int READER_PLUGIN_SO_ERR = 5025;
        public static final int READER_PLUGIN_SO_INTO_START = 5027;
        public static final int READER_PLUGIN_SO_PROGRESS = 5028;
        public static final int READER_PLUGIN_SO_VERSION = 5030;
        public static final int READER_PLUGIN_STATUS = 5012;
        public static final int READER_PLUGIN_TEXT_FIND_RESULT = 5042;
        public static final int READER_PPT_PLAY_MODEL = 5009;
        public static final int READER_SEARCH_IN_DOCUMENT = 5026;
        public static final int READER_TOAST = 5005;
        public static final int READER_TXT_READING_MODEL = 5010;
        public static final int SEARCH_SELECT_TEXT = 5004;
        public static final int SHOW_BAR = 5002;
        public static final int SHOW_DIALOG = 5006;

        void onCallBackAction(Integer num, Object obj, Object obj2);
    }

    public TbsReaderView(Context context, ReaderCallback readerCallback) throws RuntimeException {
        super(context.getApplicationContext());
        this.f10153a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        if (!(context instanceof Activity)) {
            throw new RuntimeException("error: unexpect context(none Activity)");
        }
        this.d = readerCallback;
        this.f10153a = context;
        this.e = new ReaderCallback() { // from class: com.tencent.smtt.sdk.TbsReaderView.1
            /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001d. Please report as an issue. */
            @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
            public void onCallBackAction(Integer num, Object obj, Object obj2) {
                TbsReaderView tbsReaderView;
                String str;
                Integer num2;
                TbsReaderView tbsReaderView2;
                String str2;
                Object obj3;
                Bundle bundle;
                Object obj4;
                int intValue = num.intValue();
                String str3 = "";
                Bundle bundle2 = null;
                boolean z = true;
                if (intValue != 5026) {
                    if (intValue != 5030) {
                        switch (intValue) {
                            case 5008:
                                if (!MttLoader.isBrowserInstalledEx(TbsReaderView.this.f10153a)) {
                                    num2 = 5011;
                                    String resString = TbsReaderView.getResString(TbsReaderView.this.f10153a, ReaderCallback.READER_PLUGIN_RES_PDF_GUIDE);
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putString("tip", resString);
                                    bundle3.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD);
                                    bundle3.putInt("channel_id", TbsReaderView.READER_CHANNEL_PDF_ID);
                                    tbsReaderView2 = TbsReaderView.this;
                                    str2 = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DIALOG;
                                    bundle = bundle3;
                                    tbsReaderView2.userStatistics(str2);
                                    obj4 = bundle;
                                    z = false;
                                    obj3 = obj4;
                                    break;
                                } else {
                                    if (obj != null) {
                                        bundle2 = (Bundle) obj;
                                        str3 = bundle2.getString("docpath");
                                    }
                                    QbSdk.startQBForDoc(TbsReaderView.this.f10153a, str3, 4, 0, "pdf", bundle2);
                                    tbsReaderView = TbsReaderView.this;
                                    str = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_BROWSER;
                                    tbsReaderView.userStatistics(str);
                                    break;
                                }
                            case 5009:
                                if (!MttLoader.isBrowserInstalledEx(TbsReaderView.this.f10153a)) {
                                    num2 = 5011;
                                    String resString2 = TbsReaderView.getResString(TbsReaderView.this.f10153a, 5021);
                                    Bundle bundle4 = new Bundle();
                                    bundle4.putString("tip", resString2);
                                    bundle4.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD);
                                    bundle4.putInt("channel_id", TbsReaderView.READER_CHANNEL_PPT_ID);
                                    tbsReaderView2 = TbsReaderView.this;
                                    str2 = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DIALOG;
                                    bundle = bundle4;
                                    tbsReaderView2.userStatistics(str2);
                                    obj4 = bundle;
                                    z = false;
                                    obj3 = obj4;
                                    break;
                                } else {
                                    if (obj != null) {
                                        bundle2 = (Bundle) obj;
                                        str3 = bundle2.getString("docpath");
                                    }
                                    QbSdk.startQBForDoc(TbsReaderView.this.f10153a, str3, 4, 0, "", bundle2);
                                    tbsReaderView = TbsReaderView.this;
                                    str = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_BROWSER;
                                    tbsReaderView.userStatistics(str);
                                    break;
                                }
                            case 5010:
                                if (!MttLoader.isBrowserInstalledEx(TbsReaderView.this.f10153a)) {
                                    num2 = 5011;
                                    String resString3 = TbsReaderView.getResString(TbsReaderView.this.f10153a, 5022);
                                    Bundle bundle5 = new Bundle();
                                    bundle5.putString("tip", resString3);
                                    bundle5.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD);
                                    bundle5.putInt("channel_id", TbsReaderView.READER_CHANNEL_TXT_ID);
                                    tbsReaderView2 = TbsReaderView.this;
                                    str2 = TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DIALOG;
                                    bundle = bundle5;
                                    tbsReaderView2.userStatistics(str2);
                                    obj4 = bundle;
                                    z = false;
                                    obj3 = obj4;
                                    break;
                                } else {
                                    if (obj != null) {
                                        bundle2 = (Bundle) obj;
                                        str3 = bundle2.getString("docpath");
                                    }
                                    QbSdk.startQBForDoc(TbsReaderView.this.f10153a, str3, 4, 0, SocializeConstants.KEY_TEXT, bundle2);
                                    break;
                                }
                            default:
                                num2 = num;
                                obj4 = obj;
                                z = false;
                                obj3 = obj4;
                                break;
                        }
                    } else if (obj != null) {
                        Bundle bundle6 = (Bundle) obj;
                        TbsReaderView.gReaderPackName = bundle6.getString("name");
                        TbsReaderView.gReaderPackVersion = bundle6.getString("version");
                    }
                    num2 = num;
                    obj3 = obj;
                } else if (MttLoader.isBrowserInstalledEx(TbsReaderView.this.f10153a)) {
                    if (obj != null) {
                        bundle2 = (Bundle) obj;
                        str3 = bundle2.getString("docpath");
                    }
                    QbSdk.startQBForDoc(TbsReaderView.this.f10153a, str3, 4, 0, "doc", bundle2);
                    tbsReaderView = TbsReaderView.this;
                    str = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_BROWSER;
                    tbsReaderView.userStatistics(str);
                    num2 = num;
                    obj3 = obj;
                } else {
                    num2 = 5011;
                    String resString4 = TbsReaderView.getResString(TbsReaderView.this.f10153a, ReaderCallback.READER_PLUGIN_RES_DOC_GUIDE);
                    Bundle bundle7 = new Bundle();
                    bundle7.putString("tip", resString4);
                    bundle7.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD);
                    bundle7.putInt("channel_id", TbsReaderView.READER_CHANNEL_DOC_ID);
                    tbsReaderView2 = TbsReaderView.this;
                    str2 = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DIALOG;
                    bundle = bundle7;
                    tbsReaderView2.userStatistics(str2);
                    obj4 = bundle;
                    z = false;
                    obj3 = obj4;
                }
                ReaderCallback readerCallback2 = TbsReaderView.this.d;
                if (readerCallback2 == null || z) {
                    return;
                }
                readerCallback2.onCallBackAction(num2, obj3, obj2);
            }
        };
    }

    public static Drawable getResDrawable(Context context, int i) {
        if (a(context)) {
            return ReaderWizard.getResDrawable(i);
        }
        return null;
    }

    public static String getResString(Context context, int i) {
        return a(context) ? ReaderWizard.getResString(i) : "";
    }

    public static boolean isSupportExt(Context context, String str) {
        return a(context) && ReaderWizard.isSupportCurrentPlatform(context) && ReaderWizard.isSupportExt(str);
    }

    public boolean a() {
        try {
            if (this.b == null) {
                this.b = new ReaderWizard(this.e);
            }
            if (this.c == null) {
                this.c = this.b.getTbsReader();
            }
            Object obj = this.c;
            if (obj != null) {
                return this.b.initTbsReader(obj, this.f10153a);
            }
            return false;
        } catch (NullPointerException unused) {
            Log.e(TAG, "Unexpect null object!");
            return false;
        }
    }

    public void doCommand(Integer num, Object obj, Object obj2) {
        Object obj3;
        ReaderWizard readerWizard = this.b;
        if (readerWizard == null || (obj3 = this.c) == null) {
            return;
        }
        readerWizard.doCommand(obj3, num, obj, obj2);
    }

    public boolean downloadPlugin(String str) {
        Object obj = this.c;
        if (obj != null) {
            return this.b.checkPlugin(obj, this.f10153a, str, true);
        }
        Log.e(TAG, "downloadPlugin failed!");
        return false;
    }

    public void onSizeChanged(int i, int i2) {
        Object obj;
        ReaderWizard readerWizard = this.b;
        if (readerWizard == null || (obj = this.c) == null) {
            return;
        }
        readerWizard.onSizeChanged(obj, i, i2);
    }

    public void onStop() {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            readerWizard.destroy(this.c);
            this.c = null;
        }
        this.f10153a = null;
        f = false;
    }

    public void openFile(Bundle bundle) {
        if (this.c == null || bundle == null) {
            Log.e(TAG, "init failed!");
            return;
        }
        bundle.putBoolean("browser6.0", MttLoader.isBrowserInstalledEx(this.f10153a) | (!MttLoader.isBrowserInstalled(this.f10153a)));
        bundle.putBoolean("browser6.1", MttLoader.isGreatBrowserVer(this.f10153a, 6101625L, 610000L) | (!MttLoader.isBrowserInstalled(this.f10153a)));
        if (this.b.openFile(this.c, this.f10153a, bundle, this)) {
            return;
        }
        Log.e(TAG, "OpenFile failed!");
    }

    public boolean preOpen(String str, boolean z) {
        if (!isSupportExt(this.f10153a, str)) {
            Log.e(TAG, "not supported by:" + str);
            return false;
        }
        boolean a2 = a(this.f10153a);
        if (!a2) {
            return a2;
        }
        boolean a3 = a();
        if (z && a3) {
            return this.b.checkPlugin(this.c, this.f10153a, str, Apn.getApnType(this.f10153a) == 3);
        }
        return a3;
    }

    public void userStatistics(String str) {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            readerWizard.userStatistics(this.c, str);
        }
    }

    public static boolean a(Context context) {
        if (!f) {
            g.a(true).a(context.getApplicationContext(), true, false);
            f = g.a(false).b();
        }
        return f;
    }
}
