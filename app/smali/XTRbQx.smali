.class public final synthetic LXTRbQx;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LOeH2scV0n;

.field public final synthetic ADIKda:LclnTCv2M;

.field public final synthetic ETXmI:LxIoW1C;

.field public final synthetic K9OlLG:Ljava/util/List;

.field public final synthetic LjzdkTaiR:LdLG4I;

.field public final synthetic LyrUgTu:Ljava/util/List;

.field public final synthetic O6GpiiET:Ljava/util/List;

.field public final synthetic QVd7WzeM:Ljava/lang/String;

.field public final synthetic VqSO4Lt:Ljava/lang/String;

.field public final synthetic kYyJL6z:J

.field public final synthetic qLct9R1Ik:LdLG4I;

.field public final synthetic rGxYDgGQl:LOeH2scV0n;

.field public final synthetic rj2oTU:Ljava/util/List;

.field public final synthetic v1apS:F

.field public final synthetic wZgCypW:LdLG4I;

.field public final synthetic yzolvGg:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LclnTCv2M;LOeH2scV0n;Ljava/lang/String;LxIoW1C;Ljava/lang/String;Ljava/util/List;LdLG4I;Ljava/util/List;Ljava/lang/String;LdLG4I;Ljava/util/List;LOeH2scV0n;Ljava/util/List;FLdLG4I;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXTRbQx;->ADIKda:LclnTCv2M;

    iput-object p2, p0, LXTRbQx;->AAWjF6fH:LOeH2scV0n;

    iput-object p3, p0, LXTRbQx;->QVd7WzeM:Ljava/lang/String;

    iput-object p4, p0, LXTRbQx;->ETXmI:LxIoW1C;

    iput-object p5, p0, LXTRbQx;->yzolvGg:Ljava/lang/String;

    iput-object p6, p0, LXTRbQx;->LyrUgTu:Ljava/util/List;

    iput-object p7, p0, LXTRbQx;->wZgCypW:LdLG4I;

    iput-object p8, p0, LXTRbQx;->K9OlLG:Ljava/util/List;

    iput-object p9, p0, LXTRbQx;->VqSO4Lt:Ljava/lang/String;

    iput-object p10, p0, LXTRbQx;->qLct9R1Ik:LdLG4I;

    iput-object p11, p0, LXTRbQx;->rj2oTU:Ljava/util/List;

    iput-object p12, p0, LXTRbQx;->rGxYDgGQl:LOeH2scV0n;

    iput-object p13, p0, LXTRbQx;->O6GpiiET:Ljava/util/List;

    iput p14, p0, LXTRbQx;->v1apS:F

    iput-object p15, p0, LXTRbQx;->LjzdkTaiR:LdLG4I;

    move-wide/from16 p1, p16

    iput-wide p1, p0, LXTRbQx;->kYyJL6z:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 49

    move-object/from16 v0, p0

    sget-object v1, LEffectDef_vg0;->l844Z:LtkGRjv;

    iget-object v6, v0, LXTRbQx;->ETXmI:LxIoW1C;

    iget v8, v6, LxIoW1C;->ezDzCv6:I

    move-object/from16 v13, p1

    check-cast v13, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v7, 0x2

    if-eq v3, v7, :cond_0

    move v3, v4

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    and-int/2addr v2, v4

    invoke-virtual {v13, v2, v3}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_23

    sget-object v2, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v9

    const/high16 v10, 0x41a00000    # 20.0f

    invoke-static {v10}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v11

    invoke-static {v9, v11}, LEffectDef_dw;->kYyJL6z(LxxxBs8;LQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-wide v11, LXcKdE5p6S;->QVd7WzeM:J

    invoke-static {v9, v11, v12, v1}, Landroidx/compose/foundation/X5PRUel;->whjgU(LxxxBs8;JLQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-wide v11, LXcKdE5p6S;->rGxYDgGQl:J

    invoke-static {v10}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v14

    invoke-static {v9, v3, v11, v12, v14}, LEffectDef_rFNUJbAal;->K9OlLG(LxxxBs8;FJLQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-object v11, LEffectDef_kpF3wsvz;->ezDzCv6:LgLNyYS;

    sget-object v12, LDepthMeshTextureRenderer;->LjzdkTaiR:LNcUaWNd;

    invoke-static {v11, v12, v13, v5}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object v14

    move/from16 v33, v8

    iget-wide v7, v13, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v8

    invoke-static {v13, v9}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v9

    sget-object v15, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v10, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v10, :cond_1

    invoke-virtual {v13, v15}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_1
    sget-object v10, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v10, v14}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v14, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v14, v8}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v8, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v4, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v4, :cond_2

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v4, v3}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    :cond_2
    invoke-static {v7, v13, v7, v8}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_3
    sget-object v3, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v3, v9}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    new-instance v4, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v4, v7, v5}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    invoke-static {v13}, LPoseTrack_fr1;->QVd7WzeM(LPoseTrack_A9wpCYS;)Li54hsDt;

    move-result-object v9

    const/4 v7, 0x1

    invoke-static {v4, v9, v7}, LPoseTrack_fr1;->yzolvGg(LxxxBs8;Li54hsDt;Z)LxxxBs8;

    move-result-object v4

    const/4 v9, 0x0

    move-object/from16 v36, v1

    const/high16 v1, 0x41a00000    # 20.0f

    const/4 v7, 0x2

    invoke-static {v4, v1, v9, v7}, Landroidx/compose/foundation/layout/X5PRUel;->K9OlLG(LxxxBs8;FFI)LxxxBs8;

    move-result-object v4

    invoke-static {v11, v12, v13, v5}, Lf5wae;->f6rOkeW(LsatMbpofb;LNcUaWNd;LPoseTrack_A9wpCYS;I)LuTZMx;

    move-result-object v1

    iget-wide v11, v13, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v12

    invoke-static {v13, v4}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v4

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v7, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v7, :cond_4

    invoke-virtual {v13, v15}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_2
    invoke-static {v13, v10, v1}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static {v13, v14, v12}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v1, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v1, :cond_5

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    :cond_5
    invoke-static {v11, v13, v11, v8}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_6
    invoke-static {v13, v3, v4}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    const/high16 v15, 0x41a00000    # 20.0f

    invoke-static {v2, v15}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v1

    invoke-static {v13, v1}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    iget-object v1, v0, LXTRbQx;->ADIKda:LclnTCv2M;

    move v3, v9

    invoke-interface {v1}, LclnTCv2M;->fwD8htm()Ljava/lang/String;

    move-result-object v9

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    const/16 v8, 0x12

    move-object/from16 v29, v13

    invoke-static {v8}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    sget-object v16, LZSYDwg6;->K9OlLG:LZSYDwg6;

    const/16 v31, 0x0

    const v32, 0x3ffaa

    const/4 v10, 0x0

    move v4, v15

    const/4 v15, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const v30, 0x186180

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v29

    const/high16 v7, 0x40400000    # 3.0f

    invoke-static {v2, v7}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v7

    invoke-static {v13, v7}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    sget-wide v11, LXcKdE5p6S;->udFZ2CUi:J

    const/16 v7, 0xd

    invoke-static {v7}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v9

    const v32, 0x3ffea

    move-wide v13, v9

    iget-object v9, v0, LXTRbQx;->QVd7WzeM:Ljava/lang/String;

    const/4 v10, 0x0

    const/16 v16, 0x0

    const/16 v30, 0x6180

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v29

    const/high16 v15, 0x41900000    # 18.0f

    const/high16 v7, 0x40800000    # 4.0f

    const/16 v9, 0x36

    invoke-static {v15, v7, v13, v9}, LEffectDef_wMIEmhTEE;->EdgpIq(FFLPoseTrack_A9wpCYS;I)V

    invoke-interface {v1}, LclnTCv2M;->chGev()Ljava/lang/String;

    move-result-object v10

    iget v11, v6, LxIoW1C;->f6rOkeW:I

    iget v12, v6, LxIoW1C;->whjgU:I

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, " \u00d7 "

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11, v13, v5}, LEffectDef_wMIEmhTEE;->jFnKp(Ljava/lang/String;Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    invoke-interface {v1}, LclnTCv2M;->VIhQS3()Ljava/lang/String;

    move-result-object v10

    iget-object v11, v0, LXTRbQx;->yzolvGg:Ljava/lang/String;

    invoke-static {v10, v11, v13, v5}, LEffectDef_wMIEmhTEE;->jFnKp(Ljava/lang/String;Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    invoke-static {v7, v15, v13, v9}, LEffectDef_wMIEmhTEE;->EdgpIq(FFLPoseTrack_A9wpCYS;I)V

    invoke-interface {v1}, LclnTCv2M;->f14kZkD()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v13, v5}, LEffectDef_wMIEmhTEE;->ABtCvv(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    move v10, v9

    iget-object v9, v0, LXTRbQx;->LyrUgTu:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    move v14, v5

    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_8

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v3, v16

    check-cast v3, Ljava/lang/String;

    sget-object v16, LxIoW1C;->ul9uLJUM:LxIoW1C;

    invoke-static {v3, v11}, LEffectDef_ZbzY8;->JDp16(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_4

    :cond_7
    add-int/lit8 v14, v14, 0x1

    const/4 v3, 0x0

    goto :goto_3

    :cond_8
    const/4 v14, -0x1

    :goto_4
    invoke-virtual {v13, v9}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v13, v11}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v3, v12

    iget-object v12, v0, LXTRbQx;->wZgCypW:LdLG4I;

    invoke-virtual {v13, v12}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v16

    or-int v3, v3, v16

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v4

    move/from16 v37, v8

    sget-object v8, LFIgRr;->f6rOkeW:Lss1;

    if-nez v3, :cond_9

    if-ne v4, v8, :cond_a

    :cond_9
    new-instance v4, LM6ZM7EjC;

    const/16 v3, 0x1a

    invoke-direct {v4, v9, v11, v12, v3}, LM6ZM7EjC;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {v13, v4}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_a
    move-object v12, v4

    check-cast v12, LdLG4I;

    move v3, v10

    move v10, v14

    const/4 v14, 0x0

    move-object v4, v11

    const/4 v11, 0x0

    invoke-static/range {v9 .. v14}, LEffectDef_wMIEmhTEE;->UgSSdblux(Ljava/util/List;IILdLG4I;LPoseTrack_A9wpCYS;I)V

    invoke-static {v2, v15}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v9

    invoke-static {v13, v9}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    invoke-interface {v1}, LclnTCv2M;->knEam5CU()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v13, v5}, LEffectDef_wMIEmhTEE;->ABtCvv(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    iget-object v9, v0, LXTRbQx;->K9OlLG:Ljava/util/List;

    iget-object v10, v0, LXTRbQx;->VqSO4Lt:Ljava/lang/String;

    invoke-interface {v9, v10}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v10

    move v11, v3

    iget-object v3, v0, LXTRbQx;->qLct9R1Ik:LdLG4I;

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v13, v9}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v12, v14

    invoke-virtual {v13, v4}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v12, v14

    invoke-virtual {v13, v6}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v12, v14

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v14

    if-nez v12, :cond_b

    if-ne v14, v8, :cond_c

    :cond_b
    move-object v12, v2

    goto :goto_5

    :cond_c
    move-object v4, v9

    move v12, v11

    const/high16 v11, 0x3f800000    # 1.0f

    move-object v9, v2

    move-object v2, v14

    move v14, v5

    goto :goto_6

    :goto_5
    new-instance v2, LGLRender_wD1oe4;

    move v14, v7

    const/16 v7, 0xc

    move v14, v5

    move-object v5, v4

    move-object v4, v9

    move-object v9, v12

    move v12, v11

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-direct/range {v2 .. v7}, LGLRender_wD1oe4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v13, v2}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :goto_6
    check-cast v2, LdLG4I;

    invoke-static {v10, v14, v13, v2, v4}, LEffectDef_wMIEmhTEE;->HFMOOd6dn(IILPoseTrack_A9wpCYS;LdLG4I;Ljava/util/List;)V

    invoke-static {v9, v15}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v2

    invoke-static {v13, v2}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    invoke-interface {v1}, LclnTCv2M;->M4CMoUT()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v13, v14}, LEffectDef_wMIEmhTEE;->ABtCvv(Ljava/lang/String;LPoseTrack_A9wpCYS;I)V

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v13, v6}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_d

    if-ne v4, v8, :cond_e

    :cond_d
    new-instance v4, LGraphics_EP5YqZ;

    const/16 v2, 0x1d

    invoke-direct {v4, v3, v2, v6}, LGraphics_EP5YqZ;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {v13, v4}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_e
    check-cast v4, LdLG4I;

    const/4 v2, 0x0

    move/from16 v5, v33

    invoke-static {v5, v4, v2, v13, v14}, LEffectDef_P7QN3tBz;->l844Z(ILdLG4I;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    const/high16 v2, 0x41000000    # 8.0f

    invoke-static {v9, v2}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v4

    invoke-static {v13, v4}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    new-instance v4, Ljava/util/ArrayList;

    iget-object v7, v0, LXTRbQx;->rj2oTU:Ljava/util/List;

    const/16 v10, 0xa

    move/from16 p1, v2

    invoke-static {v7, v10}, LvughN;->nRQYckxJL(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Number;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " fps"

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/16 v10, 0xa

    const/high16 v11, 0x3f800000    # 1.0f

    goto :goto_7

    :cond_f
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v7, v2}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v2

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v13, v6}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v5, v10

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v10

    if-nez v5, :cond_10

    if-ne v10, v8, :cond_11

    :cond_10
    new-instance v10, LM6ZM7EjC;

    const/16 v5, 0x1b

    invoke-direct {v10, v5, v3, v6, v7}, LM6ZM7EjC;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v10}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_11
    check-cast v10, LdLG4I;

    invoke-static {v2, v14, v13, v10, v4}, LEffectDef_wMIEmhTEE;->HFMOOd6dn(IILPoseTrack_A9wpCYS;LdLG4I;Ljava/util/List;)V

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v15, v2, v13, v12}, LEffectDef_wMIEmhTEE;->EdgpIq(FFLPoseTrack_A9wpCYS;I)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v9, v7}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v3

    const/high16 v4, 0x41200000    # 10.0f

    invoke-static {v4}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v5

    invoke-static {v3, v5}, LEffectDef_dw;->kYyJL6z(LxxxBs8;LQSmcwHoKz;)LxxxBs8;

    move-result-object v18

    iget-object v3, v0, LXTRbQx;->rGxYDgGQl:LOeH2scV0n;

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_12

    if-ne v6, v8, :cond_13

    :cond_12
    new-instance v6, LGLRender_yfKa3Cq9;

    const/16 v5, 0x1c

    invoke-direct {v6, v5, v3}, LGLRender_yfKa3Cq9;-><init>(ILOeH2scV0n;)V

    invoke-virtual {v13, v6}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_13
    move-object/from16 v22, v6

    check-cast v22, LOeH2scV0n;

    const/16 v23, 0xf

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/X5PRUel;->HFMOOd6dn(LxxxBs8;ZLjava/lang/String;LwiscaxPx;LOeH2scV0n;I)LxxxBs8;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v3, v5, v4, v6}, Landroidx/compose/foundation/layout/X5PRUel;->K9OlLG(LxxxBs8;FFI)LxxxBs8;

    move-result-object v3

    sget-object v5, LDepthMeshTextureRenderer;->O6GpiiET:LRn7KVJ;

    sget-object v10, LEffectDef_kpF3wsvz;->UgSSdblux:LAnalytics_js1;

    invoke-static {v10, v5, v13, v12}, LCLSlJ9DB;->f6rOkeW(LpTHZBN5D;LRn7KVJ;LPoseTrack_A9wpCYS;I)Lwf0ukyY;

    move-result-object v10

    iget-wide v14, v13, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v15

    invoke-static {v13, v3}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v3

    sget-object v16, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v11, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v11, :cond_14

    invoke-virtual {v13, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_8

    :cond_14
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_8
    sget-object v11, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v11, v10}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v10, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v10, v15}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v15, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v12, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v12, :cond_15

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v12, v4}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_16

    :cond_15
    invoke-static {v14, v13, v14, v15}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_16
    sget-object v4, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v13, v4, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    move-object v12, v9

    invoke-interface {v1}, LclnTCv2M;->hSbmOOYpS()Ljava/lang/String;

    move-result-object v9

    move-object v3, v11

    move-object v14, v12

    sget-wide v11, LXcKdE5p6S;->nxY6Wnl:J

    const/16 v34, 0xe

    move-object/from16 v29, v13

    move-object/from16 v19, v14

    invoke-static/range {v34 .. v34}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v13

    const/16 v31, 0x0

    const v32, 0x3ffea

    move-object/from16 v20, v10

    const/4 v10, 0x0

    move-object/from16 v21, v15

    const/4 v15, 0x0

    const/16 v22, 0x0

    const/16 v16, 0x0

    const/16 v23, 0xa

    const/16 v17, 0x0

    move-object/from16 v24, v19

    const/16 v25, 0x36

    const-wide/16 v18, 0x0

    move-object/from16 v26, v20

    const/16 v20, 0x0

    move-object/from16 v27, v21

    move/from16 v28, v22

    const-wide/16 v21, 0x0

    move/from16 v30, v23

    const/16 v23, 0x0

    move-object/from16 v38, v24

    const/16 v24, 0x0

    move/from16 v39, v25

    const/16 v25, 0x0

    move-object/from16 v40, v26

    const/16 v26, 0x0

    move-object/from16 v41, v27

    const/16 v27, 0x0

    move/from16 v42, v28

    const/16 v28, 0x0

    move/from16 v43, v30

    const/16 v30, 0x6180

    move-object/from16 v2, v38

    move-object/from16 v44, v40

    move-object/from16 v45, v41

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v29

    const/high16 v9, 0x41e00000    # 28.0f

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v9

    invoke-static/range {p1 .. p1}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v10

    invoke-static {v9, v10}, LEffectDef_dw;->kYyJL6z(LxxxBs8;LQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    iget-wide v10, v0, LXTRbQx;->kYyJL6z:J

    invoke-static {v10, v11}, LTimeline_an1;->ezDzCv6(J)J

    move-result-wide v10

    move-object/from16 v12, v36

    invoke-static {v9, v10, v11, v12}, Landroidx/compose/foundation/X5PRUel;->whjgU(LxxxBs8;JLQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-wide v10, LXcKdE5p6S;->O6GpiiET:J

    invoke-static/range {p1 .. p1}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v14

    invoke-static {v9, v6, v10, v11, v14}, LEffectDef_rFNUJbAal;->K9OlLG(LxxxBs8;FJLQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    const/4 v10, 0x0

    invoke-static {v9, v13, v10}, Lwu3fxQOM;->f6rOkeW(LxxxBs8;LPoseTrack_A9wpCYS;I)V

    const/4 v9, 0x1

    invoke-virtual {v13, v9}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    const/high16 v9, 0x41900000    # 18.0f

    const/16 v11, 0x36

    const/high16 v14, 0x40000000    # 2.0f

    invoke-static {v14, v9, v13, v11}, LEffectDef_wMIEmhTEE;->EdgpIq(FFLPoseTrack_A9wpCYS;I)V

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v9

    sget-object v11, LEffectDef_kpF3wsvz;->f6rOkeW:Lpn7NluK0v;

    const/16 v14, 0x30

    invoke-static {v11, v5, v13, v14}, LCLSlJ9DB;->f6rOkeW(LpTHZBN5D;LRn7KVJ;LPoseTrack_A9wpCYS;I)Lwf0ukyY;

    move-result-object v5

    iget-wide v14, v13, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v14

    invoke-static {v13, v9}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v9

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v15, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v15, :cond_17

    invoke-virtual {v13, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_9

    :cond_17
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_9
    invoke-static {v13, v3, v5}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    move-object/from16 v5, v44

    invoke-static {v13, v5, v14}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v14, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v14, :cond_18

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v14

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    invoke-static {v14, v15}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_19

    :cond_18
    move-object/from16 v14, v45

    goto :goto_a

    :cond_19
    move-object/from16 v14, v45

    goto :goto_b

    :goto_a
    invoke-static {v11, v13, v11, v14}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :goto_b
    invoke-static {v13, v4, v9}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-interface {v1}, LclnTCv2M;->k7QjIk()Ljava/lang/String;

    move-result-object v9

    new-instance v11, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const/4 v15, 0x1

    invoke-direct {v11, v6, v15}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    invoke-static {v9, v11, v13, v10, v10}, LEffectDef_wMIEmhTEE;->A05T2PMh(Ljava/lang/String;LxxxBs8;LPoseTrack_A9wpCYS;II)V

    iget v9, v0, LXTRbQx;->v1apS:F

    invoke-static {v9}, LModelVideoImportPipeline;->JYycKj(F)I

    move-result v11

    const-string v15, "\u00b0"

    invoke-static {v11, v15}, Lv9PYFr2V;->HFMOOd6dn(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    move/from16 v16, v9

    move-object v9, v11

    move-object/from16 v36, v12

    sget-wide v11, LXcKdE5p6S;->IexGxNR:J

    invoke-static/range {v37 .. v37}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v17

    move/from16 v19, v16

    sget-object v16, LZSYDwg6;->K9OlLG:LZSYDwg6;

    const/16 v31, 0x0

    const v32, 0x3ffaa

    move/from16 v42, v10

    const/4 v10, 0x0

    move-object/from16 v20, v15

    const/4 v15, 0x0

    move-object/from16 v29, v13

    move-object/from16 v45, v14

    move-wide/from16 v13, v17

    const/16 v17, 0x0

    move/from16 v21, v19

    const-wide/16 v18, 0x0

    move-object/from16 v22, v20

    const/16 v20, 0x0

    move/from16 v23, v21

    move-object/from16 v24, v22

    const-wide/16 v21, 0x0

    move/from16 v25, v23

    const/16 v23, 0x0

    move-object/from16 v26, v24

    const/16 v24, 0x0

    move/from16 v27, v25

    const/16 v25, 0x0

    move-object/from16 v28, v26

    const/16 v26, 0x0

    move/from16 v30, v27

    const/16 v27, 0x0

    move-object/from16 v35, v28

    const/16 v28, 0x0

    move/from16 v37, v30

    const v30, 0x186180

    move-object/from16 v48, v35

    move-object/from16 v46, v36

    move-object/from16 v47, v45

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v29

    const/4 v15, 0x1

    invoke-virtual {v13, v15}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    const/high16 v14, 0x40800000    # 4.0f

    invoke-static {v2, v14}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v9

    invoke-static {v13, v9}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    invoke-interface {v1}, LclnTCv2M;->i0XyEa()Ljava/lang/String;

    move-result-object v9

    sget-wide v11, LXcKdE5p6S;->udFZ2CUi:J

    const/16 v10, 0xb

    invoke-static {v10}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v14

    const/16 v10, 0xf

    invoke-static {v10}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v21

    const/16 v31, 0x30

    const v32, 0x3f7ea

    move/from16 v16, v10

    const/4 v10, 0x0

    move-wide v13, v14

    const/4 v15, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v18, v17

    const/16 v17, 0x0

    move/from16 v20, v18

    const-wide/16 v18, 0x0

    move/from16 v23, v20

    const/16 v20, 0x0

    move/from16 v24, v23

    const/16 v23, 0x0

    move/from16 v25, v24

    const/16 v24, 0x0

    move/from16 v26, v25

    const/16 v25, 0x0

    move/from16 v27, v26

    const/16 v26, 0x0

    move/from16 v28, v27

    const/16 v27, 0x0

    move/from16 v30, v28

    const/16 v28, 0x0

    move/from16 v35, v30

    const/16 v30, 0x6180

    invoke-static/range {v9 .. v32}, LPoseTrack_SOH0xex;->whjgU(Ljava/lang/String;LxxxBs8;JJLguTeYB;LZSYDwg6;LlCFmWy0v;JLSZcY8lIx;JIZIILdLG4I;Lk9aSAXlAz;LPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v29

    const/high16 v9, 0x41200000    # 10.0f

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v10

    invoke-static {v13, v10}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v10

    sget v11, LXcKdE5p6S;->UgSSdblux:F

    invoke-static {v10, v11}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v10

    invoke-static {v9}, Lkw71SC;->whjgU(F)Ltjvwl;

    move-result-object v9

    invoke-static {v10, v9}, LEffectDef_dw;->kYyJL6z(LxxxBs8;LQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-wide v10, LXcKdE5p6S;->wZgCypW:J

    move-object/from16 v12, v46

    invoke-static {v9, v10, v11, v12}, Landroidx/compose/foundation/X5PRUel;->whjgU(LxxxBs8;JLQSmcwHoKz;)LxxxBs8;

    move-result-object v9

    sget-object v12, LDepthMeshTextureRenderer;->QVd7WzeM:LdJrprtRJ;

    const/4 v14, 0x0

    invoke-static {v12, v14}, Lwu3fxQOM;->ul9uLJUM(LnLLrn971;Z)LBrWb7v;

    move-result-object v12

    iget-wide v14, v13, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v15

    invoke-static {v13, v9}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v9

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v6, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v6, :cond_1a

    invoke-virtual {v13, v7}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_c

    :cond_1a
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_c
    invoke-static {v13, v3, v12}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static {v13, v5, v15}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-boolean v3, v13, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v3, :cond_1b

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1c

    :cond_1b
    move-object/from16 v3, v47

    invoke-static {v14, v13, v14, v3}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_1c
    invoke-static {v13, v4, v9}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-static/range {v37 .. v37}, LModelVideoImportPipeline;->JYycKj(F)I

    move-result v9

    iget-object v3, v0, LXTRbQx;->LjzdkTaiR:LdLG4I;

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_1d

    if-ne v5, v8, :cond_1e

    :cond_1d
    new-instance v5, LiQi7puyI;

    const/16 v4, 0x13

    invoke-direct {v5, v3, v4}, LiQi7puyI;-><init>(LdLG4I;I)V

    invoke-virtual {v13, v5}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_1e
    check-cast v5, LdLG4I;

    move-wide/from16 v16, v10

    const/16 v42, 0x0

    new-instance v11, LyLL1s;

    const/16 v4, 0x2d0

    move/from16 v14, v42

    const/4 v15, 0x1

    invoke-direct {v11, v14, v4, v15}, LAksdoe;-><init>(III)V

    new-instance v12, LZD4P9q;

    const v4, 0x3fcccccd    # 1.6f

    const/16 v6, 0x5a

    const/16 v7, 0xf

    invoke-direct {v12, v4, v7, v6, v14}, LZD4P9q;-><init>(FIIZ)V

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v8, :cond_1f

    new-instance v4, LlAMYYDs;

    const/4 v6, 0x7

    invoke-direct {v4, v6}, LlAMYYDs;-><init>(I)V

    invoke-virtual {v13, v4}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_1f
    check-cast v4, LdLG4I;

    sget-object v18, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    const v20, 0x6c06000

    const/16 v21, 0x60

    move/from16 v42, v14

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object v10, v5

    move-object/from16 v19, v13

    move-object v13, v4

    move/from16 v4, v42

    invoke-static/range {v9 .. v21}, LEffectDef_sZJ9jWcP;->f6rOkeW(ILdLG4I;LyLL1s;LZD4P9q;LdLG4I;IZJLxxxBs8;LPoseTrack_A9wpCYS;II)V

    move-object/from16 v13, v19

    const/4 v15, 0x1

    invoke-virtual {v13, v15}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    move/from16 v5, p1

    invoke-static {v2, v5}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v5

    invoke-static {v13, v5}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    new-instance v5, Ljava/util/ArrayList;

    iget-object v6, v0, LXTRbQx;->O6GpiiET:Ljava/util/List;

    const/16 v7, 0xa

    invoke-static {v6, v7}, LvughN;->nRQYckxJL(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_20

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v9, v48

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_20
    invoke-static/range {v37 .. v37}, LModelVideoImportPipeline;->JYycKj(F)I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v7

    invoke-virtual {v13, v3}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_21

    if-ne v10, v8, :cond_22

    :cond_21
    new-instance v10, LUbrh8;

    const/4 v8, 0x2

    invoke-direct {v10, v8, v3, v6}, LUbrh8;-><init>(ILdLG4I;Ljava/util/List;)V

    invoke-virtual {v13, v10}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_22
    check-cast v10, LdLG4I;

    invoke-static {v7, v4, v13, v10, v5}, LEffectDef_wMIEmhTEE;->HFMOOd6dn(IILPoseTrack_A9wpCYS;LdLG4I;Ljava/util/List;)V

    const/high16 v15, 0x41a00000    # 20.0f

    invoke-static {v2, v15}, Landroidx/compose/foundation/layout/K1RHrz;->pCMOplmOO(LxxxBs8;F)LxxxBs8;

    move-result-object v3

    invoke-static {v13, v3}, LPoseTrack_RG1xsfDXV;->l844Z(LPoseTrack_A9wpCYS;LxxxBs8;)V

    const/4 v6, 0x1

    invoke-virtual {v13, v6}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    invoke-interface {v1}, LclnTCv2M;->NsycAc6()Ljava/lang/String;

    move-result-object v11

    sget-wide v3, LXcKdE5p6S;->LjzdkTaiR:J

    sget-wide v5, LXcKdE5p6S;->kYyJL6z:J

    invoke-static {}, Lcom/alluka/keyflawx/ui/ThemeColorManager;->getOnAccentComposeColor()J

    move-result-wide v7

    invoke-static/range {v34 .. v34}, LEffectDef_swMCD5Wa;->kYyJL6z(I)J

    move-result-wide v22

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/K1RHrz;->UgSSdblux(LxxxBs8;F)LxxxBs8;

    move-result-object v14

    const/16 v16, 0x0

    const/16 v19, 0x2

    move/from16 v17, v15

    move/from16 v18, v15

    invoke-static/range {v14 .. v19}, Landroidx/compose/foundation/layout/X5PRUel;->qLct9R1Ik(LxxxBs8;FFFFI)LxxxBs8;

    move-result-object v10

    const/16 v29, 0x36

    const/16 v30, 0x3388

    iget-object v9, v0, LXTRbQx;->AAWjF6fH:LOeH2scV0n;

    const/4 v12, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const v28, 0x1b6030

    move-wide v15, v5

    move-wide/from16 v17, v7

    move-object/from16 v27, v13

    move-wide v13, v3

    invoke-static/range {v9 .. v30}, LEffectDef_dw;->QVd7WzeM(LOeH2scV0n;LxxxBs8;Ljava/lang/String;LPKZt48;JJJFFFJZZFLPoseTrack_A9wpCYS;III)V

    move-object/from16 v13, v27

    const/4 v15, 0x1

    invoke-virtual {v13, v15}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    goto :goto_e

    :cond_23
    invoke-virtual {v13}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_e
    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method
