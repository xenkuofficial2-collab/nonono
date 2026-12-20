package defpackage;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class de0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ UI_qPOQV9uC ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Graphics_he0 whjgU;

    public /* synthetic */ de0(Graphics_he0 he0Var, UI_qPOQV9uC qpoqv9uc, int i) {
        this.f6rOkeW = i;
        this.whjgU = he0Var;
        this.ezDzCv6 = qpoqv9uc;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6rOkeW;
        UI_qPOQV9uC qpoqv9uc = this.ezDzCv6;
        Graphics_he0 he0Var = this.whjgU;
        switch (i2) {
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
