package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class PoseTrack_mbvbSS {
    public static final GYt7G f6rOkeW;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if ((r1 instanceof defpackage.GYt7G) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        r1 = (defpackage.GYt7G) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = null;
     */
    static {
        Object qTFpCLH;
        try {
            ClassLoader classLoader = bjqj4mf.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (annotations[i] instanceof g29xUFQ) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        GYt7G gYt7G = (GYt7G) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
        if (gYt7G == null) {
            gYt7G = new jKCVpB2J(new GLRender_PvFTkx0(9));
        }
        f6rOkeW = gYt7G;
    }
}
