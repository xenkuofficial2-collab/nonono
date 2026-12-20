.class public final LAds_cTnnq4Sr;
.super LAds_qe5Ju;
.source "SourceFile"


# instance fields
.field public final synthetic whjgU:I


# direct methods
.method public synthetic constructor <init>(Landroid/adservices/topics/TopicsManager;I)V
    .locals 0

    iput p2, p0, LAds_cTnnq4Sr;->whjgU:I

    invoke-direct {p0, p1}, LAds_qe5Ju;-><init>(Landroid/adservices/topics/TopicsManager;)V

    return-void
.end method


# virtual methods
.method public f6rOkeW(LAds_BbVaFAT7z;)Landroid/adservices/topics/GetTopicsRequest;
    .locals 1

    iget v0, p0, LAds_cTnnq4Sr;->whjgU:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0, p1}, LAds_qe5Ju;->f6rOkeW(LAds_BbVaFAT7z;)Landroid/adservices/topics/GetTopicsRequest;

    move-result-object p0

    return-object p0

    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAxs8n;->QVd7WzeM()Landroid/adservices/topics/GetTopicsRequest$Builder;

    move-result-object p0

    invoke-static {p0}, LAxs8n;->ETXmI(Landroid/adservices/topics/GetTopicsRequest$Builder;)Landroid/adservices/topics/GetTopicsRequest$Builder;

    move-result-object p0

    iget-boolean p1, p1, LAds_BbVaFAT7z;->f6rOkeW:Z

    invoke-static {p0, p1}, LAxs8n;->yzolvGg(Landroid/adservices/topics/GetTopicsRequest$Builder;Z)Landroid/adservices/topics/GetTopicsRequest$Builder;

    move-result-object p0

    invoke-static {p0}, LAxs8n;->LyrUgTu(Landroid/adservices/topics/GetTopicsRequest$Builder;)Landroid/adservices/topics/GetTopicsRequest;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
