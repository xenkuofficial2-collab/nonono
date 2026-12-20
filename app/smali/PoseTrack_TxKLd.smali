.class public final synthetic LPoseTrack_TxKLd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Ld24Zke;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LclnTCv2M;

.field public final synthetic QVd7WzeM:LdLG4I;

.field public final synthetic yzolvGg:LbcOBOeMNL;


# direct methods
.method public synthetic constructor <init>(Ld24Zke;LdLG4I;LclnTCv2M;LbcOBOeMNL;I)V
    .locals 0

    iput p5, p0, LPoseTrack_TxKLd;->ADIKda:I

    iput-object p1, p0, LPoseTrack_TxKLd;->AAWjF6fH:Ld24Zke;

    iput-object p2, p0, LPoseTrack_TxKLd;->QVd7WzeM:LdLG4I;

    iput-object p3, p0, LPoseTrack_TxKLd;->ETXmI:LclnTCv2M;

    iput-object p4, p0, LPoseTrack_TxKLd;->yzolvGg:LbcOBOeMNL;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    iget v1, v0, LPoseTrack_TxKLd;->ADIKda:I

    sget-object v2, LRHta768t;->f6rOkeW:LRHta768t;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x2

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v6, p2

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    and-int/lit8 v7, v6, 0x3

    if-eq v7, v5, :cond_0

    move v4, v3

    :cond_0
    and-int/2addr v3, v6

    invoke-virtual {v1, v3, v4}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v3

    if-eqz v3, :cond_1

    sget-object v7, LEffectDef_gcCRFU;->f6rOkeW:Ltjvwl;

    sget-wide v8, LXcKdE5p6S;->LyrUgTu:J

    new-instance v10, LPoseTrack_TxKLd;

    const/4 v15, 0x0

    iget-object v11, v0, LPoseTrack_TxKLd;->AAWjF6fH:Ld24Zke;

    iget-object v12, v0, LPoseTrack_TxKLd;->QVd7WzeM:LdLG4I;

    iget-object v13, v0, LPoseTrack_TxKLd;->ETXmI:LclnTCv2M;

    iget-object v14, v0, LPoseTrack_TxKLd;->yzolvGg:LbcOBOeMNL;

    invoke-direct/range {v10 .. v15}, LPoseTrack_TxKLd;-><init>(Ld24Zke;LdLG4I;LclnTCv2M;LbcOBOeMNL;I)V

    const v0, 0x26e206d

    invoke-static {v0, v10, v1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v15

    const v17, 0xc301b0

    const/16 v18, 0x59

    const/4 v6, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/high16 v13, 0x40400000    # 3.0f

    const/4 v14, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v6 .. v18}, LPoseTrack_FkG7Z0;->f6rOkeW(LxxxBs8;LQSmcwHoKz;JJFFLPNx7Pcb6;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;II)V

    goto :goto_0

    :cond_1
    move-object/from16 v16, v1

    invoke-virtual/range {v16 .. v16}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_0
    return-object v2

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v6, p2

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    and-int/lit8 v7, v6, 0x3

    if-eq v7, v5, :cond_2

    move v7, v3

    goto :goto_1

    :cond_2
    move v7, v4

    :goto_1
    and-int/2addr v6, v3

    invoke-virtual {v1, v6, v7}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v6

    if-eqz v6, :cond_a

    const/4 v6, 0x0

    const/high16 v7, 0x40800000    # 4.0f

    sget-object v8, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {v8, v6, v7, v3}, Landroidx/compose/foundation/layout/X5PRUel;->K9OlLG(LxxxBs8;FFI)LxxxBs8;

    move-result-object v6

    invoke-static {v6}, Landroidx/compose/foundation/layout/X5PRUel;->rj2oTU(LxxxBs8;)LxxxBs8;

    move-result-object v6

    sget-object v7, LEffectDef_kpF3wsvz;->ezDzCv6:LgLNyYS;

    sget-object v9, LDepthMeshTextureRenderer;->LjzdkTaiR:LNcUaWNd;

    invoke-static {v7, v9, v1, v4}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object v7

    iget-wide v9, v1, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v10

    invoke-static {v1, v6}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v6

    sget-object v11, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v12, v1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v12, :cond_3

    invoke-virtual {v1, v11}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    sget-object v11, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v11, v7}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v7, v10}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v10, v1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v10, :cond_4

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5

    :cond_4
    invoke-static {v9, v1, v9, v7}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_5
    sget-object v7, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v7, v6}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    const v6, -0x6f549d4b

    invoke-virtual {v1, v6}, LPoseTrack_A9wpCYS;->rinpGNjq6(I)V

    sget-object v6, Ls8sQG1;->f6rOkeW:Ljava/util/List;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ld24Zke;

    iget-object v9, v0, LPoseTrack_TxKLd;->AAWjF6fH:Ld24Zke;

    if-ne v7, v9, :cond_6

    move v9, v3

    goto :goto_4

    :cond_6
    move v9, v4

    :goto_4
    const/high16 v10, 0x42100000    # 36.0f

    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v19

    new-instance v10, LPoseTrack_aDsHfHm5X;

    iget-object v11, v0, LPoseTrack_TxKLd;->ETXmI:LclnTCv2M;

    invoke-direct {v10, v7, v11, v9, v4}, LPoseTrack_aDsHfHm5X;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZI)V

    const v11, -0x4cbda26

    invoke-static {v11, v10, v1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v17

    iget-object v10, v0, LPoseTrack_TxKLd;->QVd7WzeM:LdLG4I;

    invoke-virtual {v1, v10}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    move-result v12

    invoke-virtual {v1, v12}, LPoseTrack_A9wpCYS;->l844Z(I)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_7

    sget-object v11, LFIgRr;->f6rOkeW:Lss1;

    if-ne v12, v11, :cond_8

    :cond_7
    new-instance v12, LGLRender_Liogb;

    const/16 v11, 0xa

    iget-object v13, v0, LPoseTrack_TxKLd;->yzolvGg:LbcOBOeMNL;

    invoke-direct {v12, v11, v10, v7, v13}, LGLRender_Liogb;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v12}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v18, v12

    check-cast v18, LOeH2scV0n;

    new-instance v10, LEffectDef_usEymCAlp;

    invoke-direct {v10, v7, v9, v5}, LEffectDef_usEymCAlp;-><init>(Ljava/lang/Object;ZI)V

    const v7, 0x3b78d49d

    invoke-static {v7, v10, v1}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v20

    const/16 v26, 0xd86

    const/16 v27, 0x1f0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v25, v1

    invoke-static/range {v17 .. v27}, LbXf5na;->whjgU(LPoseTrack_I5TUgJER;LOeH2scV0n;LxxxBs8;LHZG6iE9;LHZG6iE9;ZLEDfeZl;LzFzmRRpJ;LPoseTrack_A9wpCYS;II)V

    goto :goto_3

    :cond_9
    invoke-virtual {v1, v4}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    invoke-virtual {v1, v3}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_5

    :cond_a
    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_5
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
