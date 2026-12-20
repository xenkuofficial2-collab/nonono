package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class DAsQN2x {
    public static QUxeB8i f6rOkeW(String str) {
        Object obj;
        str.getClass();
        Iterator<E> it = QUxeB8i.whjgU().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (EffectDef_kpF3wsvz.efpUr(((QUxeB8i) obj).ezDzCv6(), str)) {
                break;
            }
        }
        QUxeB8i qUxeB8i = (QUxeB8i) obj;
        return qUxeB8i == null ? QUxeB8i.FULL : qUxeB8i;
    }
}
