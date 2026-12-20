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

@A8MsDJ(c = "com.google.ai.edge.litert.ModelSelector$selectModelFuture$1", f = "ModelProvider.kt", l = {Token.TO_DOUBLE}, m = "invokeSuspend", v = 2)
/* loaded from: classes.dex */
public final class ModelSelector$selectModelFuture$1 extends ml5g8EE implements HZG6iE9 {
    final /* synthetic */ Environment $env;
    int label;
    final /* synthetic */ ModelSelector this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelSelector$selectModelFuture$1(ModelSelector modelSelector, Environment environment, Skjdi skjdi) {
        super(2, skjdi);
        this.this$0 = modelSelector;
        this.$env = environment;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ModelSelector$selectModelFuture$1(this.this$0, this.$env, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(umLoksz umloksz, Skjdi skjdi) {
        return ((ModelSelector$selectModelFuture$1) create(umloksz, skjdi)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                s6jImW7A.rGxYDgGQl(obj);
                return obj;
            }
            xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s6jImW7A.rGxYDgGQl(obj);
        ModelSelector modelSelector = this.this$0;
        Environment environment = this.$env;
        this.label = 1;
        Object selectModel = modelSelector.selectModel(environment, this);
        cHVQD chvqd = cHVQD.ADIKda;
        return selectModel == chvqd ? chvqd : selectModel;
    }
}
