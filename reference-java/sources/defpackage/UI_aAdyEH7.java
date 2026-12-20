package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public final class UI_aAdyEH7 implements TextWatcher {
    public final /* synthetic */ Activity GNJJJSAf;
    public final /* synthetic */ FrameLayout VjuiSz15;

    public UI_aAdyEH7(FrameLayout frameLayout, Activity activity) {
        this.VjuiSz15 = frameLayout;
        this.GNJJJSAf = activity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String str;
        String obj;
        Dialog dialog = UI_jTFKwsnk9.VjuiSz15;
        if (charSequence == null || (obj = charSequence.toString()) == null || (str = DtCPkAhvHS.YlnM712G(obj).toString()) == null) {
            str = "";
        }
        UI_jTFKwsnk9.GKq38MfC = str;
        this.VjuiSz15.setVisibility(str.length() == 0 ? 8 : 0);
        UI_jTFKwsnk9.GNJJJSAf(this.GNJJJSAf);
    }
}
