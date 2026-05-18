package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import com.zjwh.android_wh_physicalfitness.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ScrollerNumberPicker extends View {
    private static final int MOVE_NUMBER = 5;
    private static final int REFRESH_VIEW = 1;
    private float controlHeight;
    private float controlWidth;
    private ArrayList<String> dataList;
    private long downTime;
    private int downY;
    private int goonDistence;
    private long goonTime;
    Handler handler;
    private boolean isClearing;
    private boolean isEnable;
    private boolean isScrolling;
    private ArrayList<ItemObject> itemList;
    private int itemNumber;
    private int lineColor;
    private Paint linePaint;
    private float maskHight;
    private boolean noEmpty;
    private int normalColor;
    private float normalFont;
    private OnSelectListener onSelectListener;
    private int selectedColor;
    private float selectedFont;
    private int unitHeight;

    public class ItemObject {
        private Paint textPaint;
        private Rect textRect;
        public int id = 0;
        public String itemText = "";
        public int x = 0;
        public int y = 0;
        public int move = 0;

        public ItemObject() {
        }

        public void drawSelf(Canvas canvas) {
            if (this.textPaint == null) {
                Paint paint = new Paint();
                this.textPaint = paint;
                paint.setAntiAlias(true);
            }
            if (this.textRect == null) {
                this.textRect = new Rect();
            }
            if (isSelected()) {
                this.textPaint.setColor(ScrollerNumberPicker.this.selectedColor);
                moveToSelected();
                this.textPaint.setTextSize(ScrollerNumberPicker.this.normalFont);
            } else {
                this.textPaint.setColor(ScrollerNumberPicker.this.normalColor);
                this.textPaint.setTextSize(ScrollerNumberPicker.this.normalFont);
            }
            Paint paint2 = this.textPaint;
            String str = this.itemText;
            paint2.getTextBounds(str, 0, str.length(), this.textRect);
            if (isInView()) {
                canvas.drawText(this.itemText, (this.x + (ScrollerNumberPicker.this.controlWidth / 2.0f)) - (this.textRect.width() / 2), this.y + this.move + (ScrollerNumberPicker.this.unitHeight / 2) + (this.textRect.height() / 2), this.textPaint);
            }
        }

        public boolean isInView() {
            return ((float) (this.y + this.move)) <= ScrollerNumberPicker.this.controlHeight && ((this.y + this.move) + (ScrollerNumberPicker.this.unitHeight / 2)) + (this.textRect.height() / 2) >= 0;
        }

        public boolean isSelected() {
            if (this.y + this.move >= ((ScrollerNumberPicker.this.controlHeight / 2.0f) - (ScrollerNumberPicker.this.unitHeight / 2)) + 2.0f && this.y + this.move <= ((ScrollerNumberPicker.this.controlHeight / 2.0f) + (ScrollerNumberPicker.this.unitHeight / 2)) - 2.0f) {
                return true;
            }
            if (this.y + this.move + ScrollerNumberPicker.this.unitHeight < ((ScrollerNumberPicker.this.controlHeight / 2.0f) - (ScrollerNumberPicker.this.unitHeight / 2)) + 2.0f || this.y + this.move + ScrollerNumberPicker.this.unitHeight > ((ScrollerNumberPicker.this.controlHeight / 2.0f) + (ScrollerNumberPicker.this.unitHeight / 2)) - 2.0f) {
                return ((float) (this.y + this.move)) <= ((ScrollerNumberPicker.this.controlHeight / 2.0f) - ((float) (ScrollerNumberPicker.this.unitHeight / 2))) + 2.0f && ((float) ((this.y + this.move) + ScrollerNumberPicker.this.unitHeight)) >= ((ScrollerNumberPicker.this.controlHeight / 2.0f) + ((float) (ScrollerNumberPicker.this.unitHeight / 2))) - 2.0f;
            }
            return true;
        }

        public void move(int _move) {
            this.move = _move;
        }

        public float moveToSelected() {
            return ((ScrollerNumberPicker.this.controlHeight / 2.0f) - (ScrollerNumberPicker.this.unitHeight / 2)) - (this.y + this.move);
        }

        public void newY(int _move) {
            this.move = 0;
            this.y += _move;
        }
    }

    public interface OnSelectListener {
        void endSelect(int id, String text);

        void selecting(int id, String text);
    }

    public ScrollerNumberPicker(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.goonTime = 200L;
        this.goonDistence = 100;
        this.lineColor = -16777216;
        this.normalFont = 12.0f;
        this.selectedFont = 16.0f;
        this.unitHeight = 40;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskHight = 48.0f;
        this.isEnable = true;
        this.noEmpty = false;
        this.isClearing = false;
        this.handler = new Handler() { // from class: com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what != 1) {
                    return;
                }
                ScrollerNumberPicker.this.invalidate();
            }
        };
        init(context, attrs);
        initData();
    }

    private void actionMove(int move) {
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            it.next().move(move);
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void actionThreadMove(int move) {
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            it.next().move(move);
        }
        Message message = new Message();
        message.what = 1;
        this.handler.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void actionUp(int move) {
        int i = 0;
        if (move > 0) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.itemList.size()) {
                    break;
                }
                if (this.itemList.get(i2).isSelected()) {
                    i = (int) this.itemList.get(i2).moveToSelected();
                    OnSelectListener onSelectListener = this.onSelectListener;
                    if (onSelectListener != null) {
                        onSelectListener.endSelect(this.itemList.get(i2).id, this.itemList.get(i2).itemText);
                    }
                } else {
                    i2++;
                }
            }
        } else {
            int size = this.itemList.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (this.itemList.get(size).isSelected()) {
                    i = (int) this.itemList.get(size).moveToSelected();
                    OnSelectListener onSelectListener2 = this.onSelectListener;
                    if (onSelectListener2 != null) {
                        onSelectListener2.endSelect(this.itemList.get(size).id, this.itemList.get(size).itemText);
                    }
                } else {
                    size--;
                }
            }
        }
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            it.next().newY(move);
        }
        slowMove(i);
        Message message = new Message();
        message.what = 1;
        this.handler.sendMessage(message);
    }

    private void defaultMove(int move) {
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            it.next().newY(move);
        }
        Message message = new Message();
        message.what = 1;
        this.handler.sendMessage(message);
    }

    private void drawLine(Canvas canvas) {
        if (this.linePaint == null) {
            Paint paint = new Paint();
            this.linePaint = paint;
            paint.setColor(this.lineColor);
            this.linePaint.setAntiAlias(true);
            this.linePaint.setStrokeWidth(1.0f);
        }
        float f = this.controlHeight;
        int i = this.unitHeight;
        canvas.drawLine(0.0f, ((f / 2.0f) - (i / 2)) + 2.0f, this.controlWidth, ((f / 2.0f) - (i / 2)) + 2.0f, this.linePaint);
        float f2 = this.controlHeight;
        int i2 = this.unitHeight;
        canvas.drawLine(0.0f, ((f2 / 2.0f) + (i2 / 2)) - 2.0f, this.controlWidth, ((f2 / 2.0f) + (i2 / 2)) - 2.0f, this.linePaint);
    }

    private synchronized void drawList(Canvas canvas) {
        if (this.isClearing) {
            return;
        }
        try {
            Iterator<ItemObject> it = this.itemList.iterator();
            while (it.hasNext()) {
                it.next().drawSelf(canvas);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void drawMask(Canvas canvas) {
        float f = this.maskHight;
        Shader.TileMode tileMode = Shader.TileMode.MIRROR;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f, 15921906, 15921906, tileMode);
        Paint paint = new Paint();
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, this.controlWidth, this.maskHight, paint);
        float f2 = this.controlHeight;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, f2 - this.maskHight, 0.0f, f2, 15921906, 15921906, tileMode);
        Paint paint2 = new Paint();
        paint2.setShader(linearGradient2);
        float f3 = this.controlHeight;
        canvas.drawRect(0.0f, f3 - this.maskHight, this.controlWidth, f3, paint2);
    }

    private synchronized void goonMove(final int move) {
        new Thread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.1
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                while (i < ScrollerNumberPicker.this.unitHeight * 5) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    ScrollerNumberPicker.this.actionThreadMove(move > 0 ? i : i * (-1));
                    i += 10;
                }
                ScrollerNumberPicker.this.actionUp(move > 0 ? i - 10 : (i * (-1)) + 10);
                ScrollerNumberPicker.this.noEmpty();
            }
        }).start();
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.NumberPicker);
        this.unitHeight = (int) obtainStyledAttributes.getDimension(R.styleable.NumberPicker_unitHight, 32.0f);
        this.normalFont = obtainStyledAttributes.getDimension(R.styleable.NumberPicker_normalTextSize, 14.0f);
        this.selectedFont = obtainStyledAttributes.getDimension(R.styleable.NumberPicker_selecredTextSize, 22.0f);
        this.itemNumber = obtainStyledAttributes.getInt(R.styleable.NumberPicker_itemNumber, 7);
        this.normalColor = obtainStyledAttributes.getColor(R.styleable.NumberPicker_normalTextColor, -16777216);
        this.selectedColor = obtainStyledAttributes.getColor(R.styleable.NumberPicker_selecredTextColor, SupportMenu.CATEGORY_MASK);
        this.lineColor = obtainStyledAttributes.getColor(R.styleable.NumberPicker_lineColor, -16777216);
        this.maskHight = obtainStyledAttributes.getDimension(R.styleable.NumberPicker_maskHight, 48.0f);
        this.noEmpty = obtainStyledAttributes.getBoolean(R.styleable.NumberPicker_noEmpty, false);
        this.isEnable = obtainStyledAttributes.getBoolean(R.styleable.NumberPicker_isEnable, true);
        obtainStyledAttributes.recycle();
        this.controlHeight = this.itemNumber * this.unitHeight;
    }

    private void initData() {
        this.isClearing = true;
        this.itemList.clear();
        for (int i = 0; i < this.dataList.size(); i++) {
            ItemObject itemObject = new ItemObject();
            itemObject.id = i;
            itemObject.itemText = this.dataList.get(i);
            itemObject.x = 0;
            itemObject.y = this.unitHeight * i;
            this.itemList.add(itemObject);
        }
        this.isClearing = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void noEmpty() {
        try {
            if (this.noEmpty) {
                Iterator<ItemObject> it = this.itemList.iterator();
                while (it.hasNext()) {
                    if (it.next().isSelected()) {
                        return;
                    }
                }
                int moveToSelected = (int) this.itemList.get(0).moveToSelected();
                if (moveToSelected < 0) {
                    defaultMove(moveToSelected);
                } else {
                    defaultMove((int) this.itemList.get(r0.size() - 1).moveToSelected());
                }
                Iterator<ItemObject> it2 = this.itemList.iterator();
                while (it2.hasNext()) {
                    ItemObject next = it2.next();
                    if (next.isSelected()) {
                        OnSelectListener onSelectListener = this.onSelectListener;
                        if (onSelectListener != null) {
                            onSelectListener.endSelect(next.id, next.itemText);
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void onSelectListener() {
        if (this.onSelectListener == null) {
            return;
        }
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            ItemObject next = it.next();
            if (next.isSelected()) {
                this.onSelectListener.selecting(next.id, next.itemText);
            }
        }
    }

    private synchronized void slowMove(final int move) {
        new Thread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.2
            @Override // java.lang.Runnable
            public void run() {
                int i = move;
                int i2 = i > 0 ? i : i * (-1);
                int i3 = i > 0 ? 1 : -1;
                while (true) {
                    i2--;
                    if (i2 <= 0) {
                        break;
                    }
                    Iterator it = ScrollerNumberPicker.this.itemList.iterator();
                    while (it.hasNext()) {
                        ((ItemObject) it.next()).newY(i3);
                    }
                    Message message = new Message();
                    message.what = 1;
                    ScrollerNumberPicker.this.handler.sendMessage(message);
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                Iterator it2 = ScrollerNumberPicker.this.itemList.iterator();
                while (it2.hasNext()) {
                    ((ItemObject) it2.next()).newY(i2 * i3);
                }
                Message message2 = new Message();
                message2.what = 1;
                ScrollerNumberPicker.this.handler.sendMessage(message2);
                try {
                    Thread.sleep(2L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                Iterator it3 = ScrollerNumberPicker.this.itemList.iterator();
                while (it3.hasNext()) {
                    ItemObject itemObject = (ItemObject) it3.next();
                    if (itemObject.isSelected()) {
                        if (ScrollerNumberPicker.this.onSelectListener != null) {
                            ScrollerNumberPicker.this.onSelectListener.endSelect(itemObject.id, itemObject.itemText);
                            return;
                        }
                        return;
                    }
                }
            }
        }).start();
    }

    public String getItemText(int index) {
        ArrayList<ItemObject> arrayList = this.itemList;
        return arrayList == null ? "" : arrayList.get(index).itemText;
    }

    public int getListSize() {
        ArrayList<ItemObject> arrayList = this.itemList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public int getSelected() {
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            ItemObject next = it.next();
            if (next.isSelected()) {
                return next.id;
            }
        }
        return -1;
    }

    public String getSelectedText() {
        Iterator<ItemObject> it = this.itemList.iterator();
        while (it.hasNext()) {
            ItemObject next = it.next();
            if (next.isSelected()) {
                return next.itemText;
            }
        }
        return "";
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public boolean isScrolling() {
        return this.isScrolling;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawLine(canvas);
        drawList(canvas);
        drawMask(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if (this.controlWidth == 0.0f) {
            this.controlWidth = getWidth();
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        float width = getWidth();
        this.controlWidth = width;
        if (width != 0.0f) {
            setMeasuredDimension(getWidth(), this.itemNumber * this.unitHeight);
            this.controlWidth = getWidth();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.isEnable) {
            return true;
        }
        int y = (int) event.getY();
        int action = event.getAction();
        if (action == 0) {
            this.isScrolling = true;
            this.downY = (int) event.getY();
            this.downTime = System.currentTimeMillis();
        } else if (action == 1) {
            int i = y - this.downY;
            if (i <= 0) {
                i *= -1;
            }
            if (System.currentTimeMillis() - this.downTime >= this.goonTime || i <= this.goonDistence) {
                actionUp(y - this.downY);
            } else {
                goonMove(y - this.downY);
            }
            noEmpty();
            this.isScrolling = false;
        } else if (action == 2) {
            actionMove(y - this.downY);
            onSelectListener();
        }
        return true;
    }

    public void setData(ArrayList<String> data) {
        if (data.isEmpty()) {
            return;
        }
        this.dataList = data;
        initData();
    }

    public void setDefault(int index) {
        defaultMove((int) this.itemList.get(index).moveToSelected());
    }

    public void setEnable(boolean isEnable) {
        this.isEnable = isEnable;
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
    }

    public ScrollerNumberPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.goonTime = 200L;
        this.goonDistence = 100;
        this.lineColor = -16777216;
        this.normalFont = 12.0f;
        this.selectedFont = 16.0f;
        this.unitHeight = 40;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskHight = 48.0f;
        this.isEnable = true;
        this.noEmpty = false;
        this.isClearing = false;
        this.handler = new Handler() { // from class: com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what != 1) {
                    return;
                }
                ScrollerNumberPicker.this.invalidate();
            }
        };
        init(context, attrs);
        initData();
    }

    public ScrollerNumberPicker(Context context) {
        super(context);
        this.isScrolling = false;
        this.itemList = new ArrayList<>();
        this.dataList = new ArrayList<>();
        this.downTime = 0L;
        this.goonTime = 200L;
        this.goonDistence = 100;
        this.lineColor = -16777216;
        this.normalFont = 12.0f;
        this.selectedFont = 16.0f;
        this.unitHeight = 40;
        this.itemNumber = 7;
        this.normalColor = -16777216;
        this.selectedColor = SupportMenu.CATEGORY_MASK;
        this.maskHight = 48.0f;
        this.isEnable = true;
        this.noEmpty = false;
        this.isClearing = false;
        this.handler = new Handler() { // from class: com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker.3
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what != 1) {
                    return;
                }
                ScrollerNumberPicker.this.invalidate();
            }
        };
        init(context, null);
        initData();
    }
}
