package se.emilsjolander.stickylistheaders;

import android.content.Context;
import android.widget.Checkable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class CheckableWrapperView extends WrapperView implements Checkable {
    public CheckableWrapperView(final Context context) {
        super(context);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return ((Checkable) this.mItem).isChecked();
    }

    @Override // android.widget.Checkable
    public void setChecked(final boolean checked) {
        ((Checkable) this.mItem).setChecked(checked);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }
}
