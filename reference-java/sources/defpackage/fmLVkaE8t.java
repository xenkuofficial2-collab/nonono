package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final /* synthetic */ class fmLVkaE8t implements DialogInterface.OnKeyListener {
    public final /* synthetic */ int VjuiSz15;

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        switch (this.VjuiSz15) {
            case 0:
                if (i == 4 && keyEvent.getAction() == 1) {
                    dialogInterface.dismiss();
                    break;
                }
                break;
            case 1:
                if (i == 4 && keyEvent.getAction() == 1) {
                    dialogInterface.dismiss();
                    break;
                }
                break;
            default:
                if ((i == 111 || i == 4) && keyEvent.getAction() == 1) {
                    dialogInterface.dismiss();
                    break;
                }
                break;
        }
        return true;
    }
}
