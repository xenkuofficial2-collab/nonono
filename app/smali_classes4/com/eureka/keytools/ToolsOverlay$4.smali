.class Lcom/eureka/keytools/ToolsOverlay$4;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$dialog:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Landroid/app/Dialog;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 140
    iput-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$dialog:Landroid/app/Dialog;

    iput-object p2, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 142
    iget-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 143
    iget-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$activity:Landroid/app/Activity;

    invoke-static {p1}, Lcom/eureka/keytools/ToolsOverlay;->access$100(Landroid/app/Activity;)V

    .line 144
    return-void
.end method
