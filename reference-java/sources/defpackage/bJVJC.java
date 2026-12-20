package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public class bJVJC extends k2Zk9MS {
    public bJVJC(UI_E9psu e9psu, WindowInsets windowInsets) {
        super(e9psu, windowInsets);
    }

    @Override // defpackage.UI_egEfn
    public uTDg3VOkA UgSSdblux() {
        DisplayCutout displayCutout;
        displayCutout = this.ezDzCv6.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new uTDg3VOkA(displayCutout);
    }

    @Override // defpackage.UI_QhRbb7, defpackage.UI_egEfn
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bJVJC)) {
            return false;
        }
        bJVJC bjvjc = (bJVJC) obj;
        return Objects.equals(this.ezDzCv6, bjvjc.ezDzCv6) && Objects.equals(this.HFMOOd6dn, bjvjc.HFMOOd6dn);
    }

    @Override // defpackage.UI_egEfn
    public UI_E9psu f6rOkeW() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.ezDzCv6.consumeDisplayCutout();
        return UI_E9psu.ezDzCv6(consumeDisplayCutout, null);
    }

    @Override // defpackage.UI_egEfn
    public int hashCode() {
        return this.ezDzCv6.hashCode();
    }

    public bJVJC(UI_E9psu e9psu, bJVJC bjvjc) {
        super(e9psu, bjvjc);
    }
}
