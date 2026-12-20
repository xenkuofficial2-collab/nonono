package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class VOasB6Cc implements Jz18H, Xaz5EbFQ, ZqhwpIqb {
    public final Object AAWjF6fH;
    public final long ADIKda;
    public final Object ETXmI;
    public final Object K9OlLG;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object wZgCypW;
    public final Object yzolvGg;

    public VOasB6Cc(httcPZQ httcpzq, UXKMcjV uXKMcjV, Object obj, Dr4CJZP dr4CJZP) {
        x9lc2znKX x9lc2znkx = new x9lc2znKX(httcpzq.f6rOkeW);
        this.AAWjF6fH = x9lc2znkx;
        this.QVd7WzeM = uXKMcjV;
        this.ETXmI = obj;
        Dr4CJZP dr4CJZP2 = (Dr4CJZP) uXKMcjV.f6rOkeW.invoke(obj);
        this.LyrUgTu = dr4CJZP2;
        this.wZgCypW = Timeline_lw0.LjzdkTaiR(dr4CJZP);
        dLG4I dlg4i = uXKMcjV.whjgU;
        if (x9lc2znkx.ul9uLJUM == null) {
            x9lc2znkx.ul9uLJUM = dr4CJZP2.ezDzCv6();
        }
        Dr4CJZP dr4CJZP3 = x9lc2znkx.ul9uLJUM;
        if (dr4CJZP3 == null) {
            EffectDef_kpF3wsvz.IlzY9q("targetVector");
            throw null;
        }
        int whjgU = dr4CJZP3.whjgU();
        int i = 0;
        while (true) {
            Dr4CJZP dr4CJZP4 = x9lc2znkx.ul9uLJUM;
            hXeIg6i hxeig6i = x9lc2znkx.f6rOkeW;
            if (i >= whjgU) {
                if (dr4CJZP4 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("targetVector");
                    throw null;
                }
                this.yzolvGg = dlg4i.invoke(dr4CJZP4);
                if (x9lc2znkx.ezDzCv6 == null) {
                    x9lc2znkx.ezDzCv6 = dr4CJZP2.ezDzCv6();
                }
                Dr4CJZP dr4CJZP5 = x9lc2znkx.ezDzCv6;
                if (dr4CJZP5 == null) {
                    EffectDef_kpF3wsvz.IlzY9q("velocityVector");
                    throw null;
                }
                int whjgU2 = dr4CJZP5.whjgU();
                long j = 0;
                for (int i2 = 0; i2 < whjgU2; i2++) {
                    dr4CJZP2.getClass();
                    j = Math.max(j, hxeig6i.rDKpR1(dr4CJZP.f6rOkeW(i2)));
                }
                this.ADIKda = j;
                Dr4CJZP LjzdkTaiR = Timeline_lw0.LjzdkTaiR(((x9lc2znKX) this.AAWjF6fH).f6rOkeW(j, (Dr4CJZP) this.LyrUgTu, dr4CJZP));
                this.K9OlLG = LjzdkTaiR;
                int whjgU3 = LjzdkTaiR.whjgU();
                for (int i3 = 0; i3 < whjgU3; i3++) {
                    Dr4CJZP dr4CJZP6 = (Dr4CJZP) this.K9OlLG;
                    float f6rOkeW = dr4CJZP6.f6rOkeW(i3);
                    float f = ((x9lc2znKX) this.AAWjF6fH).l844Z;
                    dr4CJZP6.l844Z(EffectDef_p54LN8d.j8bBm6Bc(f6rOkeW, -f, f), i3);
                }
                return;
            }
            if (dr4CJZP4 == null) {
                EffectDef_kpF3wsvz.IlzY9q("targetVector");
                throw null;
            }
            dr4CJZP4.l844Z(hxeig6i.BeCsUfuE(dr4CJZP2.f6rOkeW(i), dr4CJZP.f6rOkeW(i)), i);
            i++;
        }
    }

    public void ADIKda(int i, long j, Exception exc) {
        dt0 dt0Var = (dt0) this.K9OlLG;
        if (dt0Var != null) {
            dt0Var.ezDzCv6(i, System.currentTimeMillis() - j, exc);
        }
    }

    @Override // defpackage.Jz18H
    public Object HFMOOd6dn(long j) {
        if (UgSSdblux(j)) {
            return this.yzolvGg;
        }
        dLG4I dlg4i = ((UXKMcjV) this.QVd7WzeM).whjgU;
        x9lc2znKX x9lc2znkx = (x9lc2znKX) this.AAWjF6fH;
        Dr4CJZP dr4CJZP = (Dr4CJZP) this.LyrUgTu;
        Dr4CJZP dr4CJZP2 = (Dr4CJZP) this.wZgCypW;
        if (x9lc2znkx.whjgU == null) {
            x9lc2znkx.whjgU = dr4CJZP.ezDzCv6();
        }
        Dr4CJZP dr4CJZP3 = x9lc2znkx.whjgU;
        if (dr4CJZP3 == null) {
            EffectDef_kpF3wsvz.IlzY9q("valueVector");
            throw null;
        }
        int whjgU = dr4CJZP3.whjgU();
        int i = 0;
        while (true) {
            Dr4CJZP dr4CJZP4 = x9lc2znkx.whjgU;
            if (i >= whjgU) {
                if (dr4CJZP4 != null) {
                    return dlg4i.invoke(dr4CJZP4);
                }
                EffectDef_kpF3wsvz.IlzY9q("valueVector");
                throw null;
            }
            if (dr4CJZP4 == null) {
                EffectDef_kpF3wsvz.IlzY9q("valueVector");
                throw null;
            }
            dr4CJZP4.l844Z(x9lc2znkx.f6rOkeW.ul9uLJUM(dr4CJZP.f6rOkeW(i), dr4CJZP2.f6rOkeW(i), j), i);
            i++;
        }
    }

    @Override // defpackage.Jz18H
    public long ezDzCv6() {
        return this.ADIKda;
    }

    public void f6rOkeW() {
        bu0 bu0Var = (bu0) this.AAWjF6fH;
        if (bu0Var != null) {
            if (bu0Var.HFMOOd6dn() || bu0Var.ul9uLJUM()) {
                bu0Var.wZgCypW();
            }
        }
    }

    @Override // defpackage.Jz18H
    public Dr4CJZP l844Z(long j) {
        return !UgSSdblux(j) ? ((x9lc2znKX) this.AAWjF6fH).f6rOkeW(j, (Dr4CJZP) this.LyrUgTu, (Dr4CJZP) this.wZgCypW) : (Dr4CJZP) this.K9OlLG;
    }

    @Override // defpackage.Xaz5EbFQ
    public void oi1me3gJ() {
        eu0 eu0Var;
        long j = this.ADIKda;
        HandlerThread handlerThread = (HandlerThread) this.wZgCypW;
        try {
            eu0Var = (eu0) ((bu0) this.AAWjF6fH).rGxYDgGQl();
        } catch (DeadObjectException | IllegalStateException unused) {
            eu0Var = null;
        }
        if (eu0Var != null) {
            try {
                gu0 gu0Var = new gu0(1, 1, ((c8) this.yzolvGg).ADIKda, (String) this.QVd7WzeM, (String) this.ETXmI);
                Parcel ZcicS = eu0Var.ZcicS();
                o8.ezDzCv6(ZcicS, gu0Var);
                Parcel ofb4fG = eu0Var.ofb4fG(ZcicS, 3);
                hu0 hu0Var = (hu0) o8.whjgU(ofb4fG, hu0.CREATOR);
                ofb4fG.recycle();
                ADIKda(5011, j, null);
                ((LinkedBlockingQueue) this.LyrUgTu).put(hu0Var);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    @Override // defpackage.Jz18H
    public Object pCMOplmOO() {
        return this.yzolvGg;
    }

    @Override // defpackage.Xaz5EbFQ
    public void rinpGNjq6(int i) {
        try {
            ADIKda(4011, this.ADIKda, null);
            ((LinkedBlockingQueue) this.LyrUgTu).put(new hu0());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.Jz18H
    public UXKMcjV ul9uLJUM() {
        return (UXKMcjV) this.QVd7WzeM;
    }

    @Override // defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        try {
            ADIKda(4012, this.ADIKda, null);
            ((LinkedBlockingQueue) this.LyrUgTu).put(new hu0());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.Jz18H
    public boolean whjgU() {
        return false;
    }

    public VOasB6Cc(Context context, c8 c8Var, String str, String str2, dt0 dt0Var) {
        this.QVd7WzeM = str;
        this.yzolvGg = c8Var;
        this.ETXmI = str2;
        this.K9OlLG = dt0Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.wZgCypW = handlerThread;
        handlerThread.start();
        this.ADIKda = System.currentTimeMillis();
        bu0 bu0Var = new bu0(context, handlerThread.getLooper(), this, this, 19621000);
        this.AAWjF6fH = bu0Var;
        this.LyrUgTu = new LinkedBlockingQueue();
        bu0Var.yzolvGg();
    }
}
