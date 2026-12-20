package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public enum v4 {
    RESPONSE_CODE_UNSPECIFIED(-999),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_TIMEOUT(-3),
    /* JADX INFO: Fake field, exist only in values array */
    FEATURE_NOT_SUPPORTED(-2),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_DISCONNECTED(-1),
    /* JADX INFO: Fake field, exist only in values array */
    OK(0),
    /* JADX INFO: Fake field, exist only in values array */
    USER_CANCELED(1),
    /* JADX INFO: Fake field, exist only in values array */
    SERVICE_UNAVAILABLE(2),
    /* JADX INFO: Fake field, exist only in values array */
    BILLING_UNAVAILABLE(3),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_UNAVAILABLE(4),
    /* JADX INFO: Fake field, exist only in values array */
    DEVELOPER_ERROR(5),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_ALREADY_OWNED(7),
    /* JADX INFO: Fake field, exist only in values array */
    ITEM_NOT_OWNED(8),
    /* JADX INFO: Fake field, exist only in values array */
    EXPIRED_OFFER_TOKEN(11),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERROR(12);

    public static final fu QVd7WzeM;
    public final int ADIKda;

    static {
        WorkMgr_w0 w0Var = new WorkMgr_w0((char) 0, 21);
        w0Var.QVd7WzeM = new Object[8];
        w0Var.AAWjF6fH = 0;
        for (v4 v4Var : values()) {
            Integer valueOf = Integer.valueOf(v4Var.ADIKda);
            int i = w0Var.AAWjF6fH + 1;
            Object[] objArr = (Object[]) w0Var.QVd7WzeM;
            int length = objArr.length;
            int i2 = i + i;
            if (i2 > length) {
                w0Var.QVd7WzeM = Arrays.copyOf(objArr, EffectDef_GrA1D9F.VqSO4Lt(length, i2));
            }
            Object[] objArr2 = (Object[]) w0Var.QVd7WzeM;
            int i3 = w0Var.AAWjF6fH;
            int i4 = i3 + i3;
            objArr2[i4] = valueOf;
            objArr2[i4 + 1] = v4Var;
            w0Var.AAWjF6fH = i3 + 1;
        }
        an anVar = (an) w0Var.ETXmI;
        if (anVar != null) {
            throw anVar.f6rOkeW();
        }
        fu f6rOkeW = fu.f6rOkeW(w0Var.AAWjF6fH, (Object[]) w0Var.QVd7WzeM, w0Var);
        an anVar2 = (an) w0Var.ETXmI;
        if (anVar2 != null) {
            throw anVar2.f6rOkeW();
        }
        QVd7WzeM = f6rOkeW;
    }

    v4(int i) {
        this.ADIKda = i;
    }
}
