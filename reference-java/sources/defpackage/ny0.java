package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class ny0 extends sy0 {
    public final Context HFMOOd6dn;
    public final /* synthetic */ int UgSSdblux;
    public final Map pCMOplmOO;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ny0(p3 p3Var, dy0 dy0Var, Map map, Context context, f11 f11Var, int i) {
        super("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", p3Var, dy0Var, f11Var.f6rOkeW(Token.VAR));
        this.UgSSdblux = i;
        switch (i) {
            case 1:
                super("vNyRaB4zU49iDzJI9btlnJqCQsi6E6aIS+iXWanlIyAREoli+vP8FFBlQwxQKV4e", "7M9jM0waRvG3HUTqX6pvU9vQVA2SV4G9z9f3c0DPHGQ=", p3Var, dy0Var, f11Var.f6rOkeW(120));
                this.HFMOOd6dn = context;
                this.pCMOplmOO = map;
                break;
            default:
                this.pCMOplmOO = map;
                this.HFMOOd6dn = context;
                break;
        }
    }

    @Override // defpackage.sy0
    public final void f6rOkeW(Method method, p3 p3Var) {
        g4 g4Var;
        switch (this.UgSSdblux) {
            case 0:
                Object invoke = method.invoke("", (InputEvent) this.pCMOplmOO.get("evt"), this.HFMOOd6dn);
                invoke.getClass();
                Object[] objArr = (Object[]) invoke;
                s3 nccOKIk2y = t3.nccOKIk2y();
                long longValue = ((Long) objArr[0]).longValue();
                nccOKIk2y.whjgU();
                ((t3) nccOKIk2y.AAWjF6fH).efpUr(longValue);
                int ul9uLJUM = cJndfciT.ul9uLJUM(((Long) objArr[1]).intValue());
                if (ul9uLJUM == 0) {
                    throw null;
                }
                nccOKIk2y.whjgU();
                ((t3) nccOKIk2y.AAWjF6fH).wG8XtF(ul9uLJUM);
                int ul9uLJUM2 = cJndfciT.ul9uLJUM(((Long) objArr[2]).intValue());
                if (ul9uLJUM2 == 0) {
                    throw null;
                }
                nccOKIk2y.whjgU();
                ((t3) nccOKIk2y.AAWjF6fH).YjE2wtb2(ul9uLJUM2);
                synchronized (p3Var) {
                    t3 t3Var = (t3) nccOKIk2y.ezDzCv6();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).vMWSEP5G(t3Var);
                }
                return;
            default:
                Long l = -1L;
                try {
                    if (Build.VERSION.SDK_INT >= 30) {
                        Long l2 = (Long) method.invoke("", this.HFMOOd6dn);
                        if (l2 == null) {
                            throw null;
                        }
                        l = l2;
                    } else {
                        h2YQEP h2yqep = (h2YQEP) this.pCMOplmOO.get("gs");
                        if (h2yqep != null && h2yqep.isDone() && (g4Var = (g4) h2yqep.get()) != null) {
                            l = Long.valueOf(g4Var.KGq6Kc274());
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
                synchronized (p3Var) {
                    long longValue2 = l.longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).M2b6zB(longValue2);
                }
                return;
        }
    }
}
