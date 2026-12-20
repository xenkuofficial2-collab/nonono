package defpackage;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class UI_tS70NomW extends wyF7IHVMV implements Runnable {
    public final WeakReference AAWjF6fH;
    public final WeakReference ADIKda;

    public UI_tS70NomW(Graphics_x1Zv2n5 x1zv2n5, snINMxO sninmxo) {
        this.ADIKda = new WeakReference(x1zv2n5);
        this.AAWjF6fH = new WeakReference(sninmxo);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.ADIKda.get();
        InputFilter inputFilter = (InputFilter) this.AAWjF6fH.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    nJkLoz f6rOkeW = nJkLoz.f6rOkeW();
                    if (text == null) {
                        length = 0;
                    } else {
                        f6rOkeW.getClass();
                        length = text.length();
                    }
                    CharSequence HFMOOd6dn = f6rOkeW.HFMOOd6dn(text, 0, length, 0);
                    if (text == HFMOOd6dn) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(HFMOOd6dn);
                    int selectionEnd = Selection.getSelectionEnd(HFMOOd6dn);
                    textView.setText(HFMOOd6dn);
                    if (HFMOOd6dn instanceof Spannable) {
                        Spannable spannable = (Spannable) HFMOOd6dn;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // defpackage.wyF7IHVMV
    public final void whjgU() {
        Handler handler;
        TextView textView = (TextView) this.ADIKda.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
