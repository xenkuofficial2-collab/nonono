package com.google.ai.edge.litert;

import defpackage.A8MsDJ;
import defpackage.HZG6iE9;
import defpackage.RHta768t;
import defpackage.Skjdi;
import defpackage.cHVQD;
import defpackage.ml5g8EE;
import defpackage.s6jImW7A;
import defpackage.umLoksz;
import defpackage.xd5R7wH;
import org.mozilla.javascript.Token;

@A8MsDJ(c = "com.google.ai.edge.litert.ModelProvider$downloadFuture$1", f = "ModelProvider.kt", l = {Token.GETVAR}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
public final class ModelProvider$downloadFuture$1 extends ml5g8EE implements HZG6iE9 {
    int label;
    final /* synthetic */ ModelProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelProvider$downloadFuture$1(ModelProvider modelProvider, Skjdi skjdi) {
        super(2, skjdi);
        this.this$0 = modelProvider;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ModelProvider$downloadFuture$1(this.this$0, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(umLoksz umloksz, Skjdi skjdi) {
        return ((ModelProvider$downloadFuture$1) create(umloksz, skjdi)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            s6jImW7A.rGxYDgGQl(obj);
            ModelProvider modelProvider = this.this$0;
            this.label = 1;
            Object download = modelProvider.download(this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (download == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s6jImW7A.rGxYDgGQl(obj);
        }
        return null;
    }
}
