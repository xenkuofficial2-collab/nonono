package defpackage;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class ee0 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ Graphics_he0 AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ UI_qPOQV9uC QVd7WzeM;

    public /* synthetic */ ee0(Graphics_he0 he0Var, UI_qPOQV9uC qpoqv9uc, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = he0Var;
        this.QVd7WzeM = qpoqv9uc;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
        int i = this.ADIKda;
        UI_qPOQV9uC qpoqv9uc = this.QVd7WzeM;
        Graphics_he0 he0Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                he0Var.yzolvGg.whjgU(he0Var.LyrUgTu);
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_action", "dismiss");
                he0Var.ufnX8BM(he0Var.LyrUgTu, "dialog_click", hashMap);
                if (qpoqv9uc != null) {
                    qpoqv9uc.wZgCypW();
                    break;
                }
                break;
            default:
                he0Var.yzolvGg.whjgU(he0Var.LyrUgTu);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("dialog_action", "dismiss");
                he0Var.ufnX8BM(he0Var.LyrUgTu, "rtsdc", hashMap2);
                if (qpoqv9uc != null) {
                    qpoqv9uc.wZgCypW();
                    break;
                }
                break;
        }
    }
}
