package defpackage;

/* loaded from: classes2.dex */
public final class br implements Runnable {
    public final Graphics_cr AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public boolean QVd7WzeM;

    public br(Graphics_cr crVar) {
        this.ADIKda = 2;
        this.QVd7WzeM = false;
        this.AAWjF6fH = crVar;
    }

    public void f6rOkeW() {
        this.QVd7WzeM = true;
        this.AAWjF6fH.whjgU();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Graphics_cr crVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                crVar.ezDzCv6("windowVisibilityChanged", "isVisible", String.valueOf(this.QVd7WzeM));
                break;
            case 1:
                crVar.ezDzCv6("windowFocusChanged", "hasWindowFocus", String.valueOf(this.QVd7WzeM));
                break;
            default:
                if (!this.QVd7WzeM) {
                    crVar.whjgU();
                    oj0 oj0Var = UI_d22.ETXmI;
                    oj0Var.removeCallbacks(this);
                    oj0Var.postDelayed(this, 250L);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ br(Graphics_cr crVar, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = Ads_z;
        this.AAWjF6fH = crVar;
    }
}
