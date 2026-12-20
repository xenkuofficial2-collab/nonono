.class public final LPoseTrack_dmPNob;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LzFzmRRpJ;

.field public final synthetic ADIKda:F

.field public final synthetic ETXmI:LPoseTrack_I5TUgJER;

.field public final synthetic QVd7WzeM:J

.field public final synthetic yzolvGg:J


# direct methods
.method public constructor <init>(FLzFzmRRpJ;JLPoseTrack_I5TUgJER;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LPoseTrack_dmPNob;->ADIKda:F

    iput-object p2, p0, LPoseTrack_dmPNob;->AAWjF6fH:LzFzmRRpJ;

    iput-wide p3, p0, LPoseTrack_dmPNob;->QVd7WzeM:J

    iput-object p5, p0, LPoseTrack_dmPNob;->ETXmI:LPoseTrack_I5TUgJER;

    iput-wide p6, p0, LPoseTrack_dmPNob;->yzolvGg:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    check-cast v6, LPoseTrack_A9wpCYS;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v2, v1, 0x3

    move v3, v1

    const/4 v9, 0x1

    const/4 v10, 0x2

    if-eq v2, v10, :cond_0

    move v2, v9

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    and-int/2addr v3, v9

    invoke-virtual {v6, v3, v2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_8

    sget-object v2, LL3RpaCgi;->yzolvGg:LL3RpaCgi;

    invoke-static {v2, v6}, LEffectDef_t4;->BeCsUfuE(LL3RpaCgi;LPoseTrack_A9wpCYS;)LxrwK4I;

    move-result-object v11

    sget-object v2, LL3RpaCgi;->ETXmI:LL3RpaCgi;

    invoke-static {v2, v6}, LEffectDef_t4;->BeCsUfuE(LL3RpaCgi;LPoseTrack_A9wpCYS;)LxrwK4I;

    move-result-object v12

    sget-object v2, LL3RpaCgi;->AAWjF6fH:LL3RpaCgi;

    invoke-static {v2, v6}, LEffectDef_t4;->BeCsUfuE(LL3RpaCgi;LPoseTrack_A9wpCYS;)LxrwK4I;

    move-result-object v13

    sget-object v2, LL3RpaCgi;->QVd7WzeM:LL3RpaCgi;

    invoke-static {v2, v6}, LEffectDef_t4;->BeCsUfuE(LL3RpaCgi;LPoseTrack_A9wpCYS;)LxrwK4I;

    move-result-object v14

    iget v2, v0, LPoseTrack_dmPNob;->ADIKda:F

    const/4 v15, 0x0

    invoke-static {v15, v2, v9}, Landroidx/compose/foundation/layout/K1RHrz;->whjgU(FFI)LxxxBs8;

    move-result-object v2

    iget-object v3, v0, LPoseTrack_dmPNob;->AAWjF6fH:LzFzmRRpJ;

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/X5PRUel;->yzolvGg(LxxxBs8;LzFzmRRpJ;)LxxxBs8;

    move-result-object v2

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LFIgRr;->f6rOkeW:Lss1;

    if-ne v3, v4, :cond_1

    new-instance v3, LPoseTrack_hKFW8;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v6, v3}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, LPoseTrack_hKFW8;

    invoke-static {v6}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v4

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v5

    invoke-static {v6, v2}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v2

    sget-object v7, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v8, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v8, :cond_2

    invoke-virtual {v6, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_1
    sget-object v8, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v8, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v3, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v3, v5}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v5, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v1, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v1, :cond_3

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v1, v9}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    invoke-static {v4, v6, v4, v5}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_4
    sget-object v9, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v6, v9, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    const-string v1, "leadingIcon"

    sget-object v2, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {v2, v1}, Landroidx/compose/ui/layout/X5PRUel;->ezDzCv6(LxxxBs8;Ljava/lang/Object;)LxxxBs8;

    move-result-object v1

    sget-object v4, LDepthMeshTextureRenderer;->LjzdkTaiR:LNcUaWNd;

    invoke-static {v13, v4}, LAws96;->f6rOkeW(LxrwK4I;LNcUaWNd;)LPLJptS;

    move-result-object v15

    move-object/from16 v16, v1

    invoke-static {v11, v10}, LAws96;->ul9uLJUM(LPwOUBh;I)LPLJptS;

    move-result-object v1

    invoke-virtual {v15, v1}, LPLJptS;->f6rOkeW(LPLJptS;)LPLJptS;

    move-result-object v1

    invoke-static {v14, v4}, LAws96;->UgSSdblux(LxrwK4I;LNcUaWNd;)LFomSV;

    move-result-object v4

    invoke-static {v12, v10}, LAws96;->l844Z(LPwOUBh;I)LFomSV;

    move-result-object v15

    invoke-virtual {v4, v15}, LFomSV;->f6rOkeW(LFomSV;)LFomSV;

    move-result-object v4

    new-instance v15, LPoseTrack_Bzea5;

    const/4 v10, 0x7

    move-object/from16 v18, v1

    move-object/from16 v17, v2

    iget-wide v1, v0, LPoseTrack_dmPNob;->QVd7WzeM:J

    invoke-direct {v15, v1, v2, v10}, LPoseTrack_Bzea5;-><init>(JI)V

    const v1, 0x28fd8f67

    invoke-static {v1, v15, v6}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v1

    move-object v2, v8

    const v8, 0x30030

    move-object v10, v5

    const/4 v5, 0x0

    move-object/from16 p1, v17

    move-object/from16 v17, v11

    move-object/from16 v11, p1

    move-object v15, v2

    move-object/from16 p1, v12

    move-object/from16 v2, v16

    move-object v12, v3

    move-object/from16 v16, v14

    move-object/from16 v3, v18

    move-object v14, v10

    move-object v10, v7

    move-object v7, v6

    move-object v6, v1

    const/4 v1, 0x0

    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/X5PRUel;->ul9uLJUM(ZLxxxBs8;LPLJptS;LFomSV;Ljava/lang/String;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    move-object v6, v7

    const-string v2, "label"

    invoke-static {v11, v2}, Landroidx/compose/ui/layout/X5PRUel;->ezDzCv6(LxxxBs8;Ljava/lang/Object;)LxxxBs8;

    move-result-object v2

    sget-object v3, LPoseTrack_H1c8nLXvv;->f6rOkeW:LAvma1e;

    const/high16 v3, 0x41000000    # 8.0f

    const/4 v4, 0x0

    const/4 v5, 0x2

    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/layout/X5PRUel;->K9OlLG(LxxxBs8;FFI)LxxxBs8;

    move-result-object v2

    sget-object v3, LEffectDef_kpF3wsvz;->f6rOkeW:Lpn7NluK0v;

    sget-object v4, LDepthMeshTextureRenderer;->O6GpiiET:LRn7KVJ;

    const/16 v5, 0x36

    invoke-static {v3, v4, v6, v5}, LCLSlJ9DB;->f6rOkeW(LpTHZBN5D;LRn7KVJ;LPoseTrack_A9wpCYS;I)Lwf0ukyY;

    move-result-object v3

    invoke-static {v6}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v4

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v5

    invoke-static {v6, v2}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v2

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v7, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v7, :cond_5

    invoke-virtual {v6, v10}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    invoke-static {v6, v15, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static {v6, v12, v5}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v3, v6, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v3, :cond_6

    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    :cond_6
    invoke-static {v4, v6, v4, v14}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_7
    invoke-static {v6, v9, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-object v2, v0, LPoseTrack_dmPNob;->ETXmI:LPoseTrack_I5TUgJER;

    const/4 v3, 0x1

    invoke-static {v1, v2, v6, v3}, LlwH0w;->O6GpiiET(ILPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;Z)V

    const-string v2, "trailingIcon"

    invoke-static {v11, v2}, Landroidx/compose/ui/layout/X5PRUel;->ezDzCv6(LxxxBs8;Ljava/lang/Object;)LxxxBs8;

    move-result-object v2

    sget-object v3, LDepthMeshTextureRenderer;->u7AVZt5:LNcUaWNd;

    invoke-static {v13, v3}, LAws96;->f6rOkeW(LxrwK4I;LNcUaWNd;)LPLJptS;

    move-result-object v4

    move-object/from16 v5, v17

    const/4 v7, 0x2

    invoke-static {v5, v7}, LAws96;->ul9uLJUM(LPwOUBh;I)LPLJptS;

    move-result-object v5

    invoke-virtual {v4, v5}, LPLJptS;->f6rOkeW(LPLJptS;)LPLJptS;

    move-result-object v4

    move-object/from16 v5, v16

    invoke-static {v5, v3}, LAws96;->UgSSdblux(LxrwK4I;LNcUaWNd;)LFomSV;

    move-result-object v3

    move-object/from16 v5, p1

    invoke-static {v5, v7}, LAws96;->l844Z(LPwOUBh;I)LFomSV;

    move-result-object v5

    invoke-virtual {v3, v5}, LFomSV;->f6rOkeW(LFomSV;)LFomSV;

    move-result-object v3

    new-instance v5, LPoseTrack_Bzea5;

    const/16 v7, 0x8

    iget-wide v8, v0, LPoseTrack_dmPNob;->yzolvGg:J

    invoke-direct {v5, v8, v9, v7}, LPoseTrack_Bzea5;-><init>(JI)V

    const v0, 0x718fd7d0

    invoke-static {v0, v5, v6}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v5

    const v7, 0x30030

    move v0, v1

    move-object v1, v2

    move-object v2, v4

    const/4 v4, 0x0

    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/X5PRUel;->ul9uLJUM(ZLxxxBs8;LPLJptS;LFomSV;Ljava/lang/String;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    const/4 v3, 0x1

    invoke-virtual {v6, v3}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_3

    :cond_8
    invoke-virtual {v6}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method
