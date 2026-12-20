package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class jy0 extends sy0 {
    public final long AAWjF6fH;
    public final f11 ADIKda;
    public final Context HFMOOd6dn;
    public final long QVd7WzeM;
    public final Map UgSSdblux;
    public final iw0 pCMOplmOO;

    public jy0(p3 p3Var, dy0 dy0Var, Map map, Context context, iw0 iw0Var, zv0 zv0Var, f11 f11Var) {
        super("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", p3Var, dy0Var, f11Var.f6rOkeW(Token.FUNCTION));
        this.HFMOOd6dn = context;
        this.UgSSdblux = map;
        this.pCMOplmOO = iw0Var;
        this.ADIKda = f11Var;
        this.AAWjF6fH = zv0Var.QsFrG();
        this.QVd7WzeM = zv0Var.CaRhJh1();
    }

    @Override // defpackage.sy0
    public final void f6rOkeW(Method method, p3 p3Var) {
        String str;
        g4 g4Var;
        Object[] objArr = (Object[]) method.invoke("", this.HFMOOd6dn, Integer.valueOf(this.pCMOplmOO.ordinal()));
        objArr.getClass();
        String str2 = "E";
        try {
            h2YQEP h2yqep = (h2YQEP) this.UgSSdblux.get("gs");
            if (h2yqep != null && ((Build.VERSION.SDK_INT < 31 || h2yqep.isDone()) && (g4Var = (g4) h2yqep.get(this.AAWjF6fH, TimeUnit.MILLISECONDS)) != null && g4Var.Kw4VCW3().length() > 1)) {
                str2 = g4Var.Kw4VCW3();
            }
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (TimeoutException unused3) {
            this.ADIKda.whjgU(Token.CATCH);
        }
        if (str2.equals("E")) {
            try {
                h2YQEP h2yqep2 = (h2YQEP) this.UgSSdblux.get("ai");
                if (h2yqep2 != null) {
                    String str3 = (String) h2yqep2.get(this.QVd7WzeM, TimeUnit.MILLISECONDS);
                    if (!PoseTrack_m6rBuRHqC.Nz1TwXGk(str3)) {
                        str2 = str3;
                    }
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.ADIKda.whjgU(Token.FINALLY);
            }
        }
        Boolean bool = (Boolean) objArr[5];
        Long l = (Long) objArr[6];
        synchronized (p3Var) {
            try {
                Object obj = objArr[4];
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    str = Base64.encodeToString(d61.UgSSdblux.UgSSdblux().HFMOOd6dn(bArr.length, bArr).getBytes(StandardCharsets.UTF_8), 11);
                } else {
                    str = (String) obj;
                }
                long longValue = ((Long) objArr[0]).longValue();
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).lfEweIeJ(longValue);
                String str4 = (String) objArr[1];
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).rDKpR1(str4);
                String str5 = (String) objArr[2];
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).vnhhF08tq(str5);
                String str6 = (String) objArr[3];
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).udFZ2CUi(str6);
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).wG8XtF(str);
                p3Var.whjgU();
                ((g4) p3Var.AAWjF6fH).efpUr(str2);
                if (bool != null) {
                    int i = bool.booleanValue() ? 2 : 1;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).RJNeFuOXC(i);
                }
                if (l != null) {
                    int ul9uLJUM = cJndfciT.ul9uLJUM(l.intValue());
                    if (ul9uLJUM == 0) {
                        throw null;
                    }
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).qKXwb9(ul9uLJUM);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
