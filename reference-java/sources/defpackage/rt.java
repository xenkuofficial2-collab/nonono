package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class rt implements Runnable {
    public final WeakReference AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ rt(m20 m20Var, int i) {
        this.ADIKda = i;
        switch (i) {
            case 2:
                this.AAWjF6fH = new WeakReference(m20Var);
                break;
            default:
                this.AAWjF6fH = new WeakReference(m20Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        WeakReference weakReference = this.AAWjF6fH;
        switch (i) {
            case 0:
                Graphics_st stVar = (Graphics_st) weakReference.get();
                if (stVar != null) {
                    stVar.jFnKp();
                    break;
                }
                break;
            case 1:
                m20 m20Var = (m20) weakReference.get();
                if (m20Var != null) {
                    m20Var.jjkMY231E(un.K9OlLG);
                    break;
                }
                break;
            default:
                m20 m20Var2 = (m20) weakReference.get();
                if (m20Var2 != null) {
                    m20Var2.jjkMY231E(MLInfer_cn.K9OlLG);
                    break;
                }
                break;
        }
    }

    public rt(Graphics_st stVar) {
        this.ADIKda = 0;
        this.AAWjF6fH = new WeakReference(stVar);
    }
}
