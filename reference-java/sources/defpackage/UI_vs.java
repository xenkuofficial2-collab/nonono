package defpackage;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes2.dex */
public final class UI_vs extends xq {
    public yIlOmt ETXmI;
    public boolean LyrUgTu;
    public final Graphics_ir QVd7WzeM;
    public int wZgCypW;
    public Graphics_cr yzolvGg;

    public UI_vs(Context context, Graphics_ir irVar) {
        super(context);
        this.wZgCypW = 1;
        this.LyrUgTu = false;
        this.QVd7WzeM = irVar;
        irVar.f6rOkeW(this);
    }

    @Override // defpackage.xq
    public final void AAWjF6fH(Graphics_cr crVar) {
        this.yzolvGg = crVar;
    }

    @Override // defpackage.xq
    public final String ADIKda() {
        return "ImmersivePlayer";
    }

    @Override // defpackage.xq
    public final void ETXmI() {
        s90.f6rOkeW("AdImmersivePlayerView stop");
        yIlOmt yilomt = this.ETXmI;
        if (yilomt != null) {
            yilomt.f6rOkeW.set(false);
            this.ETXmI = null;
            JDp16(1);
        }
        this.QVd7WzeM.whjgU();
    }

    public final void JDp16(int i) {
        jr jrVar = this.AAWjF6fH;
        Graphics_ir irVar = this.QVd7WzeM;
        if (i == 4) {
            irVar.ul9uLJUM();
            jrVar.ul9uLJUM = true;
            jrVar.f6rOkeW();
        } else if (this.wZgCypW == 4) {
            irVar.yzolvGg = false;
            jrVar.ul9uLJUM = false;
            jrVar.f6rOkeW();
        }
        this.wZgCypW = i;
    }

    @Override // defpackage.xq
    public final int K9OlLG() {
        return 0;
    }

    @Override // defpackage.xq
    public final long LjzdkTaiR() {
        return 0L;
    }

    @Override // defpackage.xq
    public final void LyrUgTu() {
        s90.f6rOkeW("AdImmersivePlayerView pause");
        if (wDcZsq() && this.ETXmI.f6rOkeW.get()) {
            this.ETXmI.f6rOkeW.set(false);
            JDp16(5);
            UI_d22.ETXmI.post(new us(this, 1));
        }
    }

    @Override // defpackage.xq
    public final long O6GpiiET() {
        return 0L;
    }

    @Override // defpackage.xq
    public final void QVd7WzeM(String str) {
        if (str != null) {
            Uri.parse(str).toString();
            this.ETXmI = new yIlOmt();
            JDp16(3);
            UI_d22.ETXmI.post(new us(this, 2));
        }
    }

    @Override // defpackage.xq
    public final void VqSO4Lt(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("AdImmersivePlayerView seek ");
        sb.append(i);
        s90.f6rOkeW(sb.toString());
    }

    @Override // defpackage.xq
    public final int kYyJL6z() {
        return wDcZsq() ? 0 : -1;
    }

    @Override // defpackage.xq
    public final void qLct9R1Ik(float f, float f2) {
    }

    @Override // defpackage.xq
    public final int rGxYDgGQl() {
        return 0;
    }

    @Override // defpackage.xq
    public final int rj2oTU() {
        return 0;
    }

    @Override // android.view.View
    public final String toString() {
        String name = UI_vs.class.getName();
        String hexString = Integer.toHexString(hashCode());
        return lwH0w.LyrUgTu(name, "@", hexString, new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()));
    }

    @Override // defpackage.xq
    public final void u7AVZt5() {
        if (this.ETXmI != null) {
            this.AAWjF6fH.getClass();
        }
    }

    @Override // defpackage.xq
    public final long v1apS() {
        return 0L;
    }

    public final boolean wDcZsq() {
        int i = this.wZgCypW;
        return (i == 1 || i == 2 || this.ETXmI == null) ? false : true;
    }

    @Override // defpackage.xq
    public final int wZgCypW() {
        return wDcZsq() ? 0 : -1;
    }

    @Override // defpackage.xq
    public final void yzolvGg() {
        s90.f6rOkeW("AdImmersivePlayerView play");
        if (wDcZsq()) {
            this.ETXmI.f6rOkeW.set(true);
            JDp16(4);
            this.ADIKda.ezDzCv6 = true;
            UI_d22.ETXmI.post(new us(this, 0));
        }
    }
}
