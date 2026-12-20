.class public final LPoseTrack_TvXdT;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LPoseTrack_TvXdT;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LPoseTrack_TvXdT;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LPoseTrack_TvXdT;->f6rOkeW:LPoseTrack_TvXdT;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(LlwFBisL;LPoseTrack_A9wpCYS;I)V
    .locals 22

    move-object/from16 v0, p1

    move-object/from16 v5, p2

    iget v1, v0, LlwFBisL;->HFMOOd6dn:F

    const v2, 0x7f677649

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->tGbU5au(I)LPoseTrack_A9wpCYS;

    invoke-virtual {v5, v0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    const/4 v8, 0x2

    const/4 v9, 0x4

    if-eqz v2, :cond_0

    move v2, v9

    goto :goto_0

    :cond_0
    move v2, v8

    :goto_0
    or-int v10, p3, v2

    and-int/lit8 v2, v10, 0x3

    const/4 v11, 0x0

    if-eq v2, v8, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    move v2, v11

    :goto_1
    and-int/lit8 v3, v10, 0x1

    invoke-virtual {v5, v3, v2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_10

    iget-object v13, v0, LlwFBisL;->ADIKda:LCetqj1k8j;

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-nez v2, :cond_f

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    const v2, 0x7fffffff

    and-int/2addr v1, v2

    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge v1, v2, :cond_f

    invoke-virtual {v5, v13}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    sget-object v14, LFIgRr;->f6rOkeW:Lss1;

    if-nez v1, :cond_2

    if-ne v2, v14, :cond_3

    :cond_2
    new-instance v1, LGEPD1syw;

    invoke-direct {v1, v11, v0}, LGEPD1syw;-><init>(ILjava/lang/Object;)V

    invoke-static {v1}, LEffectDef_lpDEzQ097;->rj2oTU(LOeH2scV0n;)LRYpepIW;

    move-result-object v2

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, Lde0C1i;

    invoke-interface {v2}, Lde0C1i;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LFLGa5;

    iget-wide v1, v1, LFLGa5;->f6rOkeW:J

    sget-object v3, LL3RpaCgi;->QVd7WzeM:LL3RpaCgi;

    invoke-static {v3, v5}, LEffectDef_t4;->BeCsUfuE(LL3RpaCgi;LPoseTrack_A9wpCYS;)LxrwK4I;

    move-result-object v3

    const/4 v6, 0x0

    const/16 v7, 0xc

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, LfEI4tqi;->f6rOkeW(JLxrwK4I;Ljava/lang/String;LPoseTrack_A9wpCYS;II)Lde0C1i;

    move-result-object v1

    new-instance v2, LPoseTrack_hMEUaPL4p;

    invoke-direct {v2, v8, v0}, LPoseTrack_hMEUaPL4p;-><init>(ILjava/lang/Object;)V

    const v3, -0x62e0c0ee

    invoke-static {v3, v2, v5}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v16

    const v2, 0x292236d1

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    invoke-virtual {v5, v11}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    iget-object v2, v0, LlwFBisL;->f6rOkeW:LxxxBs8;

    sget-object v3, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-interface {v2, v3}, LxxxBs8;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v2

    invoke-virtual {v5, v1}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_4

    if-ne v6, v14, :cond_5

    :cond_4
    new-instance v6, LzoMsT;

    invoke-direct {v6, v1, v11}, LzoMsT;-><init>(Lde0C1i;I)V

    invoke-virtual {v5, v6}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_5
    check-cast v6, LdLG4I;

    invoke-static {v2, v6}, Landroidx/compose/ui/draw/X5PRUel;->f6rOkeW(LxxxBs8;LdLG4I;)LxxxBs8;

    move-result-object v1

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v14, :cond_6

    new-instance v2, LPoseTrack_ySJ5HDW;

    const/16 v4, 0x16

    invoke-direct {v2, v4}, LPoseTrack_ySJ5HDW;-><init>(I)V

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_6
    check-cast v2, LdLG4I;

    invoke-static {v1, v11, v2}, LPoseTrack_JJERC;->f6rOkeW(LxxxBs8;ZLdLG4I;)LxxxBs8;

    move-result-object v1

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v14, :cond_7

    sget-object v2, LPoseTrack_yxnojMprx;->ezDzCv6:LPoseTrack_yxnojMprx;

    invoke-virtual {v5, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_7
    check-cast v2, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    sget-object v4, LRHta768t;->f6rOkeW:LRHta768t;

    invoke-static {v1, v4, v2}, LPoseTrack_xSvDYbMr;->f6rOkeW(LxxxBs8;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LxxxBs8;

    move-result-object v1

    sget-object v2, LDepthMeshTextureRenderer;->QVd7WzeM:LdJrprtRJ;

    invoke-static {v2, v11}, Lwu3fxQOM;->ul9uLJUM(LnLLrn971;Z)LBrWb7v;

    move-result-object v2

    invoke-static {v5}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v4

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v6

    invoke-static {v5, v1}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v1

    sget-object v7, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v8, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v8, :cond_8

    invoke-virtual {v5, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_8
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    sget-object v7, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v7, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v2, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v2, v6}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v2, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v6, v5, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v6, :cond_9

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_a

    :cond_9
    invoke-static {v4, v5, v4, v2}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_a
    sget-object v2, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v5, v2, v1}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-object v1, v0, LlwFBisL;->pCMOplmOO:Lq5Ppg;

    invoke-static {v3, v1}, LEffectDef_vg0;->bZnQgG(LxxxBs8;Lq5Ppg;)LxxxBs8;

    move-result-object v1

    invoke-static {v1}, LEffectDef_dw;->u7AVZt5(LxxxBs8;)LxxxBs8;

    move-result-object v1

    sget-object v2, LPoseTrack_Ir5T3y1;->f6rOkeW:LjtMa5;

    and-int/lit8 v2, v10, 0xe

    if-ne v2, v9, :cond_b

    const/4 v2, 0x1

    goto :goto_3

    :cond_b
    move v2, v11

    :goto_3
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_c

    if-ne v3, v14, :cond_d

    :cond_c
    new-instance v3, LbusnNjD2r;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v5, v3}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_d
    move-object v2, v3

    check-cast v2, LCpvQWUjo8;

    iget-wide v3, v13, LCetqj1k8j;->ezDzCv6:J

    iget-wide v6, v13, LCetqj1k8j;->ul9uLJUM:J

    iget-wide v9, v13, LCetqj1k8j;->l844Z:J

    iget-wide v12, v13, LCetqj1k8j;->UgSSdblux:J

    iget-object v15, v0, LlwFBisL;->whjgU:LPoseTrack_I5TUgJER;

    move-wide/from16 v17, v6

    move-wide v7, v12

    const/4 v6, 0x1

    iget-object v12, v0, LlwFBisL;->ezDzCv6:Lk9aSAXlAz;

    iget-object v13, v0, LlwFBisL;->ul9uLJUM:Lk9aSAXlAz;

    move-object/from16 v19, v15

    iget-object v15, v0, LlwFBisL;->l844Z:LPoseTrack_I5TUgJER;

    iget v6, v0, LlwFBisL;->HFMOOd6dn:F

    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v14, :cond_e

    new-instance v11, Lgt9xXj4M1;

    const/4 v14, 0x0

    invoke-direct {v11, v14}, Lgt9xXj4M1;-><init>(I)V

    invoke-virtual {v5, v11}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_e
    move-object v14, v11

    check-cast v14, LOeH2scV0n;

    move-object/from16 v11, v19

    const/16 v19, 0x0

    const/4 v0, 0x1

    move-wide/from16 v20, v17

    move-object/from16 v18, v5

    move/from16 v17, v6

    move-wide/from16 v5, v20

    invoke-static/range {v1 .. v19}, LPoseTrack_Ir5T3y1;->ezDzCv6(LxxxBs8;LCpvQWUjo8;JJJJLPoseTrack_I5TUgJER;Lk9aSAXlAz;Lk9aSAXlAz;LOeH2scV0n;LPoseTrack_I5TUgJER;LPoseTrack_I5TUgJER;FLPoseTrack_A9wpCYS;I)V

    move-object/from16 v5, v18

    invoke-virtual {v5, v0}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_4

    :cond_f
    const-string v0, "The expandedHeight is expected to be specified and finite"

    invoke-static {v0}, LAnalytics_hLre3N;->wZgCypW(Ljava/lang/String;)V

    return-void

    :cond_10
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_4
    invoke-virtual {v5}, LPoseTrack_A9wpCYS;->v1apS()Ld1j8kzvbl;

    move-result-object v0

    if-eqz v0, :cond_11

    new-instance v1, LPoseTrack_IBowIUW;

    const/4 v2, 0x5

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v3, v4, v5, v2}, LPoseTrack_IBowIUW;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v1, v0, Ld1j8kzvbl;->ul9uLJUM:LHZG6iE9;

    :cond_11
    return-void
.end method
