package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.GLbxZs4l;
import defpackage.Q2uPu3dxP;
import defpackage.TQP7T1A;
import defpackage.fQrfCTWK;
import defpackage.jS1gP9Y;
import defpackage.nJkLoz;
import defpackage.nM0A15;
import defpackage.un0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements Q2uPu3dxP {
    @Override // defpackage.Q2uPu3dxP
    public final List f6rOkeW() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.Q2uPu3dxP
    public final Object whjgU(Context context) {
        Object obj;
        TQP7T1A tqp7t1a = new TQP7T1A(new nM0A15(context, 0));
        tqp7t1a.whjgU = 1;
        if (nJkLoz.QVd7WzeM == null) {
            synchronized (nJkLoz.AAWjF6fH) {
                try {
                    if (nJkLoz.QVd7WzeM == null) {
                        nJkLoz.QVd7WzeM = new nJkLoz(tqp7t1a);
                    }
                } finally {
                }
            }
        }
        un0 v1apS = un0.v1apS(context);
        v1apS.getClass();
        synchronized (un0.wZgCypW) {
            try {
                obj = ((HashMap) v1apS.QVd7WzeM).get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = v1apS.K9OlLG(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        jS1gP9Y HFMOOd6dn = ((fQrfCTWK) obj).HFMOOd6dn();
        HFMOOd6dn.f6rOkeW(new GLbxZs4l(this, HFMOOd6dn));
        return Boolean.TRUE;
    }
}
