package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class ac0 implements Handler.Callback {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ ac0(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.ADIKda) {
            case 0:
                kc0 kc0Var = (kc0) this.AAWjF6fH;
                qa0 qa0Var = kc0Var.ezDzCv6;
                qa0Var.getClass();
                Iterator it = kc0Var.ul9uLJUM.iterator();
                while (it.hasNext()) {
                    cb0 cb0Var = (cb0) it.next();
                    if (!cb0Var.ul9uLJUM && cb0Var.ezDzCv6) {
                        e22 u7AVZt5 = cb0Var.whjgU.u7AVZt5();
                        cb0Var.whjgU = new GLRender_NOXDWhz(11);
                        cb0Var.ezDzCv6 = false;
                        qa0Var.f6rOkeW(cb0Var.f6rOkeW, u7AVZt5);
                    }
                    rm0 rm0Var = kc0Var.whjgU;
                    rm0Var.getClass();
                    if (rm0Var.f6rOkeW.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 1:
                MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) this.AAWjF6fH;
                int i = message.what;
                if (i == 1) {
                    ((MLInfer_ck0) ujaf4f.wZgCypW).f6rOkeW();
                    return true;
                }
                if (i == 2) {
                    ((MLInfer_sk0) ujaf4f.K9OlLG).f6rOkeW();
                    return true;
                }
                if (i == 3) {
                    ((MLInfer_dl0) ujaf4f.VqSO4Lt).f6rOkeW();
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                ((MLInfer_jl0) ujaf4f.qLct9R1Ik).f6rOkeW();
                return true;
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    e02 e02Var = (e02) this.AAWjF6fH;
                    synchronized (e02Var.f6rOkeW) {
                        try {
                            ay1 ay1Var = (ay1) message.obj;
                            az1 az1Var = (az1) e02Var.f6rOkeW.get(ay1Var);
                            if (az1Var != null && az1Var.f6rOkeW.isEmpty()) {
                                if (az1Var.ezDzCv6) {
                                    ay1 ay1Var2 = az1Var.l844Z;
                                    e02 e02Var2 = az1Var.HFMOOd6dn;
                                    e02Var2.ezDzCv6.removeMessages(1, ay1Var2);
                                    e02Var2.ul9uLJUM.wZgCypW(e02Var2.whjgU, az1Var);
                                    az1Var.ezDzCv6 = false;
                                    az1Var.whjgU = 2;
                                }
                                e02Var.f6rOkeW.remove(ay1Var);
                            }
                        } finally {
                        }
                    }
                    return true;
                }
                if (i2 != 1) {
                    return false;
                }
                e02 e02Var3 = (e02) this.AAWjF6fH;
                synchronized (e02Var3.f6rOkeW) {
                    try {
                        ay1 ay1Var3 = (ay1) message.obj;
                        az1 az1Var2 = (az1) e02Var3.f6rOkeW.get(ay1Var3);
                        if (az1Var2 != null && az1Var2.whjgU == 3) {
                            new StringBuilder(String.valueOf(ay1Var3).length() + 47);
                            new Exception();
                            ComponentName componentName = az1Var2.UgSSdblux;
                            if (componentName == null) {
                                ay1Var3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = ay1Var3.whjgU;
                                GLRender_Nah0nt.rj2oTU(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            az1Var2.onServiceDisconnected(componentName);
                        }
                    } finally {
                    }
                }
                return true;
        }
    }
}
