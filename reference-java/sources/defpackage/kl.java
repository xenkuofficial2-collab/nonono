package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class kl implements Runnable {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ kl(Object obj, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = Ads_z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        boolean Ads_z = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                ((UI_ll) obj).qLct9R1Ik(Ads_z);
                break;
            case 1:
                UI_o50 o50Var = (UI_o50) obj;
                UI_r60 r60Var = o50Var.LjzdkTaiR;
                if (r60Var != null) {
                    o50Var.LyrUgTu.yzolvGg(null, r60Var.VyNX2(), o50Var.LjzdkTaiR.HFMOOd6dn(), o50Var.LjzdkTaiR.AAWjF6fH(), this.AAWjF6fH, o50Var.QVd7WzeM(), 0);
                    break;
                } else {
                    int i2 = s90.whjgU;
                    s90.ezDzCv6("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                    break;
                }
            case 2:
                ((ns1) obj).ul9uLJUM(Ads_z, false);
                break;
            case 3:
                UI_du1 du1Var = (UI_du1) obj;
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    UI_du1.K9OlLG(du1Var.qLct9R1Ik, du1Var.rGxYDgGQl, Ads_z, du1Var.O6GpiiET).QVd7WzeM();
                    break;
                } catch (NullPointerException e) {
                    du1Var.K9OlLG.ezDzCv6(2027, System.currentTimeMillis() - currentTimeMillis, e);
                    return;
                }
            default:
                c62 c62Var = (c62) obj;
                c62Var.getClass();
                String str = to0.f6rOkeW;
                MLInfer_gw1 gw1Var = ((su1) c62Var.whjgU).ADIKda;
                if (gw1Var.Je7HgT != Ads_z) {
                    gw1Var.Je7HgT = Ads_z;
                    kc0 kc0Var = gw1Var.O6GpiiET;
                    kc0Var.ezDzCv6(23, new xa1(Ads_z));
                    kc0Var.ul9uLJUM();
                    break;
                }
                break;
        }
    }
}
