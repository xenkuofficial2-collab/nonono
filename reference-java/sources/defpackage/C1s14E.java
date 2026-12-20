package defpackage;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptableObject;

/* loaded from: classes2.dex */
public final class C1s14E extends ThreadLocal {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ C1s14E(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                Context enterContext = ((nmrKhv7X2) obj).f6rOkeW.enterContext();
                try {
                    enterContext.getClass();
                    ScriptableObject initSafeStandardObjects = enterContext.initSafeStandardObjects(null, false);
                    enterContext.evaluateString(initSafeStandardObjects, nmrKhv7X2.QVd7WzeM, "expression-api", 1, null);
                    initSafeStandardObjects.sealObject();
                    return initSafeStandardObjects;
                } finally {
                    Context.exit();
                }
            default:
                try {
                    gl1 gl1Var = gl1.ezDzCv6;
                    kYvkGUN kyvkgun = (kYvkGUN) obj;
                    Mac mac = (Mac) gl1Var.f6rOkeW.rj2oTU((String) kyvkgun.QVd7WzeM);
                    mac.init((SecretKeySpec) kyvkgun.yzolvGg);
                    return mac;
                } catch (GeneralSecurityException e) {
                    Analytics_BvM6dqV.ADIKda(e);
                    return null;
                }
        }
    }
}
