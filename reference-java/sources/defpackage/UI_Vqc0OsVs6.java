package defpackage;

import android.os.RemoteException;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class UI_Vqc0OsVs6 extends FrameLayout {
    public WorkMgr_ODfsaj AAWjF6fH;
    public boolean ADIKda;
    public boolean ETXmI;
    public ImageView.ScaleType QVd7WzeM;
    public GLRender_qv0 yzolvGg;

    public Wkhwdzct getMediaContent() {
        return null;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        this.ETXmI = true;
        this.QVd7WzeM = scaleType;
        GLRender_qv0 qv0Var = this.yzolvGg;
        if (qv0Var != null) {
            qv0Var.v1apS(scaleType);
        }
    }

    public void setMediaContent(Wkhwdzct wkhwdzct) {
        boolean ABtCvv;
        this.ADIKda = true;
        WorkMgr_ODfsaj oDfsaj = this.AAWjF6fH;
        if (oDfsaj != null) {
            oDfsaj.mo4f6rOkeW();
        }
        if (wkhwdzct == null) {
            return;
        }
        try {
            sf ul9uLJUM = wkhwdzct.ul9uLJUM();
            if (ul9uLJUM != null) {
                if (!wkhwdzct.l844Z()) {
                    if (wkhwdzct.f6rOkeW()) {
                        ABtCvv = ul9uLJUM.ABtCvv(new Pb4JcqXq(this));
                    }
                    removeAllViews();
                }
                ABtCvv = ul9uLJUM.tDwmhV29(new Pb4JcqXq(this));
                if (ABtCvv) {
                    return;
                }
                removeAllViews();
            }
        } catch (RemoteException unused) {
            removeAllViews();
            s90.l844Z();
        }
    }
}
