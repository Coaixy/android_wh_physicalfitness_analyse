package com.pl.wheelview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.internal.view.SupportMenu;
import com.pl.whellview.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class WheelView extends View {
    private static final int CLICK_DISTANCE = 2;
    public static final int DEFAULT_MASK_DARK_COLOR = -654311425;
    public static final int DEFAULT_MASK_LIGHT_COLOR = -1056964609;
    private static final int GO_ON_MOVE_END = 10011;
    private static final int GO_ON_MOVE_INTERRUPTED = 10012;
    private static final int GO_ON_MOVE_REFRESH = 10010;
    private static final int GO_ON_REFRESH_INTERVAL_MILLIS = 10;
    private static final int MOVE_NUMBER = 1;
    private static final int REFRESH_VIEW = 1;
    private static final int SHOWTIME = 200;
    private static final int SLOW_MOVE_SPEED = 1;
    private static final String TAG = "WheelView";
    private boolean _isCyclic;
    private Handler callbackHandler;
    private int clickDistance;
    private int clickTimeout;
    private float controlHeight;
    private float controlWidth;
    private ArrayList<String> dataList;
    private int defaultIndex;
    private float density;
    private long downTime;
    private int downY;
    private int goOnDistance;
    int goOnLimit;
    private int goOnMove;
    Interpolator goonInterpolator;
    private boolean isClearing;
    private boolean isCyclic;
    private boolean isEnable;
    private boolean isGoOnMove;
    private boolean isScrolling;
    private ArrayList<ItemObject> itemList;
    private int itemNumber;
    private float lastMeasuredHeight;
    private int lastY;
    private int lineColor;
    private float lineHeight;
    private Paint linePaint;
    private LinearGradient linearGradientDown;
    private LinearGradient linearGradientUp;
    private int mMaximumFlingVelocity;
    private int mMinimumFlingVelocity;
    private VelocityTracker mVelocityTracker;
    private int maskDarkColor;
    private int maskLightColor;
    private Paint mastPaint;
    private int moveDistance;
    private Handler moveHandler;
    private HandlerThread moveHandlerThread;
    private boolean noEmpty;
    private int normalColor;
    private float normalFont;
    private OnSelectListener onSelectListener;
    private int selectedColor;
    private float selectedFont;
    private int showTime;
    private int slowMoveSpeed;
    private ItemObject[] toShowItems;
    private float unitHeight;

    public class GoOnHandler extends Handler {
        public GoOnHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = WheelView.this.goOnDistance;
            if (WheelView.this.moveHandler == null) {
            }
            switch (message.what) {
                case 10010:
                    WheelView.access$208(WheelView.this);
                    WheelView wheelView = WheelView.this;
                    wheelView.goOnDistance = (int) (wheelView.goonInterpolator.getInterpolation(wheelView.showTime / 200.0f) * WheelView.this.goOnLimit);
                    WheelView wheelView2 = WheelView.this;
                    wheelView2.actionThreadMove(wheelView2.goOnMove > 0 ? WheelView.this.goOnDistance - i : (WheelView.this.goOnDistance - i) * (-1));
                    if (WheelView.this.showTime < 200 && WheelView.this.isGoOnMove && (WheelView.this.showTime < 40 || Math.abs(i - WheelView.this.goOnDistance) >= WheelView.this.slowMoveSpeed)) {
                        WheelView.this.moveHandler.sendEmptyMessageDelayed(10010, 10L);
                        break;
                    } else {
                        WheelView.this.isGoOnMove = false;
                        WheelView.this.moveHandler.sendEmptyMessage(10011);
                        break;
                    }
                    break;
                case 10011:
                    WheelView wheelView3 = WheelView.this;
                    wheelView3.slowMove(wheelView3.goOnMove > 0 ? WheelView.this.slowMoveSpeed : WheelView.this.slowMoveSpeed * (-1));
                    WheelView.this.isScrolling = false;
                    WheelView.this.isGoOnMove = false;
                    WheelView.this.goOnDistance = 0;
                    WheelView.this.goOnLimit = 0;
                    break;
                case 10012:
                    WheelView.this.moveDistance += WheelView.this.goOnMove > 0 ? WheelView.this.goOnDistance - i : (WheelView.this.goOnDistance - i) * (-1);
                    WheelView.this.goOnDistance = 0;
                    WheelView.this.isScrolling = false;
                    WheelView.this.isGoOnMove = false;
                    WheelView.this.findItemsToShow();
                    WheelView.this.postInvalidate();
                    break;
            }
        }
    }

    public class ItemObject {
        int id;
        private String itemText;
        int move;
        private boolean shouldRefreshTextPaint;
        private TextPaint textPaint;
        private Rect textRect;
        int x;
        int y;

        private ItemObject() {
            this.id = 0;
            this.itemText = "";
            this.x = 0;
            this.y = 0;
            this.move = 0;
            this.shouldRefreshTextPaint = true;
        }

        public synchronized boolean couldSelected() {
            boolean z;
            if (this.y + this.move > ((WheelView.this.itemNumber / 2) * WheelView.this.unitHeight) - WheelView.this.unitHeight) {
                z = ((float) (this.y + this.move)) < (((float) (WheelView.this.itemNumber / 2)) * WheelView.this.unitHeight) + WheelView.this.unitHeight;
            }
            return z;
        }

        public void drawSelf(Canvas canvas, int i) {
            if (isInView()) {
                if (this.textPaint == null) {
                    TextPaint textPaint = new TextPaint();
                    this.textPaint = textPaint;
                    textPaint.setAntiAlias(true);
                }
                if (this.textRect == null) {
                    this.textRect = new Rect();
                }
                if (couldSelected()) {
                    this.textPaint.setColor(WheelView.this.selectedColor);
                    float moveToSelected = moveToSelected();
                    if (moveToSelected <= 0.0f) {
                        moveToSelected *= -1.0f;
                    }
                    this.textPaint.setTextSize(WheelView.this.normalFont + ((WheelView.this.selectedFont - WheelView.this.normalFont) * (1.0f - (moveToSelected / WheelView.this.unitHeight))));
                } else {
                    this.textPaint.setColor(WheelView.this.normalColor);
                    this.textPaint.setTextSize(WheelView.this.normalFont);
                }
                if (WheelView.this.unitHeight < Math.max(WheelView.this.selectedFont, WheelView.this.normalFont)) {
                    this.textPaint.setTextSize(WheelView.this.unitHeight - (WheelView.this.lineHeight * 2.0f));
                }
                if (this.shouldRefreshTextPaint) {
                    String str = (String) TextUtils.ellipsize(this.itemText, this.textPaint, i, TextUtils.TruncateAt.END);
                    this.itemText = str;
                    this.textPaint.getTextBounds(str, 0, str.length(), this.textRect);
                    if (WheelView.this.selectedFont == WheelView.this.normalFont) {
                        this.shouldRefreshTextPaint = false;
                    }
                }
                canvas.drawText(this.itemText, (this.x + (WheelView.this.controlWidth / 2.0f)) - (this.textRect.width() / 2.0f), this.y + this.move + (WheelView.this.unitHeight / 2.0f) + (this.textRect.height() / 2.0f), this.textPaint);
            }
        }

        public String getItemText() {
            return this.itemText;
        }

        public synchronized boolean isInView() {
            if (this.y + this.move <= WheelView.this.controlHeight) {
                if (this.y + this.move + WheelView.this.unitHeight >= 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public synchronized void move(int i) {
            this.move = i;
        }

        public synchronized float moveToSelected() {
            return ((WheelView.this.controlHeight / 2.0f) - (WheelView.this.unitHeight / 2.0f)) - (this.y + this.move);
        }

        public synchronized boolean selected() {
            boolean z = false;
            if (this.textRect == null) {
                return false;
            }
            if (this.y + this.move >= (((WheelView.this.itemNumber / 2) * WheelView.this.unitHeight) - (WheelView.this.unitHeight / 2.0f)) + (this.textRect.height() / 2.0f)) {
                if (this.y + this.move <= (((WheelView.this.itemNumber / 2) * WheelView.this.unitHeight) + (WheelView.this.unitHeight / 2.0f)) - (this.textRect.height() / 2.0f)) {
                    z = true;
                }
            }
            return z;
        }

        public void setItemText(String str) {
            this.shouldRefreshTextPaint = true;
            this.itemText = str;
        }
    }

    public interface OnSelectListener {
        void endSelect(int i, String str);

        void selecting(int i, String str);
    }

    public WheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.density = 1.0f;
        this.slowMoveSpeed = 1;
        this.clickDistance = 2;
        this.clickTimeout = 100;
        this.lineColor = -16777216;
        this.lineHeight = 2.0f;
        this.normalFont = 14.0f;
        this.selectedFont = 22.0f;
        this.unitHeight = 50.0f;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskDarkColor = DEFAULT_MASK_DARK_COLOR;
        this.maskLightColor = DEFAULT_MASK_LIGHT_COLOR;
        this.isEnable = true;
        this.noEmpty = true;
        this.isCyclic = true;
        this._isCyclic = true;
        this.isClearing = false;
        this.goonInterpolator = new DecelerateInterpolator(2.0f);
        this.showTime = 0;
        this.isGoOnMove = false;
        init(context, attributeSet);
        initData();
    }

    private void _setIsCyclic(boolean z) {
        if (this.dataList.size() < this.itemNumber + 2) {
            this._isCyclic = false;
        } else {
            this._isCyclic = z;
        }
    }

    public static /* synthetic */ int access$208(WheelView wheelView) {
        int i = wheelView.showTime;
        wheelView.showTime = i + 1;
        return i;
    }

    private void actionMove(int i) {
        this.moveDistance -= i;
        findItemsToShow();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void actionThreadMove(int i) {
        this.moveDistance -= i;
        findItemsToShow();
        postInvalidate();
    }

    private void defaultMove(int i) {
        this.moveDistance -= i;
        findItemsToShow();
        postInvalidate();
    }

    private void drawLine(Canvas canvas) {
        if (this.linePaint == null) {
            Paint paint = new Paint();
            this.linePaint = paint;
            paint.setColor(this.lineColor);
            this.linePaint.setAntiAlias(true);
            this.linePaint.setStrokeWidth(this.lineHeight);
        }
        float f = this.controlHeight;
        float f2 = this.unitHeight;
        float f3 = this.lineHeight;
        canvas.drawLine(0.0f, ((f / 2.0f) - (f2 / 2.0f)) + f3, this.controlWidth, ((f / 2.0f) - (f2 / 2.0f)) + f3, this.linePaint);
        float f4 = this.controlHeight;
        float f5 = this.unitHeight;
        float f6 = this.lineHeight;
        canvas.drawLine(0.0f, ((f4 / 2.0f) + (f5 / 2.0f)) - f6, this.controlWidth, ((f4 / 2.0f) + (f5 / 2.0f)) - f6, this.linePaint);
    }

    private synchronized void drawList(Canvas canvas) {
        if (this.isClearing) {
            return;
        }
        synchronized (this.toShowItems) {
            try {
                for (ItemObject itemObject : this.toShowItems) {
                    if (itemObject != null) {
                        itemObject.drawSelf(canvas, getMeasuredWidth());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void drawMask(Canvas canvas) {
        if (this.mastPaint == null) {
            this.mastPaint = new Paint();
            float f = this.unitHeight;
            int i = this.maskDarkColor;
            int i2 = this.maskLightColor;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.linearGradientUp = new LinearGradient(0.0f, 0.0f, 0.0f, f, i, i2, tileMode);
            float f2 = this.controlHeight;
            this.linearGradientDown = new LinearGradient(0.0f, f2 - this.unitHeight, 0.0f, f2, this.maskLightColor, this.maskDarkColor, tileMode);
        }
        this.mastPaint.setShader(this.linearGradientUp);
        canvas.drawRect(0.0f, 0.0f, this.controlWidth, (this.itemNumber / 2) * this.unitHeight, this.mastPaint);
        this.mastPaint.setShader(this.linearGradientDown);
        float f3 = this.controlHeight;
        canvas.drawRect(0.0f, f3 - ((this.itemNumber / 2) * this.unitHeight), this.controlWidth, f3, this.mastPaint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:52:0x0132, B:54:0x0137, B:58:0x0149, B:60:0x016c, B:61:0x0151, B:63:0x013e, B:67:0x016f), top: B:51:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0151 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:52:0x0132, B:54:0x0137, B:58:0x0149, B:60:0x016c, B:61:0x0151, B:63:0x013e, B:67:0x016f), top: B:51:0x0132 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void findItemsToShow() {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pl.wheelview.WheelView.findItemsToShow():void");
    }

    private synchronized void goonMove(int i, long j) {
        try {
            this.showTime = 0;
            int abs = Math.abs(i / 10);
            if (this.goOnMove * j > 0) {
                this.goOnLimit += abs;
            } else {
                this.goOnLimit = abs;
            }
            this.goOnMove = (int) j;
            this.isGoOnMove = true;
            this.moveHandler.sendEmptyMessage(10010);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WheelView);
        this.unitHeight = (int) obtainStyledAttributes.getDimension(R.styleable.WheelView_unitHeight, this.unitHeight);
        this.itemNumber = obtainStyledAttributes.getInt(R.styleable.WheelView_itemNumber, this.itemNumber);
        this.normalFont = obtainStyledAttributes.getDimension(R.styleable.WheelView_normalTextSize, this.normalFont);
        this.selectedFont = obtainStyledAttributes.getDimension(R.styleable.WheelView_selectedTextSize, this.selectedFont);
        this.normalColor = obtainStyledAttributes.getColor(R.styleable.WheelView_normalTextColor, this.normalColor);
        this.selectedColor = obtainStyledAttributes.getColor(R.styleable.WheelView_selectedTextColor, this.selectedColor);
        this.lineColor = obtainStyledAttributes.getColor(R.styleable.WheelView_lineColor, this.lineColor);
        this.lineHeight = obtainStyledAttributes.getDimension(R.styleable.WheelView_lineHeight, this.lineHeight);
        this.noEmpty = obtainStyledAttributes.getBoolean(R.styleable.WheelView_noEmpty, true);
        this.isEnable = obtainStyledAttributes.getBoolean(R.styleable.WheelView_isEnable, true);
        this.isCyclic = obtainStyledAttributes.getBoolean(R.styleable.WheelView_isCyclic, true);
        this.maskDarkColor = obtainStyledAttributes.getColor(R.styleable.WheelView_maskDarkColor, DEFAULT_MASK_DARK_COLOR);
        this.maskLightColor = obtainStyledAttributes.getColor(R.styleable.WheelView_maskLightColor, DEFAULT_MASK_LIGHT_COLOR);
        obtainStyledAttributes.recycle();
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        this.slowMoveSpeed = (int) (1.0f * f);
        this.clickDistance = (int) (f * 2.0f);
        int i = this.itemNumber;
        this.controlHeight = i * this.unitHeight;
        this.toShowItems = new ItemObject[i + 2];
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.clickTimeout = ViewConfiguration.getTapTimeout();
        this.mMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.callbackHandler = new Handler(Looper.getMainLooper());
    }

    private void initData() {
        this.isClearing = true;
        this.itemList.clear();
        for (int i = 0; i < this.dataList.size(); i++) {
            ItemObject itemObject = new ItemObject();
            itemObject.id = i;
            itemObject.setItemText(this.dataList.get(i));
            itemObject.x = 0;
            itemObject.y = (int) (i * this.unitHeight);
            this.itemList.add(itemObject);
        }
        this.isClearing = false;
        _setIsCyclic(this.isCyclic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void noEmpty(int i) {
        if (this.noEmpty) {
            synchronized (this.toShowItems) {
                try {
                    findItemsToShow();
                    int i2 = 0;
                    for (ItemObject itemObject : this.toShowItems) {
                        if (itemObject != null && itemObject.selected()) {
                            int moveToSelected = (int) itemObject.moveToSelected();
                            onEndSelecting(itemObject);
                            defaultMove(moveToSelected);
                            return;
                        }
                    }
                    if (i > 0) {
                        while (true) {
                            ItemObject[] itemObjectArr = this.toShowItems;
                            if (i2 >= itemObjectArr.length) {
                                break;
                            }
                            ItemObject itemObject2 = itemObjectArr[i2];
                            if (itemObject2 != null && itemObject2.couldSelected()) {
                                int moveToSelected2 = (int) this.toShowItems[i2].moveToSelected();
                                onEndSelecting(this.toShowItems[i2]);
                                defaultMove(moveToSelected2);
                                return;
                            }
                            i2++;
                        }
                    } else {
                        for (int length = this.toShowItems.length - 1; length >= 0; length--) {
                            ItemObject itemObject3 = this.toShowItems[length];
                            if (itemObject3 != null && itemObject3.couldSelected()) {
                                int moveToSelected3 = (int) this.toShowItems[length].moveToSelected();
                                onEndSelecting(this.toShowItems[length]);
                                defaultMove(moveToSelected3);
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void onEndSelecting(final ItemObject itemObject) {
        if (this.onSelectListener != null) {
            this.callbackHandler.post(new Runnable() { // from class: com.pl.wheelview.WheelView.1
                @Override // java.lang.Runnable
                public void run() {
                    OnSelectListener onSelectListener = WheelView.this.onSelectListener;
                    ItemObject itemObject2 = itemObject;
                    onSelectListener.endSelect(itemObject2.id, itemObject2.getItemText());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void slowMove(final int i) {
        Handler handler = this.moveHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.pl.wheelview.WheelView.3
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                int i3;
                WheelView.this.findItemsToShow();
                int selected = WheelView.this.getSelected();
                if (selected != -1) {
                    i3 = (int) ((ItemObject) WheelView.this.itemList.get(selected)).moveToSelected();
                } else {
                    synchronized (WheelView.this.toShowItems) {
                        try {
                            i2 = 0;
                            if (i <= 0) {
                                int length = WheelView.this.toShowItems.length - 1;
                                while (true) {
                                    if (length >= 0) {
                                        if (WheelView.this.toShowItems[length] != null && WheelView.this.toShowItems[length].couldSelected()) {
                                            i2 = (int) WheelView.this.toShowItems[length].moveToSelected();
                                            break;
                                        }
                                        length--;
                                    } else {
                                        break;
                                    }
                                }
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < WheelView.this.toShowItems.length) {
                                        if (WheelView.this.toShowItems[i4] != null && WheelView.this.toShowItems[i4].couldSelected()) {
                                            i2 = (int) WheelView.this.toShowItems[i4].moveToSelected();
                                            break;
                                        }
                                        i4++;
                                    } else {
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    i3 = i2;
                }
                int i5 = i3 > 0 ? i3 : i3 * (-1);
                int i6 = i3 <= 0 ? -1 : 1;
                int i7 = WheelView.this.slowMoveSpeed;
                while (true) {
                    if (i5 == 0) {
                        break;
                    }
                    i5 -= i7;
                    if (i5 < 0) {
                        WheelView.this.moveDistance -= i5 * i6;
                        WheelView.this.findItemsToShow();
                        WheelView.this.postInvalidate();
                        try {
                            Thread.sleep(10L);
                            break;
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else {
                        WheelView.this.moveDistance -= i7 * i6;
                        WheelView.this.findItemsToShow();
                        WheelView.this.postInvalidate();
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                WheelView.this.noEmpty(i);
            }
        });
    }

    public int getItemNumber() {
        return this.itemNumber;
    }

    public String getItemText(int i) {
        ArrayList<ItemObject> arrayList = this.itemList;
        return arrayList == null ? "" : arrayList.get(i).getItemText();
    }

    public int getListSize() {
        ArrayList<ItemObject> arrayList = this.itemList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public int getSelected() {
        synchronized (this.toShowItems) {
            try {
                for (ItemObject itemObject : this.toShowItems) {
                    if (itemObject != null && itemObject.selected()) {
                        return itemObject.id;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getSelectedText() {
        synchronized (this.toShowItems) {
            try {
                for (ItemObject itemObject : this.toShowItems) {
                    if (itemObject != null && itemObject.selected()) {
                        return itemObject.getItemText();
                    }
                }
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isCyclic() {
        return this.isCyclic;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public boolean isScrolling() {
        return this.isScrolling;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = new HandlerThread("goOnHandlerThread");
        this.moveHandlerThread = handlerThread;
        handlerThread.setPriority(1);
        this.moveHandlerThread.start();
        this.moveHandler = new GoOnHandler(this.moveHandlerThread.getLooper());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        HandlerThread handlerThread = this.moveHandlerThread;
        if (handlerThread != null && handlerThread.isAlive()) {
            this.moveHandlerThread.quit();
            this.moveHandler = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.controlWidth = getWidth();
        drawLine(canvas);
        drawList(canvas);
        drawMask(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            int size = View.MeasureSpec.getSize(i2);
            float f = size;
            if (f < this.controlHeight && size != 0) {
                this.controlHeight = f;
                this.unitHeight = (int) (f / this.itemNumber);
            }
        } else if (mode == 1073741824) {
            this.controlHeight = View.MeasureSpec.getSize(i2);
            this.unitHeight = (int) (r4 / this.itemNumber);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), (int) this.controlHeight);
        if (Math.abs(this.lastMeasuredHeight - this.controlHeight) > 0.1d) {
            int selected = getSelected();
            initData();
            if (selected != -1) {
                setDefault(selected);
            } else {
                setDefault(this.defaultIndex);
            }
            this.lastMeasuredHeight = this.controlHeight;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isEnable) {
            return true;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            if (this.isScrolling) {
                this.isGoOnMove = false;
                Handler handler = this.moveHandler;
                if (handler != null) {
                    handler.removeMessages(10010);
                    this.moveHandler.sendEmptyMessage(10012);
                }
            }
            this.isScrolling = true;
            this.downY = (int) motionEvent.getY();
            this.lastY = (int) motionEvent.getY();
            this.downTime = System.currentTimeMillis();
        } else if (action == 1) {
            long currentTimeMillis = System.currentTimeMillis() - this.downTime;
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumFlingVelocity);
            int yVelocity = (int) velocityTracker.getYVelocity();
            if (Math.abs(yVelocity) > this.mMinimumFlingVelocity) {
                goonMove(yVelocity, y - this.downY);
            } else {
                if (Math.abs(y - this.downY) > this.clickDistance || currentTimeMillis > this.clickTimeout) {
                    slowMove(y - this.downY);
                } else {
                    int i = this.downY;
                    float f = i;
                    float f2 = this.unitHeight;
                    int i2 = this.itemNumber;
                    if (f >= ((i2 / 2) * f2) + ((f2 * 1.0f) / 3.0f) || i <= 0) {
                        float f3 = i;
                        float f4 = this.controlHeight;
                        if (f3 <= (f4 - ((i2 / 2) * f2)) - ((1.0f * f2) / 3.0f) || i >= f4) {
                            noEmpty(y - i);
                        } else {
                            actionMove(-((int) (f2 / 3.0f)));
                            slowMove((-((int) this.unitHeight)) / 3);
                        }
                    } else {
                        actionMove((int) (f2 / 3.0f));
                        slowMove(((int) this.unitHeight) / 3);
                    }
                }
                this.isScrolling = false;
            }
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
        } else if (action == 2) {
            this.isGoOnMove = false;
            this.isScrolling = true;
            actionMove(y - this.lastY);
            this.lastY = y;
        }
        return true;
    }

    public void refreshData(ArrayList<String> arrayList) {
        setData(arrayList);
        findItemsToShow();
        invalidate();
    }

    public void setCyclic(boolean z) {
        this.isCyclic = z;
        _setIsCyclic(z);
    }

    public void setData(ArrayList<String> arrayList) {
        this.dataList = arrayList;
        initData();
    }

    public void setDefault(int i) {
        this.defaultIndex = i;
        if (!this.itemList.isEmpty() && i <= this.itemList.size() - 1) {
            this.moveDistance = 0;
            Iterator<ItemObject> it = this.itemList.iterator();
            while (it.hasNext()) {
                it.next().move = 0;
            }
            findItemsToShow();
            defaultMove((int) this.itemList.get(i).moveToSelected());
        }
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public void setItemNumber(int i) {
        this.itemNumber = i;
        this.controlHeight = i * this.unitHeight;
        this.toShowItems = new ItemObject[i + 2];
        requestLayout();
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.density = 1.0f;
        this.slowMoveSpeed = 1;
        this.clickDistance = 2;
        this.clickTimeout = 100;
        this.lineColor = -16777216;
        this.lineHeight = 2.0f;
        this.normalFont = 14.0f;
        this.selectedFont = 22.0f;
        this.unitHeight = 50.0f;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskDarkColor = DEFAULT_MASK_DARK_COLOR;
        this.maskLightColor = DEFAULT_MASK_LIGHT_COLOR;
        this.isEnable = true;
        this.noEmpty = true;
        this.isCyclic = true;
        this._isCyclic = true;
        this.isClearing = false;
        this.goonInterpolator = new DecelerateInterpolator(2.0f);
        this.showTime = 0;
        this.isGoOnMove = false;
        init(context, attributeSet);
        initData();
    }

    public WheelView(Context context) {
        super(context);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.density = 1.0f;
        this.slowMoveSpeed = 1;
        this.clickDistance = 2;
        this.clickTimeout = 100;
        this.lineColor = -16777216;
        this.lineHeight = 2.0f;
        this.normalFont = 14.0f;
        this.selectedFont = 22.0f;
        this.unitHeight = 50.0f;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskDarkColor = DEFAULT_MASK_DARK_COLOR;
        this.maskLightColor = DEFAULT_MASK_LIGHT_COLOR;
        this.isEnable = true;
        this.noEmpty = true;
        this.isCyclic = true;
        this._isCyclic = true;
        this.isClearing = false;
        this.goonInterpolator = new DecelerateInterpolator(2.0f);
        this.showTime = 0;
        this.isGoOnMove = false;
        initData();
    }
}
