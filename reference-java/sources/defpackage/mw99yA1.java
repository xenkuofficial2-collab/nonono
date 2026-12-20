package defpackage;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;

/* loaded from: classes.dex */
public final class mw99yA1 extends InputConnectionWrapper {
    public final Graphics_hsVucIx f6rOkeW;
    public final Model3D_ts1 whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public mw99yA1(Graphics_hsVucIx hsvucix, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        Model3D_ts1 ts1Var = new Model3D_ts1(20);
        this.f6rOkeW = hsvucix;
        this.whjgU = ts1Var;
        if (nJkLoz.ul9uLJUM()) {
            nJkLoz.f6rOkeW().ADIKda(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f6rOkeW.getEditableText();
        this.whjgU.getClass();
        return Model3D_ts1.LjzdkTaiR(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f6rOkeW.getEditableText();
        this.whjgU.getClass();
        return Model3D_ts1.LjzdkTaiR(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
