package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public class UI_egEfn {
    public static final UI_E9psu whjgU;
    public final UI_E9psu f6rOkeW;

    static {
        int i = Build.VERSION.SDK_INT;
        whjgU = (i >= 30 ? new s6YRazx() : i >= 29 ? new URTN6() : new KDRt1S()).whjgU().f6rOkeW.f6rOkeW().f6rOkeW.whjgU().f6rOkeW.ezDzCv6();
    }

    public UI_egEfn(UI_E9psu e9psu) {
        this.f6rOkeW = e9psu;
    }

    public SZfC1kKe AAWjF6fH() {
        return SZfC1kKe.l844Z;
    }

    public SZfC1kKe ADIKda() {
        return ETXmI();
    }

    public SZfC1kKe ETXmI() {
        return SZfC1kKe.l844Z;
    }

    public SZfC1kKe HFMOOd6dn(int i) {
        return SZfC1kKe.l844Z;
    }

    public boolean K9OlLG() {
        return false;
    }

    public UI_E9psu LyrUgTu(int i, int i2, int i3, int i4) {
        return whjgU;
    }

    public void O6GpiiET(SZfC1kKe sZfC1kKe) {
    }

    public SZfC1kKe QVd7WzeM() {
        return ETXmI();
    }

    public uTDg3VOkA UgSSdblux() {
        return null;
    }

    public boolean VqSO4Lt(int i) {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UI_egEfn)) {
            return false;
        }
        UI_egEfn egefn = (UI_egEfn) obj;
        return K9OlLG() == egefn.K9OlLG() && wZgCypW() == egefn.wZgCypW() && Objects.equals(ETXmI(), egefn.ETXmI()) && Objects.equals(AAWjF6fH(), egefn.AAWjF6fH()) && Objects.equals(UgSSdblux(), egefn.UgSSdblux());
    }

    public UI_E9psu ezDzCv6() {
        return this.f6rOkeW;
    }

    public UI_E9psu f6rOkeW() {
        return this.f6rOkeW;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(K9OlLG()), Boolean.valueOf(wZgCypW()), ETXmI(), AAWjF6fH(), UgSSdblux());
    }

    public void l844Z(UI_E9psu e9psu) {
    }

    public SZfC1kKe pCMOplmOO(int i) {
        if ((i & 8) == 0) {
            return SZfC1kKe.l844Z;
        }
        Analytics_hLre3N.wZgCypW("Unable to query the maximum insets for IME");
        return null;
    }

    public void qLct9R1Ik(SZfC1kKe[] sZfC1kKeArr) {
    }

    public void rGxYDgGQl(UI_E9psu e9psu) {
    }

    public void rj2oTU(SZfC1kKe sZfC1kKe) {
    }

    public void ul9uLJUM(View view) {
    }

    public boolean wZgCypW() {
        return false;
    }

    public UI_E9psu whjgU() {
        return this.f6rOkeW;
    }

    public SZfC1kKe yzolvGg() {
        return ETXmI();
    }
}
