package defpackage;

import android.os.RemoteException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class vb0 extends XG8Hc3yZ9 {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public Object QVd7WzeM;

    public vb0(UI_B85RScQ1 b85RScQ1) {
        this.ADIKda = 1;
        this.ETXmI = b85RScQ1;
        this.AAWjF6fH = new Object();
    }

    @Override // defpackage.XG8Hc3yZ9
    public void UgSSdblux() {
        switch (this.ADIKda) {
            case 1:
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.UgSSdblux();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void ezDzCv6(O2U4fKawy o2U4fKawy) {
        switch (this.ADIKda) {
            case 0:
                ((UI_zb0) this.ETXmI).RWmEqU2p(UI_zb0.kcz1d(o2U4fKawy));
                return;
            default:
                UI_B85RScQ1 b85RScQ1 = (UI_B85RScQ1) this.ETXmI;
                FvmIop fvmIop = (FvmIop) b85RScQ1.ul9uLJUM;
                mi miVar = (mi) b85RScQ1.AAWjF6fH;
                x90 x90Var = null;
                if (miVar != null) {
                    try {
                        x90Var = miVar.EdgpIq();
                    } catch (RemoteException e) {
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    }
                }
                fvmIop.f6rOkeW(x90Var);
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.ezDzCv6(o2U4fKawy);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public final void l844Z() {
        switch (this.ADIKda) {
            case 0:
                ((UI_zb0) this.ETXmI).kwUGX((UI_KnTaQbWEN) this.QVd7WzeM, (String) this.AAWjF6fH);
                return;
            default:
                UI_B85RScQ1 b85RScQ1 = (UI_B85RScQ1) this.ETXmI;
                FvmIop fvmIop = (FvmIop) b85RScQ1.ul9uLJUM;
                mi miVar = (mi) b85RScQ1.AAWjF6fH;
                x90 x90Var = null;
                if (miVar != null) {
                    try {
                        x90Var = miVar.EdgpIq();
                    } catch (RemoteException e) {
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    }
                }
                fvmIop.f6rOkeW(x90Var);
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.l844Z();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // defpackage.XG8Hc3yZ9, defpackage.HgJy4y4c
    public void qKXwb9() {
        switch (this.ADIKda) {
            case 1:
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.qKXwb9();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public void ul9uLJUM() {
        switch (this.ADIKda) {
            case 1:
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.ul9uLJUM();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.XG8Hc3yZ9
    public void whjgU() {
        switch (this.ADIKda) {
            case 1:
                synchronized (this.AAWjF6fH) {
                    try {
                        XG8Hc3yZ9 xG8Hc3yZ9 = (XG8Hc3yZ9) this.QVd7WzeM;
                        if (xG8Hc3yZ9 != null) {
                            xG8Hc3yZ9.whjgU();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                return;
        }
    }

    public vb0(UI_zb0 zb0Var, String str, UI_KnTaQbWEN knTaQbWEN) {
        this.ADIKda = 0;
        this.AAWjF6fH = str;
        this.QVd7WzeM = knTaQbWEN;
        Objects.requireNonNull(zb0Var);
        this.ETXmI = zb0Var;
    }
}
