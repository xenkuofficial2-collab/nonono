.class public final synthetic LqvbM3;
.super LigZqu;
.source "SourceFile"

# interfaces
.implements LdLG4I;


# instance fields
.field public final synthetic O6GpiiET:LModel3D_eCfmV;

.field public final synthetic VqSO4Lt:I

.field public final synthetic qLct9R1Ik:Z

.field public final synthetic rGxYDgGQl:LdLG4I;

.field public final synthetic rj2oTU:LOSGXH0Fd6;


# direct methods
.method public constructor <init>(ZLOSGXH0Fd6;LdLG4I;LModel3D_eCfmV;I)V
    .locals 6

    iput p5, p0, LqvbM3;->VqSO4Lt:I

    packed-switch p5, :pswitch_data_0

    iput-boolean p1, p0, LqvbM3;->qLct9R1Ik:Z

    iput-object p2, p0, LqvbM3;->rj2oTU:LOSGXH0Fd6;

    iput-object p3, p0, LqvbM3;->rGxYDgGQl:LdLG4I;

    iput-object p4, p0, LqvbM3;->O6GpiiET:LModel3D_eCfmV;

    const-string p4, "Edit3DMorphPanel$edit(ZLcom/angkin/keyflow/model3d/ModelMorphTarget;Lkotlin/jvm/functions/Function1;Lcom/angkin/keyflow/model3d/Edit3DSession;F)V"

    const/4 p5, 0x0

    const/4 p1, 0x1

    const-class p2, LEffectDef_VVuLd;

    const-string p3, "edit"

    invoke-direct/range {p0 .. p5}, LigZqu;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void

    :pswitch_0
    iput-boolean p1, p0, LqvbM3;->qLct9R1Ik:Z

    iput-object p2, p0, LqvbM3;->rj2oTU:LOSGXH0Fd6;

    iput-object p3, p0, LqvbM3;->rGxYDgGQl:LdLG4I;

    iput-object p4, p0, LqvbM3;->O6GpiiET:LModel3D_eCfmV;

    const-string v4, "Edit3DMorphPanel$edit(ZLcom/angkin/keyflow/model3d/ModelMorphTarget;Lkotlin/jvm/functions/Function1;Lcom/angkin/keyflow/model3d/Edit3DSession;F)V"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, LEffectDef_VVuLd;

    const-string v3, "edit"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, LigZqu;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LqvbM3;->VqSO4Lt:I

    sget-object v1, LRHta768t;->f6rOkeW:LRHta768t;

    iget-object v2, p0, LqvbM3;->O6GpiiET:LModel3D_eCfmV;

    iget-object v3, p0, LqvbM3;->rGxYDgGQl:LdLG4I;

    iget-object v4, p0, LqvbM3;->rj2oTU:LOSGXH0Fd6;

    iget-boolean p0, p0, LqvbM3;->qLct9R1Ik:Z

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p0, v4, v3, v2, p1}, LEffectDef_vg0;->LyrUgTu(ZLOSGXH0Fd6;LdLG4I;LModel3D_eCfmV;F)V

    return-object v1

    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    invoke-static {p0, v4, v3, v2, p1}, LEffectDef_vg0;->LyrUgTu(ZLOSGXH0Fd6;LdLG4I;LModel3D_eCfmV;F)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
